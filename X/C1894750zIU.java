package X;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.ugc.aweme.LabelTextInfo;
import com.ss.ugc.aweme.LabelTextStyle;
import defpackage.v2;
import java.text.BreakIterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0zIU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894750zIU extends DuxTextView implements InterfaceC687070QqU {
    public LabelTextInfo i;
    public C1900070zR4 j;

    public C1894750zIU() {
        throw null;
    }

    @Override // X.InterfaceC687070QqU
    public final void release(Object obj) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1894750zIU(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.tag.tem.el.tem14", "com_ss_android_ugc_aweme_feed_tag_template_element_TemplateTagText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0zR4, android.text.TextWatcher] */
    public final void LJIJJLI(Object obj) {
        boolean z;
        Object objCreateFailure;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (!(obj instanceof LabelTextInfo)) {
            return;
        }
        LabelTextInfo labelTextInfo = (LabelTextInfo) obj;
        this.i = labelTextInfo;
        final LabelTextStyle labelTextStyle = labelTextInfo.style;
        if (labelTextStyle == null) {
            return;
        }
        setGravity(16);
        int i = labelTextStyle.size;
        if (i <= 0) {
            i = 12;
        }
        setTextSize(1, C1670080tS7.LIZIZ(i));
        String str = labelTextStyle.fontColor;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            str = "#161823";
        }
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.tag.tem.el.tem14", "app1sty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str2 = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = num.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        }
        setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        if (labelTextStyle.bold) {
            setTypeface(getTypeface(), 1);
        }
        final int i2 = labelTextStyle.maxCharacter;
        if (i2 <= 0) {
            i2 = 10;
        }
        if (this.j == null) {
            ?? r0 = new TextWatcher() { // from class: X.0zR4
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                    boolean z2;
                    if (charSequence == null) {
                        return;
                    }
                    String string = StringsKt__StringsKt.removeSuffix(charSequence, "...").toString();
                    this.a.getClass();
                    BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                    characterInstance.setText(string);
                    int i6 = 0;
                    while (characterInstance.next() != -1) {
                        i6++;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTextChanged: s: ");
                    sb.append((Object) charSequence);
                    sb.append(", s.length: ");
                    sb.append(charSequence.length());
                    sb.append(", visualCount = ");
                    sb.append(i6);
                    sb.append(", maxLength: ");
                    sb.append(i2);
                    C1900080zR5.LIZ("TemplateTagText", StringBuilderCache.release(sb), false);
                    int i7 = i2;
                    if (i6 <= i7) {
                        return;
                    }
                    if (labelTextStyle.omitStrategy == 0) {
                        z2 = true;
                        if (i6 == i7 + 3 && StringsKt__StringsKt.endsWith$default(charSequence, (CharSequence) "...", false, 2, (Object) null)) {
                            C1900080zR5.LIZ("TemplateTagText", "onTextChanged: endsWith ..., pass", false);
                            return;
                        }
                    } else {
                        z2 = false;
                    }
                    CharSequence charSequenceSubstringSafely = FeedDescExternalKt.substringSafely(charSequence, 0, i2);
                    if (z2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((Object) charSequenceSubstringSafely);
                        sb2.append("...");
                        charSequenceSubstringSafely = StringBuilderCache.release(sb2);
                    }
                    this.a.setText(charSequenceSubstringSafely);
                }
            };
            this.j = r0;
            addTextChangedListener(r0);
        }
        LabelTextInfo labelTextInfo2 = this.i;
        if (labelTextInfo2 != null) {
            str2 = labelTextInfo2.content;
        }
        setText(str2);
    }
}
