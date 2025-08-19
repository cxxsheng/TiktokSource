package X;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.NitaInflateUtil;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnGiftAnimShakeFinish;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShakeGiftIcon;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowGiftExposureAnim;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftPanelNitaViewInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS176S0101000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652050sz2 extends AbstractC1651980syv {
    public final Function0<Integer> LJJJLZIJ;
    public final C21236517wu LJJJZ;

    @Override // X.AbstractC1651980syv
    public final void LJIJJ(C21111217ch<ItemListData> c21111217ch, ItemListData state) {
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // X.AbstractC1651980syv, com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(final InterfaceC1479650oUy e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ShowGiftExposureAnim) {
            ShowGiftExposureAnim showGiftExposureAnim = (ShowGiftExposureAnim) e;
            if (showGiftExposureAnim.getPosition() == LJIILL() && showGiftExposureAnim.getPagerPosition() == this.LJIIJJI && showGiftExposureAnim.getCounterPosition() == this.LJJJLZIJ.invoke().intValue()) {
                LJIJI(showGiftExposureAnim);
                return true;
            }
        } else if (e instanceof ShakeGiftIcon) {
            ShakeGiftIcon shakeGiftIcon = (ShakeGiftIcon) e;
            if (shakeGiftIcon.getPosition() == LJIILL() && shakeGiftIcon.getPagerPosition() == this.LJIIJJI && shakeGiftIcon.getCounterPosition() == this.LJJJLZIJ.invoke().intValue()) {
                LJJIII(shakeGiftIcon.getToastText(), new C040M() { // from class: X.0szf
                    public DelegateAnimatorListener _d_p;

                    @Override // X.C040M, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.LJIILJJIL(new OnGiftAnimShakeFinish(((ShakeGiftIcon) e).getPagerPosition(), ((ShakeGiftIcon) e).getPosition(), ((ShakeGiftIcon) e).getCounterPosition(), -1, false));
                    }
                });
                return true;
            }
        }
        return super.LIZLLL(e);
    }

    @Override // X.AbstractC1651980syv
    public final boolean LJJ(MotionEvent event, View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        return this.LJJJZ.LIZIZ(event, v);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1652050sz2(int i, ViewGroup parent, Function0 getCounterPosition) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(getCounterPosition, "getCounterPosition");
        if (C21201317rE.LIZJ().getXmlPreloadOpt()) {
            GiftPanelNitaViewInfo giftPanelNitaViewInfo = GiftPanelNitaViewInfo.TTLIVE_BASE_COUNTER_GIFT_ITEM;
            int resId = giftPanelNitaViewInfo.getResId();
            String tag = giftPanelNitaViewInfo.getTag();
            Context context = parent.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = NitaInflateUtil.LIZ(tag, (Activity) context, resId, parent);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3805, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        super(parent, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i, 0, 24);
        this.LJJJLZIJ = getCounterPosition;
        LJIILL();
        this.LJJJZ = new C21236517wu(new ALambdaS176S0101000_32(this, i, 1), new ALambdaS176S0101000_32(this, i, 2), new ALambdaS863S0100000_32(this, 145), new ALambdaS863S0100000_32(this, 146));
    }
}
