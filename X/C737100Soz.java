package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerNewViewV1;
import com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerNewViewV2;
import com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView;
import com.ss.android.ugc.aweme.comment.sticker.view.QaCommentStickerView;
import com.ss.android.ugc.aweme.comment.sticker.view.VideoReplyStickerView;
import com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender;
import com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Soz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737100Soz extends BaseInteractStickerRender<C737070Sow> {
    public final C737080Sox LIZLLL;

    @Override // com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender
    public final InteractStickerContentView LJJIII() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender
    public final void LJJIIJ() {
        LJII();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Sox] */
    public C737100Soz(Context context, C737120Sp1 model, C734710Sl8 coordinateTransformer) {
        super(model.LIZ);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        this.LIZLLL = new InteractStickerContentView(context, model, coordinateTransformer) { // from class: X.0Sox
            public final C737120Sp1 g;
            public final View h;

            @Override // com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView
            public View getCoreView() {
                return this.h;
            }

            public final C737120Sp1 getModel() {
                return this.g;
            }

            @Override // com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView
            public final void LIZLLL() {
                if (this.g.LIZIZ.LIZ.getType() != 6 && this.g.LIZIZ.LIZ.getType() != 7 && this.g.LIZIZ.LIZ.getType() != 8) {
                    if (this.g.LIZIZ.LIZ.getType() != 0) {
                        super.LIZLLL();
                        return;
                    }
                    if (getHasLayout()) {
                        return;
                    }
                    setHasLayout(true);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[ReplyStickerView:layoutViewPosition] config: ");
                    sb.append(getConfig().LIZ);
                    sb.append(", ");
                    sb.append(getConfig().LIZIZ);
                    sb.append(", ");
                    sb.append(getConfig().LIZJ);
                    sb.append(", ");
                    sb.append(getConfig().LIZLLL);
                    sb.append(", ");
                    sb.append(getConfig().LJIIIIZZ);
                    sb.append(", ");
                    sb.append(getConfig().LJII);
                    C737430SpW.LIZ(StringBuilderCache.release(sb));
                    getCoreView().setVisibility(4);
                    LJII();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[ReplyStickerView:layoutViewPosition] useWidthInstead: coreView.translationX: ");
                    sb2.append(getCoreView().getTranslationX());
                    C737430SpW.LIZ(StringBuilderCache.release(sb2));
                    getCoreView().setTranslationX(this.g.LIZIZ.LIZ.getTranslationX());
                    getCoreView().setTranslationY(this.g.LIZIZ.LIZ.getTranslationY());
                    LJIIL(getConfig().LJIIIIZZ);
                    LJIIJJI(getConfig().LJII);
                    getCoreView().setVisibility(0);
                    return;
                }
                super.LIZLLL();
                float fLIZ = C734770SlE.LIZ(getConfig().LIZJ, null);
                if (fLIZ < UIUtils.dip2Px(getContext(), 60.0f)) {
                    LJIIJ(UIUtils.dip2Px(getContext(), 60.0f) - fLIZ, 0.0f);
                }
            }

            @Override // com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.ru.st.rep5.ui.ReplyStickerView", "com_ss_android_ugc_gamora_editor_v2_sticker_interact2_runtime_sticker_reply_ui_ReplyStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v1, types: [com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerNewViewV2, com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView] */
            /* JADX WARN: Type inference failed for: r3v2, types: [com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerNewViewV2, com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView] */
            /* JADX WARN: Type inference failed for: r3v3, types: [com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerNewViewV1, com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView] */
            /* JADX WARN: Type inference failed for: r3v4, types: [com.ss.android.ugc.aweme.comment.sticker.view.VideoReplyStickerView] */
            /* JADX WARN: Type inference failed for: r3v6, types: [com.ss.android.ugc.aweme.comment.sticker.view.CommentStickerView] */
            {
                int i;
                QaCommentStickerView qaCommentStickerView;
                super(context, null, 0, model.LIZ, coordinateTransformer);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
                this.g = model;
                CommentVideoModel commentVideoModel = model.LIZIZ.LIZ;
                switch (commentVideoModel.getType()) {
                    case 1:
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        ?? videoReplyStickerView = new VideoReplyStickerView(context2, null);
                        videoReplyStickerView.LIZLLL(commentVideoModel, null);
                        qaCommentStickerView = videoReplyStickerView;
                        break;
                    case 2:
                        Context context3 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        ?? commentStickerNewViewV1 = new CommentStickerNewViewV1(context3);
                        commentStickerNewViewV1.LIZLLL(commentVideoModel, null);
                        qaCommentStickerView = commentStickerNewViewV1;
                        break;
                    case 3:
                        Context context4 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        ?? commentStickerNewViewV2 = new CommentStickerNewViewV2(context4);
                        commentStickerNewViewV2.LIZLLL(commentVideoModel, null);
                        qaCommentStickerView = commentStickerNewViewV2;
                        break;
                    case 4:
                        Context context5 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        ?? commentStickerNewViewV22 = new CommentStickerNewViewV2(context5);
                        commentStickerNewViewV22.LIZLLL(commentVideoModel, null);
                        qaCommentStickerView = commentStickerNewViewV22;
                        break;
                    case 5:
                    default:
                        Context context6 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        ?? commentStickerView = new CommentStickerView(context6);
                        commentStickerView.LIZLLL(commentVideoModel, null);
                        qaCommentStickerView = commentStickerView;
                        break;
                    case 6:
                    case 7:
                    case 8:
                        Context context7 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                        QaCommentStickerView qaCommentStickerView2 = new QaCommentStickerView(context7, null);
                        int type = commentVideoModel.getType();
                        if (type != 6) {
                            if (type != 7) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                        } else {
                            i = 0;
                        }
                        qaCommentStickerView2.setStyle(i);
                        qaCommentStickerView2.LIZLLL(commentVideoModel, null);
                        qaCommentStickerView = qaCommentStickerView2;
                        break;
                }
                qaCommentStickerView.setVisibility(0);
                qaCommentStickerView.setAlpha(getConfig().LJIIJJI);
                getStickerContentContainer().addView(qaCommentStickerView, new FrameLayout.LayoutParams(-2, -2));
                this.h = qaCommentStickerView;
            }
        };
    }
}
