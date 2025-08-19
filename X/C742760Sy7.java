package X;

import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.interact.view.StickerHelpBoxView;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tag.controller.TagStickerController;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sy7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742760Sy7 extends C742870SyI {
    public final TagStickerController I;

    /* renamed from: J, reason: collision with root package name */
    public final VideoPublishEditModel f2260J;
    public Map<Integer, View> K;
    public InterfaceC742780Sy9 L;
    public C728380Sav M;

    @Override // X.C742870SyI
    public final boolean LIZIZ() {
        return true;
    }

    public final VideoPublishEditModel getMModel() {
        return this.f2260J;
    }

    public final TagStickerController getTagStickerController() {
        return this.I;
    }

    public final Integer getPosition() {
        return this.G.imageIndex;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Sy8] */
    @Override // X.C742870SyI
    public final C1FXB LIZJ() {
        final ?? r0 = new C0QQJ() { // from class: X.0Sy8
            @Override // X.C0QQD
            public final void LIZIZ() {
            }

            @Override // X.C0QQD
            public final void LJFF() {
            }

            @Override // X.C0QQD
            public final void LIZJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // X.C0QQD
            public final void LJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("Not yet implemented");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }

            @Override // X.C0QQD
            public final void LIZ() {
                InterfaceC742920SyN interfaceC742920SyN = this.LIZ.h;
                if (interfaceC742920SyN != null) {
                    interfaceC742920SyN.LJIIIZ();
                }
                C742760Sy7 c742760Sy7 = this.LIZ;
                TagInteractionStickerStruct tagInteractionStickerStruct = c742760Sy7.G.tagInteraction;
                if (tagInteractionStickerStruct != null) {
                    VideoPublishEditModel mModel = c742760Sy7.getMModel();
                    String str = C1G4Q.LIZ.get(tagInteractionStickerStruct.type);
                    Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                    C1G4J.LJIIIIZZ(tagInteractionStickerStruct, str, mModel, C0G0D.LJI(c742760Sy7.G.imageIndex));
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x00ab  */
            @Override // X.C0QQJ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL() {
                /*
                    r6 = this;
                    X.0Sy7 r0 = r6.LIZ
                    X.0Sy9 r0 = r0.L
                    r5 = 0
                    java.lang.String r4 = "tagView"
                    if (r0 != 0) goto Ld
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
                    r0 = r5
                Ld:
                    int r2 = r0.getOffsetX()
                    X.0Sy7 r0 = r6.LIZ
                    X.0Sy9 r0 = r0.L
                    if (r0 != 0) goto L1b
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
                    r0 = r5
                L1b:
                    r0.reverse()
                    X.0Sy7 r3 = r6.LIZ
                    android.view.View r0 = r3.g
                    float r1 = r0.getX()
                    X.0Sy9 r0 = r3.L
                    if (r0 != 0) goto Ld8
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
                L2d:
                    int r0 = r5.getOffsetX()
                    float r0 = (float) r0
                    float r1 = r1 + r0
                    float r0 = (float) r2
                    float r1 = r1 - r0
                    X.0Sav r0 = r3.M
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    android.graphics.RectF r0 = r0.getBorderRect()
                    float r0 = r0.left
                    int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                    r4 = 1
                    if (r0 > 0) goto Lab
                    android.view.View r0 = r3.g
                    int r0 = r0.getWidth()
                    float r2 = (float) r0
                    float r2 = r2 + r1
                    X.0Sav r0 = r3.M
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    android.graphics.RectF r0 = r0.getBorderRect()
                    float r0 = r0.right
                    int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                    if (r0 >= 0) goto Lab
                    X.0Sav r0 = r3.M
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    android.graphics.RectF r0 = r0.getBorderRect()
                    float r0 = r0.left
                    float r1 = (float) r4
                    float r1 = r1 + r0
                L69:
                    android.view.View r0 = r3.g
                    r0.setX(r1)
                    com.ss.android.ugc.aweme.tag.controller.TagStickerController r2 = r3.I
                    com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r1 = r3.G
                    java.lang.String r0 = "struct"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    r2.LJJIIJ(r3, r1)
                    X.0Sy7 r0 = r6.LIZ
                    r0.LJJIII()
                    X.0Sy7 r0 = r6.LIZ
                    r0.invalidate()
                    X.0Sy7 r4 = r6.LIZ
                    com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r4.G
                    com.ss.ugc.aweme.TagInteractionStickerStruct r3 = r0.tagInteraction
                    if (r3 == 0) goto Laa
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r2 = r4.getMModel()
                    android.util.SparseArray<java.lang.String> r1 = X.C1G4Q.LIZ
                    int r0 = r3.type
                    java.lang.Object r1 = r1.get(r0)
                    java.lang.String r0 = "get(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    java.lang.String r1 = (java.lang.String) r1
                    com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r4.G
                    java.lang.Integer r0 = r0.imageIndex
                    int r0 = X.C0G0D.LJI(r0)
                    X.C1G4J.LJIIL(r3, r1, r2, r0)
                Laa:
                    return
                Lab:
                    android.view.View r0 = r3.g
                    int r0 = r0.getWidth()
                    float r2 = (float) r0
                    float r2 = r2 + r1
                    X.0Sav r0 = r3.M
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    android.graphics.RectF r0 = r0.getBorderRect()
                    float r0 = r0.right
                    int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                    if (r0 < 0) goto L69
                    X.0Sav r0 = r3.M
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    android.graphics.RectF r0 = r0.getBorderRect()
                    float r1 = r0.right
                    android.view.View r0 = r3.g
                    int r0 = r0.getWidth()
                    float r0 = (float) r0
                    float r1 = r1 - r0
                    float r0 = (float) r4
                    float r1 = r1 - r0
                    goto L69
                Ld8:
                    r5 = r0
                    goto L2d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C742770Sy8.LIZLLL():void");
            }
        };
        return new C1FXB(this, r0) { // from class: X.0QQH
            @Override // X.C1FXB
            public final View LIZLLL() {
                LinearLayout linearLayoutLIZJ = LIZJ();
                LinearLayout linearLayoutLIZ = LIZ(R.drawable.__res_0x7f083412, R.string.__res_0x7f11221e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLIZ, new ACListenerS53S0100000_16(this, 167));
                linearLayoutLIZJ.addView(linearLayoutLIZ);
                LinearLayout linearLayoutLIZ2 = LIZ(R.drawable.__res_0x7f083328, R.string.__res_0x7f11230c);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLIZ2, new ACListenerS53S0100000_16(this, 168));
                linearLayoutLIZJ.addView(linearLayoutLIZ2);
                return linearLayoutLIZJ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, r0);
                Intrinsics.checkNotNullParameter(this, "contentView");
            }
        };
    }

    public final PointF getTagAnchorPoint() {
        InterfaceC742780Sy9 interfaceC742780Sy9 = this.L;
        InterfaceC742780Sy9 interfaceC742780Sy92 = null;
        if (interfaceC742780Sy9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagView");
            interfaceC742780Sy9 = null;
        }
        float f = -interfaceC742780Sy9.getOffsetX();
        InterfaceC742780Sy9 interfaceC742780Sy93 = this.L;
        if (interfaceC742780Sy93 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagView");
        } else {
            interfaceC742780Sy92 = interfaceC742780Sy93;
        }
        return new PointF(f, -interfaceC742780Sy92.getOffsetY());
    }

    public final void setBorderLine(C728380Sav mBorderLineView) {
        Intrinsics.checkNotNullParameter(mBorderLineView, "mBorderLineView");
        this.M = mBorderLineView;
    }

    public final View LJJIIZ(int i) {
        if (this.K == null) {
            this.K = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.K.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.K.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C742870SyI, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tag.w.tagView.TagStickerView", "com_ss_android_ugc_aweme_tag_widget_tagView_TagStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C742870SyI
    public void setInteractStruct(InteractStickerStruct struct) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(struct, "struct");
        super.setInteractStruct(struct);
        C1G4I c1g4i = this.I.u.LIZ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InteractStickerStruct struct2 = this.G;
        Intrinsics.checkNotNullExpressionValue(struct2, "struct");
        C728380Sav c728380Sav = this.M;
        if (c728380Sav != null) {
            DisplayMetrics displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            if (displayMetrics != null) {
                i2 = displayMetrics.widthPixels;
            } else {
                i2 = 0;
            }
            i = (int) ((c728380Sav.getBorderRect().right - (i2 / 2)) * 2);
        } else {
            i = -1;
        }
        getHeight();
        getWidth();
        this.L = c1g4i.LJIIIIZZ(context, struct2, i);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        View view = this.g;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        Object obj = this.L;
        if (obj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagView");
            obj = null;
        }
        viewGroup.addView((View) obj, layoutParams);
    }

    @Override // X.C742870SyI
    public final void LIZLLL(boolean z, boolean z2) {
        StickerHelpBoxView stickerHelpBoxView = this.f;
        if (stickerHelpBoxView != null) {
            if (z) {
                C742340SxR c742340SxR = new C742340SxR();
                RectF rectF = new RectF(stickerHelpBoxView.getHelpBoxRect());
                rectF.top -= 70.0f;
                C1FXB c1fxb = this.H;
                if (c1fxb != null) {
                    PointF pointF = this.f2263m;
                    c1fxb.LJFF(rectF, (int) pointF.x, (int) pointF.y, stickerHelpBoxView.getRotateAngle(), c742340SxR);
                    return;
                }
                return;
            }
            if (z2) {
                C1FXB c1fxb2 = this.H;
                if (c1fxb2 == null) {
                    return;
                }
                c1fxb2.LJ(false);
                return;
            }
            C1FXB c1fxb3 = this.H;
            if (c1fxb3 == null) {
                return;
            }
            c1fxb3.LJ(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C742760Sy7(Context context, TagStickerController tagStickerController, VideoPublishEditModel mModel) {
        super(context, null, -1);
        Intrinsics.checkNotNullParameter(tagStickerController, "tagStickerController");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        this.I = tagStickerController;
        this.f2260J = mModel;
        this.K = new LinkedHashMap();
        Intrinsics.checkNotNull(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d35d0, this), "null cannot be cast to non-null type com.ss.android.ugc.aweme.tag.widget.tagView.TagStickerView");
        this.f = (StickerHelpBoxView) LJJIIZ(R.id.y4f);
        this.g = LJJIIZ(R.id.content_layout);
        this.H = LIZJ();
        setLockMode(true);
        setBlockMode(true);
        LIZ();
    }
}
