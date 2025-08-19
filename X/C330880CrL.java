package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.voavhs.blur.BlurImageView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer.BgDecorLayer;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer.ItemMediaLayer;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.ImageInfo;
import defpackage.v2;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CrL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330880CrL extends RoundedFrameLayout implements InterfaceC331050Crc<HeaderContentModel>, InterfaceC330490Cqi {
    public static final /* synthetic */ int k = 0;
    public final InterfaceC330420Cqb a;
    public final C330900CrN b;
    public ItemMediaLayer c;
    public C330810CrE d;
    public C330890CrM e;
    public int f;
    public boolean g;
    public boolean h;
    public HeaderContentModel i;
    public final BgDecorLayer j;

    @Override // X.InterfaceC330490Cqi
    public final void LJ(int i, boolean z) {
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
    public final void LJJIFFI(boolean z) {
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

    public final InterfaceC330420Cqb getHeadAbility() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        BgDecorLayer bgDecorLayer = this.j;
        if (bgDecorLayer != null) {
            bgDecorLayer.LIZLLL(canvas);
        }
    }

    public final View LIZJ(Integer num) {
        View previewStartView;
        C330890CrM c330890CrM;
        View previewStartView2;
        if (num != null && num.intValue() >= 0 && (c330890CrM = this.e) != null) {
            ItemMediaLayer itemMediaLayer = (ItemMediaLayer) CollectionsKt___CollectionsKt.getOrNull(c330890CrM.g, num.intValue());
            if (itemMediaLayer == null) {
                return null;
            }
            HeadVideoView headVideoView = itemMediaLayer.f;
            if (headVideoView == null || (previewStartView2 = headVideoView.getPreviewStartView()) == null) {
                return itemMediaLayer.e;
            }
            return previewStartView2;
        }
        ItemMediaLayer itemMediaLayer2 = this.c;
        if (itemMediaLayer2 == null) {
            return null;
        }
        HeadVideoView headVideoView2 = itemMediaLayer2.f;
        if (headVideoView2 == null || (previewStartView = headVideoView2.getPreviewStartView()) == null) {
            return itemMediaLayer2.e;
        }
        return previewStartView;
    }

    @Override // X.InterfaceC330490Cqi
    public final void LIZLLL(boolean z) {
        View view;
        View view2;
        if (this.f == this.a.getCurrentPosition()) {
            if (z) {
                C330810CrE c330810CrE = this.d;
                if (c330810CrE != null && (view2 = c330810CrE.b) != null) {
                    C337470D4s.LIZJ(3, view2, false);
                    return;
                }
                return;
            }
            C330810CrE c330810CrE2 = this.d;
            if (c330810CrE2 == null || (view = c330810CrE2.b) == null) {
                return;
            }
            C337470D4s.LJIIIZ(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[PHI: r1
      0x002d: PHI (r1v3 boolean) = (r1v4 boolean), (r1v5 boolean) binds: [B:10:0x001c, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC330490Cqi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(boolean r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L2c
            X.0Cqb r0 = r2.a
            r1 = 0
            boolean r0 = r0.L9(r1, r1)
            if (r0 != 0) goto L30
            X.0Cqb r0 = r2.a
            boolean r0 = r0.Cm(r1, r1)
            if (r0 != 0) goto L30
            r1 = 0
            if (r3 == 0) goto L2d
        L16:
            X.0Cqb r0 = r2.a
            boolean r0 = r0.LR()
            if (r0 != 0) goto L2d
            X.0Cqb r0 = r2.a
            r0.cV()
        L23:
            X.0Cqb r0 = r2.a
            androidx.recyclerview.widget.RecyclerView r0 = r0.getRecyclerView()
            X.C0BNT.LIZ(r0)
        L2c:
            return
        L2d:
            if (r1 == 0) goto L2c
            goto L23
        L30:
            X.0Cqb r1 = r2.a
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.ig(r0)
            r1 = 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C330880CrL.LJI(boolean):void");
    }

    @Override // com.bytedance.android.ec.core.widget.RoundedFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.it.ItemView", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_item_ItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i) {
        C330810CrE c330810CrE;
        View view;
        float f;
        if (this.a.L9(null, null)) {
            setTranslationY(i * (1 - 0.4f));
            return;
        }
        if (this.g) {
            ItemMediaLayer itemMediaLayer = this.c;
            if (itemMediaLayer != null) {
                float f2 = i * (1 - 0.4f);
                itemMediaLayer.e.setTranslationY(f2);
                HeadVideoView headVideoView = itemMediaLayer.f;
                if (headVideoView != null) {
                    headVideoView.i = f2;
                    PlayerBlock playerBlock = headVideoView.h;
                    if (playerBlock != null) {
                        playerBlock.setTranslationY(f2);
                    }
                }
                BlurImageView blurImageView = itemMediaLayer.g;
                if (blurImageView != null) {
                    blurImageView.setTranslationY(f2);
                }
                ECDraweeView eCDraweeView = itemMediaLayer.h;
                if (eCDraweeView != null) {
                    eCDraweeView.setTranslationY(f2);
                }
            }
            BgDecorLayer bgDecorLayer = this.j;
            if (bgDecorLayer != null) {
                if (bgDecorLayer.LIZJ()) {
                    f = 0.0f;
                } else {
                    f = i * (1 - 0.4f);
                }
                bgDecorLayer.LJIIIIZZ = f;
                bgDecorLayer.LIZIZ.invalidate();
            }
            C330890CrM c330890CrM = this.e;
            if (c330890CrM != null) {
                float f3 = i * (1 - 0.4f);
                c330890CrM.c.setTranslationY(f3);
                c330890CrM.d.setTranslationY(f3);
            }
        }
        if (!this.h || (c330810CrE = this.d) == null || (view = c330810CrE.b) == null) {
            return;
        }
        view.setTranslationY(i * (1 - 0.4f));
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJFF(float f) {
        float fFloatValue;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C331010CrY style;
        Float fLIZ;
        int iRP = this.a.RP();
        HeaderContentModel headerContentModel = this.i;
        if (headerContentModel != null && (style = headerContentModel.getStyle()) != null && (fLIZ = style.LIZ()) != null) {
            fFloatValue = fLIZ.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        if (iRP == 1 && !this.a.ob() && fFloatValue < 1.0f) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = (int) (C357840Dtj.LIZIZ(12) + ((C357840Dtj.LIZIZ(44) - C357840Dtj.LIZIZ(12)) * f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.a.CM(this.f)) {
            setMeasuredDimension(0, getMeasuredHeight());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel r22, final int r23) {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C330880CrL.LJII(com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel, int):void");
    }

    @Override // X.InterfaceC331050Crc
    public final /* bridge */ /* synthetic */ void LJIIIZ(int i, Integer num, Object obj) {
        LJII((HeaderContentModel) obj, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C330880CrL(Context context, InterfaceC330420Cqb headAbility, C330900CrN sizeHelper) {
        BgDecorLayer bgDecorLayer;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        Intrinsics.checkNotNullParameter(sizeHelper, "sizeHelper");
        this.a = headAbility;
        this.b = sizeHelper;
        this.f = -1;
        if (C331160Crn.LJ) {
            bgDecorLayer = new BgDecorLayer(headAbility, this, false, false, 12);
        } else {
            bgDecorLayer = null;
        }
        this.j = bgDecorLayer;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(-1);
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Cql
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.getHeadAbility().r7().LJIIL(this.a);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.getHeadAbility().r7().LJIILLIIL(this.a);
                if (C334320Cwt.LJ == 1) {
                    C330880CrL c330880CrL = this.a;
                    c330880CrL.LIZ(c330880CrL.getHeadAbility().getAnchorV4VM().pl1().LJJIII);
                }
            }
        });
        if (bgDecorLayer != null) {
            setWillNotDraw(false);
        }
    }
}
