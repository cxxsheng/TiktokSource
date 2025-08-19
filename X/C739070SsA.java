package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatEditText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.HashTagStickerNewStyle;
import com.ss.android.ugc.aweme.sticker.hashtag.HashTagInteractStickerViewNew;
import com.ss.android.ugc.aweme.sticker.interact.animator.SocialTouchableEditText;
import com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender;
import com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.ui.HashTagStickerCoreView;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.ui.InteractStickerIconTextView2;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0SsA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739070SsA extends BaseInteractStickerRender<HashTagSticker> {
    public final C739080SsB LIZLLL;
    public final C739060Ss9 LJ;

    @Override // com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender
    public final InteractStickerContentView LJJIII() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender
    public final void LJJIIJ() {
        String str;
        InteractStickerIconTextView2 interactStickerIconTextView2;
        if (!this.LIZLLL.LIZIZ.getContent().hashtagNewStyle) {
            View coreView = getCoreView();
            if ((coreView instanceof HashTagStickerCoreView) && (interactStickerIconTextView2 = (InteractStickerIconTextView2) coreView) != null) {
                interactStickerIconTextView2.LIZJ(this.LIZLLL.LIZIZ.getContent().getHashtagName());
            }
            TimonTransmit.android_view_View_post(this.LJ, new Runnable() { // from class: X.0SsD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LJII();
                }
            });
            return;
        }
        String hashtagName = this.LIZLLL.LIZIZ.getContent().getHashtagName();
        View coreView2 = getCoreView();
        Intrinsics.checkNotNull(coreView2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.hashtag.HashTagInteractStickerViewNew");
        HashTagInteractStickerViewNew hashTagInteractStickerViewNew = (HashTagInteractStickerViewNew) coreView2;
        DuxTextView titleTv = hashTagInteractStickerViewNew.getTitleTv();
        if (titleTv != null) {
            if (hashtagName != null) {
                str = hashtagName;
            } else {
                str = "";
            }
            titleTv.setText(str);
        }
        AppCompatEditText titleEt = hashTagInteractStickerViewNew.getTitleEt();
        if (titleEt == null) {
            return;
        }
        titleEt.setText(hashtagName);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Ss9] */
    public C739070SsA(Context context, C739080SsB model, C734710Sl8 coordinateTransformer) {
        super(model.LIZ);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        this.LIZLLL = model;
        this.LJ = new InteractStickerContentView(context, model, coordinateTransformer) { // from class: X.0Ss9
            public final ViewGroup g;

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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.ru.st.has4.newhashtag.HashTagStickerWrapperView", "com_ss_android_ugc_gamora_editor_v2_sticker_interact2_runtime_sticker_hashtag_newhashtag_HashTagStickerWrapperView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                HashTagStickerCoreView hashTagStickerCoreView;
                super(context, null, 0, model.LIZ, coordinateTransformer);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
                if (HashTagStickerNewStyle.getEnable() && model.LIZIZ.getContent().hashtagNewStyle) {
                    HashTagInteractStickerViewNew hashTagInteractStickerViewNew = new HashTagInteractStickerViewNew(context, null);
                    hashTagInteractStickerViewNew.D1(model.LIZIZ.getContent());
                    getStickerContentContainer().addView(hashTagInteractStickerViewNew, new FrameLayout.LayoutParams(-2, -2));
                    hashTagStickerCoreView = hashTagInteractStickerViewNew;
                } else {
                    HashTagStickerCoreView hashTagStickerCoreView2 = new HashTagStickerCoreView(context, null, 6);
                    SocialTouchableEditText editText = hashTagStickerCoreView2.getEditText();
                    editText.setIsDisableTouchWithFocus(true);
                    editText.setFocusable(false);
                    editText.setFocusableInTouchMode(false);
                    hashTagStickerCoreView2.LIZLLL(model.LIZIZ.getExtraStyle());
                    hashTagStickerCoreView2.LIZJ(model.LIZIZ.getContent().getHashtagName());
                    getStickerContentContainer().addView(hashTagStickerCoreView2, new FrameLayout.LayoutParams(-2, -2));
                    hashTagStickerCoreView = hashTagStickerCoreView2;
                }
                this.g = hashTagStickerCoreView;
            }
        };
    }
}
