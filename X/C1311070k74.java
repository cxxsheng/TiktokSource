package X;

import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k74, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311070k74 extends AbstractC1309630k4k {
    public final C1304650jwi j;
    public final int k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public View f3150m;
    public final AObjectS165S0100000_28 n;

    @Override // X.AbstractC1309630k4k
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroyView");
        sb.append(this.k);
        StringBuilderCache.release(sb);
    }

    public final void LJIILIIL() {
        ViewParent parent;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShowCtrlView");
        sb.append(this.k);
        StringBuilderCache.release(sb);
        if (C1311660k81.LIZJ(this.d)) {
            if (this.f3150m == null) {
                Context context = this.b;
                CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
                C1312800k9r.a.getClass();
                View castLandscapeControlView = castSourceUIManager.getCastLandscapeControlView(context, C1312800k9r.n);
                this.f3150m = castLandscapeControlView;
                if (castLandscapeControlView != null && (viewGroup2 = this.l) != null) {
                    viewGroup2.addView(castLandscapeControlView);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryShowCtrlView");
                sb2.append(this.k);
                sb2.append("：isCurrentCasting，getControlView");
                StringBuilderCache.release(sb2);
            } else {
                C1312800k9r c1312800k9r = C1312800k9r.a;
                Context context2 = this.b;
                Aweme aweme = this.d;
                Fragment fragment = this.e;
                String str = this.f;
                MobParams mobParams = this.g;
                InterfaceC1309030k3m interfaceC1309030k3m = this.h;
                C1304650jwi c1304650jwi = this.j;
                c1312800k9r.getClass();
                C1312800k9r.LIZJ(context2, aweme, fragment, str, mobParams, interfaceC1309030k3m, c1304650jwi);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("tryShowCtrlView");
                sb3.append(this.k);
                sb3.append("：isCurrentCasting，updateDependData");
                StringBuilderCache.release(sb3);
            }
            UIUtils.setViewVisibility(this.l, 0);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("removeCtrlView");
        sb4.append(this.k);
        StringBuilderCache.release(sb4);
        View view = this.f3150m;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.f3150m);
        }
        this.f3150m = null;
        UIUtils.setViewVisibility(this.l, 8);
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIIZZ(View view) {
        ViewGroup viewGroup;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c68);
        } else {
            viewGroup = null;
        }
        this.l = viewGroup;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initView");
        sb.append(hashCode());
        StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1309630k4k
    public final void LJII(C1309640k4l c1309640k4l) {
        String aid;
        LifecycleOwner viewLifecycleOwner;
        C1304650jwi c1304650jwi;
        MutableLiveData<Boolean> mutableLiveData;
        super.LJII(c1309640k4l);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind");
        sb.append(this.k);
        sb.append("，awemeId=");
        Aweme aweme = this.d;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        Fragment fragment = this.e;
        if (fragment != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null && (c1304650jwi = this.j) != null && (mutableLiveData = c1304650jwi.q) != null) {
            mutableLiveData.observe(viewLifecycleOwner, this.n);
        }
        LJIILIIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1311070k74(View view, C1304650jwi c1304650jwi) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.j = c1304650jwi;
        this.k = hashCode();
        this.n = new AObjectS165S0100000_28(this, 142);
    }
}
