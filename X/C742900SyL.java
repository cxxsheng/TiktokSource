package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.interact.animator.SocialTouchableEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerEditingLayout;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use HashTagStickerEditComponent instead", replaceWith = @ReplaceWith(expression = "HashTagStickerEditComponent", imports = {}))
/* renamed from: X.0SyL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742900SyL extends C742890SyK<C0U4F> {
    public final HashtagStruct getHashTagStruct() {
        C0U27 c0u27;
        HashtagStruct hashTagStruct;
        BaseSocialStickerInputView<C0U4F> mBaseView = getMBaseView();
        if (!(mBaseView instanceof C0U27) || (c0u27 = (C0U27) mBaseView) == null || (hashTagStruct = c0u27.getHashTagStruct()) == null) {
            return new HashtagStruct();
        }
        return hashTagStruct;
    }

    public C742900SyL(Context context) {
        super(context);
        this.H = LIZJ();
    }

    @Override // X.C742890SyK, X.C742870SyI, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.so.has4.HashTagStickerView", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_social_hashtag_HashTagStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJIIZ(HashTagStickerEditingLayout hashTagStickerEditingLayout, HashtagStruct hashtagStruct) {
        if (getMBaseView() == null) {
            setMBaseView(hashTagStickerEditingLayout.LIZLLL());
            BaseSocialStickerInputView<C0U4F> mBaseView = getMBaseView();
            Intrinsics.checkNotNull(mBaseView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerInputView");
            mBaseView.getClass();
            AVChallenge aVChallenge = new AVChallenge();
            if (hashtagStruct != null) {
                aVChallenge.challengeName = hashtagStruct.getHashtagName();
            }
            C0U4G c0u4g = new C0U4G();
            c0u4g.LIZIZ(aVChallenge);
            mBaseView.setCurModel(C0U4F.LIZ(c0u4g, false));
            mBaseView.LJIIIZ();
            SocialTouchableEditText mEditTextView = mBaseView.getMEditTextView();
            mEditTextView.setIsDisableTouch(true);
            C811990VmU.LIZIZ(mEditTextView, false);
        }
        View view = this.g;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
        View view2 = this.g;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) view2).addView(getMBaseView());
    }
}
