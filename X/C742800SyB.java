package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.interact.view.StickerHelpBoxView;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0SyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742800SyB extends C742870SyI {
    public QuestionInfoModel I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f2262J;
    public C1FJV K;

    @Override // X.C742870SyI
    public final boolean LIZIZ() {
        return true;
    }

    public final boolean getAddDelete() {
        return this.f2262J;
    }

    @Override // X.C742870SyI
    public View getDrawView() {
        return this.K;
    }

    public QuestionInfoModel getQuestionInfoModel() {
        return this.I;
    }

    public final C1FJV getStickerView() {
        return this.K;
    }

    @Override // X.C742870SyI
    public final boolean LJIIIIZZ() {
        View drawView = getDrawView();
        if (drawView == null || drawView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.C742870SyI
    public final C1FXB LIZJ() {
        if (this.f2262J) {
            return new C0QQI(this, new C742950SyQ(this));
        }
        return null;
    }

    public final boolean LJJIIZ() {
        if (getAlpha() > 0.0f && getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void setAddDelete(boolean z) {
        this.f2262J = z;
    }

    public void setQuestionInfoModel(QuestionInfoModel questionInfoModel) {
        this.I = questionInfoModel;
    }

    public final void setStickerView(C1FJV c1fjv) {
        this.K = c1fjv;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        View drawView = getDrawView();
        if (drawView != null) {
            drawView.setAlpha(f);
        }
    }

    @Override // X.C742870SyI
    public final boolean LJIILL(float f) {
        QuestionInfoModel questionInfoModel;
        if (LJJIIZ()) {
            boolean zLJIILL = super.LJIILL(f);
            if (zLJIILL && (questionInfoModel = getQuestionInfoModel()) != null) {
                questionInfoModel.setRotate(this.g.getRotation());
            }
            return zLJIILL;
        }
        return false;
    }

    @Override // X.C742870SyI
    public final boolean LJIIZILJ(ScaleGestureDetector scaleGestureDetector) {
        QuestionInfoModel questionInfoModel;
        if (LJJIIZ()) {
            boolean zLJIIZILJ = super.LJIIZILJ(scaleGestureDetector);
            if (zLJIIZILJ && (questionInfoModel = getQuestionInfoModel()) != null) {
                questionInfoModel.setScale(this.g.getScaleX());
            }
            return zLJIIZILJ;
        }
        return false;
    }

    @Override // X.C742870SyI
    public final boolean LJIIL(MotionEvent event) {
        InterfaceC742970SyS interfaceC742970SyS;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJJIIZ()) {
            boolean zLJIIL = super.LJIIL(event);
            if (zLJIIL) {
                KeyEvent.Callback drawView = getDrawView();
                if ((drawView instanceof InterfaceC742970SyS) && (interfaceC742970SyS = (InterfaceC742970SyS) drawView) != null) {
                    interfaceC742970SyS.setTouching(true);
                }
            }
            return zLJIIL;
        }
        return false;
    }

    @Override // X.C742870SyI
    public final boolean LJIJJLI(MotionEvent event) {
        InterfaceC742970SyS interfaceC742970SyS;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LJJIIZ()) {
            return false;
        }
        boolean zLJIJJLI = super.LJIJJLI(event);
        KeyEvent.Callback drawView = getDrawView();
        if ((drawView instanceof InterfaceC742970SyS) && (interfaceC742970SyS = (InterfaceC742970SyS) drawView) != null) {
            interfaceC742970SyS.setTouching(false);
        }
        return zLJIJJLI;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int26.videoqa.RecordVideoQAStickerInteractView", "com_ss_android_ugc_aweme_interactsticker_videoqa_RecordVideoQAStickerInteractView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C742870SyI
    public final boolean LJIILJJIL(C1FYK c1fyk) {
        if (LJJIIZ()) {
            boolean zLJIILJJIL = super.LJIILJJIL(c1fyk);
            if (zLJIILJJIL) {
                QuestionInfoModel questionInfoModel = getQuestionInfoModel();
                if (questionInfoModel != null) {
                    questionInfoModel.setX(this.g.getX());
                }
                QuestionInfoModel questionInfoModel2 = getQuestionInfoModel();
                if (questionInfoModel2 != null) {
                    questionInfoModel2.setY(this.g.getY());
                }
                QuestionInfoModel questionInfoModel3 = getQuestionInfoModel();
                View mContentView = this.g;
                Intrinsics.checkNotNullExpressionValue(mContentView, "mContentView");
                LJJIJ(questionInfoModel3, mContentView, getWidth(), getHeight());
            }
            return zLJIILJJIL;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C742800SyB(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        UIUtils.dip2Px(context, 32.0f);
        UIUtils.getScreenWidth(context);
        this.y = 0.6f;
        LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d2142, this);
        this.f = (StickerHelpBoxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y4f);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_layout);
        setVisibility(8);
    }

    @Override // X.C742870SyI
    public final void LJJIIJZLJL(float f, float f2) {
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[RecordCommentStickerInteractView:updateXYNoLimit] deltaX: ");
        sb.append(f);
        sb.append(", deltaY: ");
        sb.append(f2);
        C1G59.LIZJ(c418520GMl, StringBuilderCache.release(sb));
        super.LJJIIJZLJL(f, f2);
        QuestionInfoModel questionInfoModel = getQuestionInfoModel();
        if (questionInfoModel != null) {
            questionInfoModel.setX(this.g.getX());
        }
        QuestionInfoModel questionInfoModel2 = getQuestionInfoModel();
        if (questionInfoModel2 != null) {
            questionInfoModel2.setY(this.g.getY());
        }
        QuestionInfoModel questionInfoModel3 = getQuestionInfoModel();
        View mContentView = this.g;
        Intrinsics.checkNotNullExpressionValue(mContentView, "mContentView");
        LJJIJ(questionInfoModel3, mContentView, getWidth(), getHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0SyT] */
    public final void LJJIIZI(QuestionInfoModel model, final C743630SzW c743630SzW) {
        InterfaceC742970SyS interfaceC742970SyS;
        Intrinsics.checkNotNullParameter(model, "model");
        setVisibility(4);
        setQuestionInfoModel(model);
        if (this.K == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.K = new C1FJV(context);
            View view = this.g;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
            C1FJV c1fjv = this.K;
            Intrinsics.checkNotNull(c1fjv, "null cannot be cast to non-null type android.view.View");
            ((ViewGroup) view).addView(c1fjv);
        }
        if (model.getDeleted()) {
            setVisibility(8);
            return;
        }
        View view2 = this.g;
        view2.setX(model.getX());
        view2.setY(model.getY());
        view2.setScaleX(model.getScale());
        view2.setScaleY(model.getScale());
        view2.setRotation(model.getRotate());
        this.b = model.getScale();
        this.c = model.getRotate();
        KeyEvent.Callback drawView = getDrawView();
        if ((drawView instanceof InterfaceC742970SyS) && (interfaceC742970SyS = (InterfaceC742970SyS) drawView) != 0) {
            interfaceC742970SyS.LIZLLL(model, new InterfaceC743140Syj() { // from class: X.0SyT
                @Override // X.InterfaceC743140Syj
                public final void LIZ() {
                    final C742800SyB c742800SyB = this.LIZ;
                    View view3 = c742800SyB.g;
                    final InterfaceC743140Syj interfaceC743140Syj = c743630SzW;
                    TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.0Syi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c742800SyB.LJJIII();
                            C742800SyB c742800SyB2 = c742800SyB;
                            Intrinsics.checkNotNullParameter(c742800SyB2, "<this>");
                            Scene sceneLIZ = C680410Qfk.LIZ(c742800SyB2);
                            if (sceneLIZ != null && sceneLIZ.isVisible()) {
                                c742800SyB.setVisibility(0);
                            }
                            InterfaceC743140Syj interfaceC743140Syj2 = interfaceC743140Syj;
                            if (interfaceC743140Syj2 != null) {
                                interfaceC743140Syj2.LIZ();
                            }
                        }
                    });
                }
            });
        }
        this.H = LIZJ();
    }

    public static void LJJIJ(QuestionInfoModel questionInfoModel, View targetView, int i, int i2) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (questionInfoModel == null) {
            return;
        }
        if (i > 0 && i2 > 0) {
            questionInfoModel.setCenterX((targetView.getX() + (targetView.getWidth() / 2)) / i);
            questionInfoModel.setCenterY((targetView.getY() + (targetView.getHeight() / 2)) / i2);
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[RecordCommentStickerInteractView:updateCenterSize] modelCenterX: ");
            sb.append(questionInfoModel.getCenterX());
            sb.append(", modelCenterY: ");
            sb.append(questionInfoModel.getCenterY());
            sb.append(", targetViewX: ");
            sb.append(targetView.getX());
            sb.append(", targetViewY: ");
            sb.append(targetView.getY());
            sb.append(", targetViewWidth: ");
            sb.append(targetView.getWidth());
            sb.append(", targetViewHeight: ");
            sb.append(targetView.getHeight());
            sb.append(", canvasWidth: ");
            sb.append(i);
            sb.append(", targetHeight: ");
            sb.append(i2);
            C1G59.LIZJ(c418520GMl, StringBuilderCache.release(sb));
            return;
        }
        C418520GMl c418520GMl2 = C418520GMl.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[RecordCommentStickerInteractView:updateCenterSize] invalid: ");
        sb2.append(targetView);
        sb2.append(", ");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(i2);
        C1G59.LIZJ(c418520GMl2, StringBuilderCache.release(sb2));
    }
}
