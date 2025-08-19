package X;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0SyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C742790SyA extends C742870SyI {
    public InterfaceC726910SWo I;

    /* renamed from: J, reason: collision with root package name */
    public CommentVideoModel f2261J;
    public boolean K;

    @Override // X.C742870SyI
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.C742870SyI
    public final void LJIIIZ() {
    }

    public final boolean getAddDelete() {
        return this.K;
    }

    public CommentVideoModel getCommentModel() {
        return this.f2261J;
    }

    @Override // X.C742870SyI
    public C1FXB LIZJ() {
        throw new IllegalStateException("Implementation in sub class");
    }

    public void LJJIIZI() {
        throw new IllegalStateException("Implementation in sub class");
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
    public View getDrawView() {
        Object stickerView = getStickerView();
        Intrinsics.checkNotNull(stickerView, "null cannot be cast to non-null type android.view.View");
        return (View) stickerView;
    }

    public InterfaceC726910SWo getStickerView() {
        InterfaceC726910SWo interfaceC726910SWo = this.I;
        if (interfaceC726910SWo != null) {
            return interfaceC726910SWo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stickerView");
        return null;
    }

    public final boolean LJJIIZ() {
        if (getAlpha() > 0.0f && getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void setAddDelete(boolean z) {
        this.K = z;
    }

    public void setCommentModel(CommentVideoModel commentVideoModel) {
        this.f2261J = commentVideoModel;
    }

    public void setStickerView(InterfaceC726910SWo interfaceC726910SWo) {
        Intrinsics.checkNotNullParameter(interfaceC726910SWo, "<set-?>");
        this.I = interfaceC726910SWo;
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
        CommentVideoModel commentModel;
        if (LJJIIZ()) {
            boolean zLJIILL = super.LJIILL(f);
            if (zLJIILL && (commentModel = getCommentModel()) != null) {
                commentModel.setRotate(this.g.getRotation());
            }
            return zLJIILL;
        }
        return false;
    }

    @Override // X.C742870SyI
    public final boolean LJIIZILJ(ScaleGestureDetector scaleGestureDetector) {
        CommentVideoModel commentModel;
        if (LJJIIZ()) {
            boolean zLJIIZILJ = super.LJIIZILJ(scaleGestureDetector);
            if (zLJIIZILJ && (commentModel = getCommentModel()) != null) {
                commentModel.setScale(this.g.getScaleX());
            }
            return zLJIIZILJ;
        }
        return false;
    }

    @Override // X.C742870SyI
    public final boolean LJIIL(MotionEvent event) {
        InterfaceC742960SyR interfaceC742960SyR;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJJIIZ()) {
            boolean zLJIIL = super.LJIIL(event);
            if (zLJIIL) {
                KeyEvent.Callback drawView = getDrawView();
                if ((drawView instanceof InterfaceC742960SyR) && (interfaceC742960SyR = (InterfaceC742960SyR) drawView) != null) {
                    interfaceC742960SyR.setTouching(true);
                }
            }
            return zLJIIL;
        }
        return false;
    }

    @Override // X.C742870SyI
    public final boolean LJIJJLI(MotionEvent event) {
        InterfaceC742960SyR interfaceC742960SyR;
        Intrinsics.checkNotNullParameter(event, "event");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this.g, new Rect());
        CommentVideoModel commentModel = getCommentModel();
        if (commentModel != null) {
            commentModel.setX(r2.left);
            commentModel.setY(r2.top);
        }
        if (!LJJIIZ()) {
            return false;
        }
        boolean zLJIJJLI = super.LJIJJLI(event);
        KeyEvent.Callback drawView = getDrawView();
        if ((drawView instanceof InterfaceC742960SyR) && (interfaceC742960SyR = (InterfaceC742960SyR) drawView) != null) {
            interfaceC742960SyR.setTouching(false);
        }
        return zLJIJJLI;
    }

    @Override // X.C742870SyI, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.commentsticker.RecordCommentStickerInteractView", "com_ss_android_ugc_aweme_commentsticker_RecordCommentStickerInteractView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                CommentVideoModel commentModel = getCommentModel();
                if (commentModel != null) {
                    commentModel.setX(this.g.getX());
                }
                CommentVideoModel commentModel2 = getCommentModel();
                if (commentModel2 != null) {
                    commentModel2.setY(this.g.getY());
                }
                CommentVideoModel commentModel3 = getCommentModel();
                View mContentView = this.g;
                Intrinsics.checkNotNullExpressionValue(mContentView, "mContentView");
                LJJIJIIJI(commentModel3, mContentView, getWidth(), getHeight());
            }
            return zLJIILJJIL;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C742790SyA(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        UIUtils.dip2Px(context, 32.0f);
        UIUtils.getScreenWidth(context);
        this.y = 0.6f;
        LJJIIZI();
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
        CommentVideoModel commentModel = getCommentModel();
        if (commentModel != null) {
            commentModel.setX(this.g.getX());
        }
        CommentVideoModel commentModel2 = getCommentModel();
        if (commentModel2 != null) {
            commentModel2.setY(this.g.getY());
        }
        CommentVideoModel commentModel3 = getCommentModel();
        View mContentView = this.g;
        Intrinsics.checkNotNullExpressionValue(mContentView, "mContentView");
        LJJIJIIJI(commentModel3, mContentView, getWidth(), getHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0SyU] */
    public final void LJJIJ(CommentVideoModel model, final C743620SzV c743620SzV) {
        InterfaceC742960SyR interfaceC742960SyR;
        Intrinsics.checkNotNullParameter(model, "model");
        setVisibility(4);
        setCommentModel(model);
        if (model.getDeleted()) {
            setVisibility(8);
            return;
        }
        View view = this.g;
        view.setX(model.getX());
        view.setY(model.getY());
        view.setScaleX(model.getScale());
        view.setScaleY(model.getScale());
        view.setRotation(model.getRotate());
        this.b = model.getScale();
        this.c = model.getRotate();
        KeyEvent.Callback drawView = getDrawView();
        if ((drawView instanceof InterfaceC742960SyR) && (interfaceC742960SyR = (InterfaceC742960SyR) drawView) != 0) {
            interfaceC742960SyR.LIZLLL(model, new InterfaceC743140Syj() { // from class: X.0SyU
                @Override // X.InterfaceC743140Syj
                public final void LIZ() {
                    final C742790SyA c742790SyA = this.LIZ;
                    View view2 = c742790SyA.g;
                    final InterfaceC743140Syj interfaceC743140Syj = c743620SzV;
                    TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0Syh
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c742790SyA.LJJIII();
                            C742790SyA c742790SyA2 = c742790SyA;
                            Intrinsics.checkNotNullParameter(c742790SyA2, "<this>");
                            Scene sceneLIZ = C680410Qfk.LIZ(c742790SyA2);
                            if (sceneLIZ != null && sceneLIZ.isVisible()) {
                                c742790SyA.setVisibility(0);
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

    public static void LJJIJIIJI(CommentVideoModel commentVideoModel, View targetView, int i, int i2) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (commentVideoModel == null) {
            return;
        }
        if (i > 0 && i2 > 0) {
            commentVideoModel.setCenterX((targetView.getX() + (targetView.getWidth() / 2)) / i);
            commentVideoModel.setCenterY((targetView.getY() + (targetView.getHeight() / 2)) / i2);
            commentVideoModel.setTranslationX(targetView.getX());
            commentVideoModel.setTranslationY(targetView.getY());
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[RecordCommentStickerInteractView:updateCenterSize] modelCenterX: ");
            sb.append(commentVideoModel.getCenterX());
            sb.append(", modelCenterY: ");
            sb.append(commentVideoModel.getCenterY());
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
