package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.interact.animator.SocialTouchableEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use GrootStickerCoreView instead", replaceWith = @ReplaceWith(expression = "GrootStickerCoreView", imports = {}))
/* renamed from: X.0U1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769910U1y extends BaseSocialStickerInputView<GrootDetailInfoStruct> {
    public LinearLayout k;
    public SpannableString l;

    /* renamed from: m, reason: collision with root package name */
    public C769900U1x f2307m;
    public GrootDetailInfoStruct n;
    public Typeface o;
    public Integer p;
    public int[] q;
    public Integer r;
    public Drawable s;

    /* renamed from: t, reason: collision with root package name */
    public SpannableString f2308t;

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public final int LJI() {
        return 24;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public int getLayoutResId() {
        return R.layout.__res_0x7f0d1f9f;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public GrootDetailInfoStruct getCurModel() {
        return this.n;
    }

    public final Drawable getInputBackground() {
        return this.s;
    }

    public final Integer getInputTextBold() {
        return this.p;
    }

    public final Integer getInputTextColor() {
        return this.r;
    }

    public final int[] getInputTextColorArray() {
        return this.q;
    }

    public final Typeface getInputTextTypeface() {
        return this.o;
    }

    public final SpannableString getUnRecognizedIconSpannable() {
        return this.f2308t;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public final SocialTouchableEditText LIZJ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hyy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (SocialTouchableEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public final TextView LIZLLL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2j__res_0x7f0ab9a6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public String getContent() {
        GrootDetailInfoStruct curModel = getCurModel();
        if (curModel != null) {
            return curModel.getSpeciesName();
        }
        return null;
    }

    public final GrootDetailInfoStruct getGrootStruct() {
        GrootDetailInfoStruct grootDetailInfoStructBuild;
        GrootDetailInfoStruct curModel = getCurModel();
        if (curModel == null || (grootDetailInfoStructBuild = GrootDetailInfoStruct.build(curModel)) == null) {
            return new GrootDetailInfoStruct();
        }
        return grootDetailInfoStructBuild;
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public final void LJIIIZ() {
        String string;
        String content = getContent();
        Editable text = getMEditTextView().getText();
        C769900U1x c769900U1x = null;
        if (text != null) {
            string = text.toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, content)) {
            return;
        }
        getMEditTextView().setText(content);
        C769900U1x c769900U1x2 = this.f2307m;
        if (c769900U1x2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputViewDelegate");
        } else {
            c769900U1x = c769900U1x2;
        }
        c769900U1x.LIZ(getCurModel());
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public final void LJIIIIZZ() throws Resources.NotFoundException {
        this.l = new SpannableString(" ");
        Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f0823b5);
        drawable.setBounds(0, 0, (int) C04AB.LIZIZ(getContext(), 20.0f), (int) C04AB.LIZIZ(getContext(), 20.0f));
        ImageSpan imageSpan = new ImageSpan(drawable);
        SpannableString spannableString = this.l;
        if (spannableString != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, imageSpan, 0, 1, 34);
        }
        super.LJIIIIZZ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hf8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.k = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        getMEditTextView().addTextChangedListener(new TextWatcher() { // from class: X.0U1z
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
                boolean zAreEqual = Intrinsics.areEqual(s.toString(), this.a.getResources().getString(R.string.__res_0x7f1137e7));
                C769900U1x c769900U1x = null;
                if (zAreEqual) {
                    LinearLayout linearLayout = this.a.k;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                        linearLayout = null;
                    }
                    linearLayout.setBackground(this.a.getInputBackground());
                    if (this.a.getUnRecognizedIconSpannable() != null) {
                        this.a.getMIconView().setText(this.a.getUnRecognizedIconSpannable());
                    } else {
                        this.a.getMIconView().setTypeface(Typeface.createFromAsset(this.a.getContext().getAssets(), "hashtag_sticker_iconfont.ttf"));
                        TextView mIconView = this.a.getMIconView();
                        char[] chars = Character.toChars(59648);
                        Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
                        mIconView.setText(new String(chars));
                        this.a.getMIconView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f060548));
                    }
                    if (this.a.getInputTextColorArray() != null) {
                        this.a.getMEditTextView().setShaderColors(this.a.getInputTextColorArray());
                    } else if (this.a.getInputTextColor() != null) {
                        SocialTouchableEditText mEditTextView = this.a.getMEditTextView();
                        Integer inputTextColor = this.a.getInputTextColor();
                        Intrinsics.checkNotNull(inputTextColor);
                        mEditTextView.setTextColor(inputTextColor.intValue());
                    }
                    this.a.getMEditTextView().setTextSize(23.0f);
                    SocialTouchableEditText mEditTextView2 = this.a.getMEditTextView();
                    Typeface inputTextTypeface = this.a.getInputTextTypeface();
                    Integer inputTextBold = this.a.getInputTextBold();
                    Intrinsics.checkNotNull(inputTextBold);
                    mEditTextView2.setTypeface(inputTextTypeface, inputTextBold.intValue());
                } else if (!Intrinsics.areEqual(s.toString(), this.a.getResources().getString(R.string.__res_0x7f1137e7))) {
                    this.a.getMEditTextView().setShaderColors(null);
                    this.a.getMEditTextView().setTextSize(this.a.getMaxTextSize());
                    this.a.getMEditTextView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.TextReverse));
                    this.a.getMEditTextView().setTypeface(null, 0);
                    this.a.getMIconView().setTypeface(Typeface.createFromAsset(this.a.getContext().getAssets(), "hashtag_sticker_iconfont.ttf"));
                    this.a.getMIconView().setText(this.a.l);
                    LinearLayout linearLayout2 = this.a.k;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                        linearLayout2 = null;
                    }
                    linearLayout2.setBackground(this.a.getResources().getDrawable(R.drawable.__res_0x7f080b7f));
                }
                C769900U1x c769900U1x2 = this.a.f2307m;
                if (c769900U1x2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputViewDelegate");
                } else {
                    c769900U1x = c769900U1x2;
                }
                View view = c769900U1x.LIZIZ;
                if (view != null) {
                    C0U20.LIZIZ(view, zAreEqual);
                }
                C1050103wu c1050103wu = c769900U1x.LIZ;
                if (c1050103wu != null) {
                    C0U20.LIZIZ(c1050103wu, !zAreEqual);
                }
                this.a.invalidate();
            }
        });
        C769900U1x c769900U1x = new C769900U1x();
        this.f2307m = c769900U1x;
        LinearLayout originStickerView = this.k;
        if (originStickerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            originStickerView = null;
        }
        Intrinsics.checkNotNullParameter(originStickerView, "originStickerView");
        c769900U1x.LIZIZ = originStickerView;
        originStickerView.setVisibility(8);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1050103wu c1050103wu = new C1050103wu(context);
        c769900U1x.LIZ = c1050103wu;
        addView(c1050103wu);
    }

    public final void setInputBackground(Drawable drawable) {
        this.s = drawable;
    }

    public final void setInputTextBold(Integer num) {
        this.p = num;
    }

    public final void setInputTextColor(Integer num) {
        this.r = num;
    }

    public final void setInputTextColorArray(int[] iArr) {
        this.q = iArr;
    }

    public final void setInputTextTypeface(Typeface typeface) {
        this.o = typeface;
    }

    public final void setUnRecognizedIconSpannable(SpannableString spannableString) {
        this.f2308t = spannableString;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C769910U1y(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView
    public void setCurModel(GrootDetailInfoStruct grootDetailInfoStruct) {
        C769900U1x c769900U1x = this.f2307m;
        if (c769900U1x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputViewDelegate");
            c769900U1x = null;
        }
        c769900U1x.LIZ(grootDetailInfoStruct);
        this.n = grootDetailInfoStruct;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.so.gro1.GrootStickerInputView", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_social_groot_GrootStickerInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
