package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderSliceModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer.ItemMediaLayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.ImageInfo;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CrM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330890CrM extends LinearLayout implements InterfaceC330490Cqi {
    public final InterfaceC330420Cqb a;
    public final C330900CrN b;
    public final LinearLayout c;
    public final LinearLayout d;
    public List<HeaderContentModel> e;
    public HeaderContentModel f;
    public final List<ItemMediaLayer> g;
    public int h;

    @Override // X.InterfaceC330490Cqi
    public final void LIZLLL(boolean z) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJ(int i, boolean z) {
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
    public final void LJIILL() {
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
    public final void LJIJJLI() {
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

    public final void LIZ() {
        if (this.a.ob()) {
            setPadding(0, 0, 0, 0);
            return;
        }
        float dpFloat = DimensUtilKt.getDpFloat(12);
        int dpFloat2 = (int) (dpFloat + ((DimensUtilKt.getDpFloat(44) - dpFloat) * this.a.getTransitFraction()));
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        setPadding(eCDensityUtil.getDp(12), dpFloat2, eCDensityUtil.getDp(12), eCDensityUtil.getDp(20));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        HeaderSliceModel slice;
        IAction showActions;
        HeaderSliceModel slice2;
        IAction showActions2;
        super.onAttachedToWindow();
        if (!this.a.getAnchorV4VM().x1) {
            List<HeaderContentModel> list = this.e;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    HeaderContentModel headerContentModel = (HeaderContentModel) it.next();
                    if (headerContentModel != null && (slice2 = headerContentModel.getSlice()) != null && (showActions2 = slice2.getShowActions()) != null) {
                        this.a.G5().LIZLLL(showActions2, this, null);
                    }
                }
            }
            HeaderContentModel headerContentModel2 = this.f;
            if (headerContentModel2 != null && (slice = headerContentModel2.getSlice()) != null && (showActions = slice.getShowActions()) != null) {
                this.a.G5().LIZLLL(showActions, this, null);
            }
        }
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJFF(float f) {
        LIZ();
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJIFFI(boolean z) {
        LIZ();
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.it.HeadMultiPreview", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_item_HeadMultiPreview_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C330890CrM(Context context, InterfaceC330420Cqb headAbility, C330900CrN sizeHelper) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        Intrinsics.checkNotNullParameter(sizeHelper, "sizeHelper");
        this.a = headAbility;
        this.b = sizeHelper;
        this.g = new ArrayList();
        setClipChildren(false);
        setClipToPadding(false);
        setOrientation(0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        this.c = linearLayout;
        addView(linearLayout, -2, -2);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(1);
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        this.d = linearLayout2;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = ECDensityUtil.INSTANCE.getDp(6);
        addView(linearLayout2, layoutParams);
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0CrZ
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.a.r7().LJIILLIIL(this.a);
                this.a.LIZ();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.a.r7().LJIIL(this.a);
            }
        });
    }
}
