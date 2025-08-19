package X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0jjo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1296650jjo extends C0LOB implements InterfaceC551280Lcx {
    public boolean b;
    public int c;

    @Override // X.C0LOB
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.c = FreeFlowMemberServiceImpl.LJIJI().LJIIIZ(LJIILL().getActivity());
    }

    @Subscribe(sticky = true)
    private final void onRetrieveMobileDataInfoSuccessEvent(C819630Vyo c819630Vyo) {
        c819630Vyo.getClass();
        this.b = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRetrieveMobileDataInfoSuccessEvent() called with: event = [");
        sb.append(c819630Vyo);
        sb.append("], isFreeFlowCard = [");
        sb.append(this.b);
        sb.append(']');
        CrashlyticsWrapper.log(4, "NetworkComponent", StringBuilderCache.release(sb));
        FragmentActivity context = LJIILL().getActivity();
        UGPermissionsCert.LIZ.getClass();
        TokenCert tokenCert = UGPermissionsCert.LIZLLL;
        Intrinsics.checkNotNullParameter(context, "context");
        if (NetworkUtils.isMobileWithCert(context, tokenCert) && !FreeFlowMemberServiceImpl.LJIJI().LIZLLL() && this.b) {
            FreeFlowMemberServiceImpl.LJIJI().LJIIJJI(LJIILL().getActivity(), false);
        }
    }

    @Subscribe
    public final void onNetworkChanged(C1297560jlH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetworkChanged() called with: event = [");
        sb.append(event);
        sb.append("], networkType = [");
        sb.append(event.LIZ);
        sb.append(']');
        CrashlyticsWrapper.log(4, "NetworkComponent", StringBuilderCache.release(sb));
        if (FreeFlowMemberServiceImpl.LJIJI().LJ(event.LIZ, this.c, this.b)) {
            FreeFlowMemberServiceImpl.LJIJI().LJIIJJI(LJIILL().getActivity(), true);
        }
        this.c = event.LIZ;
    }
}
