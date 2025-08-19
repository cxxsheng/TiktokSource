package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABFormatComponentReduceExp;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeMsgPart3;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordBarNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputExchangeImageBar;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uhM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717970uhM extends AbstractC1717930uhI {
    public final Function0<Unit> n;

    @Override // X.AbstractC1717930uhI, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1718280uhr
    public final ViewGroup LJI() {
        return this.h;
    }

    @Override // X.InterfaceC1718280uhr
    public final int getLayoutId() {
        return ShareMergeMsgPart3.LIZ();
    }

    @Override // X.InterfaceC1718280uhr
    public final InputChannelItemView LJ() {
        View view = this.l;
        if (view != null) {
            return (InputChannelItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lw6);
        }
        return null;
    }

    @Override // X.AbstractC1717930uhI
    public final void onViewCreated(View view) {
        CommonActionBar commonActionBar;
        View view2;
        ViewStub viewStub;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        C1719250ujQ c1719250ujQ = new C1719250ujQ(this.g);
        c1719250ujQ.LJFF = true;
        c1719250ujQ.LJI = true;
        c1719250ujQ.LJII = false;
        LJIJ(c1719250ujQ, R.id.lw5);
        C1718240uhn c1718240uhn = new C1718240uhn(this.g);
        c1718240uhn.LJFF = true;
        c1718240uhn.LJI = true;
        c1718240uhn.LJII = true;
        LJIJ(c1718240uhn, R.id.lw__res_0x7f0a5076);
        this.g.getClass();
        AudioRecordBarNew audioRecordBarNewLJIJJ = LJIJJ();
        if (audioRecordBarNewLJIJJ != null) {
            audioRecordBarNewLJIJJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.TextPrimary));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (!ABFormatComponentReduceExp.LIZ() && (commonActionBar = this.k) != null && (view2 = this.l) != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lxm)) != null && commonActionBar.LJI()) {
            commonActionBar.LJIIJJI = new InputExchangeImageBar(viewStub, commonActionBar.LIZ, new C1718010uhQ(commonActionBar), commonActionBar.LIZIZ);
        }
        CommonActionBar commonActionBar2 = this.k;
        if (commonActionBar2 != null) {
            commonActionBar2.LJIILLIIL = LJJIII();
        }
        CommonActionBar commonActionBar3 = this.k;
        if (commonActionBar3 != null) {
            View view3 = this.l;
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.y_3_res_0x7f0aa4f0);
            }
            commonActionBar3.LJIIZILJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1717970uhM(Context context, InputPanelParams inputPanelParams, Function0<Unit> function0) {
        super(inputPanelParams);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inputPanelParams, "inputPanelParams");
        this.n = function0;
    }
}
