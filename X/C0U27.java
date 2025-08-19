package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.interact.animator.SocialTouchableEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use HashTagStickerEditComponent instead", replaceWith = @ReplaceWith(expression = "HashTagStickerEditComponent", imports = {}))
/* renamed from: X.0U27, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U27 extends BaseSocialStickerInputView<C0U4F> {
    public Integer k;
    public Drawable l;

    /* renamed from: m, reason: collision with root package name */
    public Float f2310m;

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public final float LJ() {
        return 16.0f;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public final float LJFF() {
        return 0.7826087f;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public final int LJI() {
        return 23;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public final int LJII() {
        return 12;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public int getLayoutResId() {
        return R.layout.__res_0x7f0d1fa7;
    }

    public final Drawable getIconDrawable() {
        return this.l;
    }

    public final Float getIconHeightToWidth() {
        return this.f2310m;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public Integer getInputHint() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public final SocialTouchableEditText LIZJ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hyz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (SocialTouchableEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public final TextView LIZLLL() {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2j__res_0x7f0ab9a7);
        Intrinsics.checkNotNull(textView);
        return textView;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public String getContent() {
        AVChallenge aVChallenge;
        C0U4F curModel = getCurModel();
        if (curModel != null && (aVChallenge = curModel.LIZ) != null) {
            return aVChallenge.challengeName;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public final void LJIIIZ() {
        String string;
        int length;
        String content = getContent();
        Editable text = getMEditTextView().getText();
        if (text != null) {
            string = text.toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, content)) {
            return;
        }
        getMEditTextView().setText(content);
        SocialTouchableEditText mEditTextView = getMEditTextView();
        if (content != null) {
            length = content.length();
        } else {
            length = 0;
        }
        mEditTextView.setSelection(Math.min(20, length));
    }

    public final HashtagStruct getHashTagStruct() {
        String challengeName;
        AVChallenge aVChallenge;
        if (getCurModel() != null) {
            HashtagStruct hashtagStruct = new HashtagStruct();
            C0U4F curModel = getCurModel();
            if (curModel == null || (aVChallenge = curModel.LIZ) == null || (challengeName = aVChallenge.getChallengeName()) == null) {
                challengeName = "";
            }
            hashtagStruct.setHashtagName(challengeName);
            return hashtagStruct;
        }
        return new HashtagStruct();
    }

    public final void setIconDrawable(Drawable drawable) {
        this.l = drawable;
    }

    public final void setIconHeightToWidth(Float f) {
        this.f2310m = f;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public void setInputHint(Integer num) {
        this.k = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0U27(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = Integer.valueOf(R.string.__res_0x7f1120cc);
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.has4.HashTagStickerInputView", "com_ss_android_ugc_aweme_sticker_interact_animator_hashtag_HashTagStickerInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public void setIconSizeWithTextSizeInSp(float f) {
        Drawable drawable = this.l;
        if (drawable != null) {
            float iconToTextSizeRatio = getIconToTextSizeRatio() * f;
            Float f2 = this.f2310m;
            Intrinsics.checkNotNull(f2);
            float fFloatValue = f2.floatValue() * iconToTextSizeRatio;
            SpannableString spannableString = new SpannableString(" ");
            drawable.setBounds(0, 0, (int) C04AB.LIZIZ(getContext(), iconToTextSizeRatio), (int) C04AB.LIZIZ(getContext(), fFloatValue));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ImageSpan(drawable), 0, 1, 34);
            getMIconView().setText(spannableString);
        }
        super.setIconSizeWithTextSizeInSp(f);
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public final int LIZIZ(String iconString, String textString) {
        Intrinsics.checkNotNullParameter(iconString, "iconString");
        Intrinsics.checkNotNullParameter(textString, "textString");
        if (this.l != null) {
            char[] chars = Character.toChars(59648);
            Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
            return super.LIZIZ(new String(chars), textString);
        }
        return super.LIZIZ(iconString, textString);
    }
}
