package X;

import Y.ACListenerS43S0100000_6;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIListItem;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftGroupItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftGroupMostlyUsedInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowGiftMostlyUsedStateChangeToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17d1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21113217d1 extends BaseMVIListItem<GiftGroupItem, GiftAction> {
    public final TextView LJIIJJI;
    public final ImageView LJIIL;
    public boolean LJIILIIL;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        String str;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ShowGiftMostlyUsedStateChangeToast) {
            if (((ShowGiftMostlyUsedStateChangeToast) e).isMostlyUsed()) {
                str = "添加成功，礼物已放入\"常用\"";
            } else {
                str = "已移除添加";
            }
            ToastUtil.centerToast(str);
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21113217d1(View inflateView) {
        super(inflateView, new GiftGroupItem());
        Intrinsics.checkNotNullParameter(inflateView, "inflateView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.j0a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIJJI = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.kf__res_0x7f0a4712);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIIL = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIIIZ, new ACListenerS43S0100000_6(this, 255));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        String str;
        GiftGroupItem state = (GiftGroupItem) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftGroupItem, GiftGroupMostlyUsedInfo> mostlyUsedInfo = state.getMostlyUsedInfo();
        Object objLIZ = c21111217ch.LIZJ.LIZ(mostlyUsedInfo);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(mostlyUsedInfo);
            GiftGroupMostlyUsedInfo giftGroupMostlyUsedInfo = (GiftGroupMostlyUsedInfo) objLIZ;
            if (giftGroupMostlyUsedInfo.getShow()) {
                this.LJIILIIL = giftGroupMostlyUsedInfo.isCurMostlyUsed();
                TextView textView = this.LJIIJJI;
                if (giftGroupMostlyUsedInfo.isCurMostlyUsed()) {
                    str = "移除常用";
                } else {
                    str = "添加常用";
                }
                textView.setText(str);
                if (giftGroupMostlyUsedInfo.isLoading()) {
                    try {
                        this.LJIIJJI.setVisibility(8);
                        this.LJIIL.setVisibility(0);
                        this.LJIIL.startAnimation(AnimationUtils.loadAnimation(C1621630sBy.LJI(), R.anim.ttlive_loading_dialog_animation));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.di.v3.mvi.ada.gif26", "stloa", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return;
                    }
                }
                this.LJIIJJI.setVisibility(0);
                this.LJIIL.clearAnimation();
                this.LJIIL.setVisibility(8);
            }
        }
    }
}
