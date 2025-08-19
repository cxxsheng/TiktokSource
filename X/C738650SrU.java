package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender;
import com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.mention.ui.MentionStickerCoreView;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.ui.InteractStickerIconTextView2;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0SrU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738650SrU extends BaseInteractStickerRender<C737040Sot> {
    public final C738660SrV LIZLLL;
    public final C738670SrW LJ;

    @Override // com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender
    public final InteractStickerContentView LJJIII() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender
    public final void LJJIIJ() {
        InteractStickerIconTextView2 interactStickerIconTextView2;
        View coreView = getCoreView();
        if ((coreView instanceof MentionStickerCoreView) && (interactStickerIconTextView2 = (InteractStickerIconTextView2) coreView) != null) {
            interactStickerIconTextView2.LIZJ(this.LIZLLL.LIZIZ.getContent().getUsername());
        }
        TimonTransmit.android_view_View_post(this.LJ, new Runnable() { // from class: X.0Sov
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LJII();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0SrW] */
    public C738650SrU(final Context context, final C738660SrV model, final C734710Sl8 coordinateTransformer) {
        super(model.LIZ);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        this.LIZLLL = model;
        this.LJ = new InteractStickerContentView(context, model, coordinateTransformer) { // from class: X.0SrW
            public final MentionStickerCoreView g;

            @Override // com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView
            public View getCoreView() {
                return this.g;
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.ru.st.men2.ui.MentionStickerView", "com_ss_android_ugc_gamora_editor_v2_sticker_interact2_runtime_sticker_mention_ui_MentionStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0, model.LIZ, coordinateTransformer);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
                MentionStickerCoreView mentionStickerCoreView = new MentionStickerCoreView(context, null, 6);
                mentionStickerCoreView.getEditText().setIsDisableTouchWithFocus(true);
                mentionStickerCoreView.LIZLLL(model.LIZIZ.getExtraStyle());
                mentionStickerCoreView.LIZJ(model.LIZIZ.getContent().getUsername());
                getStickerContentContainer().addView(mentionStickerCoreView, new FrameLayout.LayoutParams(-2, -2));
                this.g = mentionStickerCoreView;
            }
        };
    }
}
