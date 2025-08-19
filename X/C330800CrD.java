package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderSliceModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.ScrollContainerFooter;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer.BgDecorLayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.ImageInfo;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CrD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330800CrD extends FrameLayout implements InterfaceC331050Crc<HeaderSliceModel>, InterfaceC330490Cqi {
    public final InterfaceC330420Cqb a;
    public final C330900CrN b;
    public final BgDecorLayer c;

    @Override // X.InterfaceC330490Cqi
    public final void LIZLLL(boolean z) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJ(int i, boolean z) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJFF(float f) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIILJJIL() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIZILJ(int i, ImageInfo imageInfo, boolean z, int i2) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJ() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJI(int i, Boolean bool) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJJ(String str) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJ() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJI(int i) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJIJL(int i) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void onDestroy() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void onPageSelected(int i) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void onPause() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void onResume() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJJLI() {
        LIZ();
    }

    private final int getFooterHeight() {
        return this.b.LJ(-1, false);
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIILL() {
        ScrollContainerFooter footer;
        IAction scrollAction;
        AnchorV4HeadV2VO anchorV4HeadV2VORS = this.a.rS();
        if (anchorV4HeadV2VORS != null && (footer = anchorV4HeadV2VORS.getFooter()) != null && (scrollAction = footer.getScrollAction()) != null) {
            this.a.G5().LIZLLL(scrollAction, this, null);
        }
    }

    public final void LIZ() {
        boolean z;
        int i;
        int footerHeight = 0;
        if (this.a.isExpanded() && !this.a.lK()) {
            z = true;
        } else {
            z = false;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (z) {
            i = -2;
        } else {
            i = 0;
        }
        layoutParams.width = i;
        if (z) {
            footerHeight = getFooterHeight();
        }
        layoutParams.height = footerHeight;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJIFFI(boolean z) {
        LIZ();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        BgDecorLayer bgDecorLayer = this.c;
        if (bgDecorLayer != null) {
            bgDecorLayer.LIZLLL(canvas);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.it.FooterView", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_item_FooterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC331050Crc
    public final /* bridge */ /* synthetic */ void LJIIIZ(int i, Integer num, Object obj) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C330800CrD(Context context, InterfaceC330420Cqb headAbility, C330900CrN sizeHelper) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        Intrinsics.checkNotNullParameter(sizeHelper, "sizeHelper");
        this.a = headAbility;
        this.b = sizeHelper;
        headAbility.r7().LJIILLIIL(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-2, getFooterHeight()));
        LIZ();
        if (C331160Crn.LJ) {
            this.c = new BgDecorLayer(headAbility, this, false, true, 4);
            setWillNotDraw(false);
        }
    }
}
