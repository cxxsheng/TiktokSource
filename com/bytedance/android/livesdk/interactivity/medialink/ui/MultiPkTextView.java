package com.bytedance.android.livesdk.interactivity.medialink.ui;

import X.C0XNL;
import X.InterfaceC307740Bv7;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.view.NoPaddingTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MultiPkTextView extends NoPaddingTextView {
    public final Pattern a;
    public final Pattern b;
    public InterfaceC307740Bv7 c;
    public InterfaceC307740Bv7 d;

    @Override // com.bytedance.android.livesdk.chatroom.view.NoPaddingTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.ui.mul27", "com_bytedance_android_livesdk_interactivity_medialink_ui_MultiPkTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setContent(String str) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        boolean z;
        if (!TextUtils.isEmpty(str) && this.c != null && this.d != null && str != null && !TextUtils.isEmpty(str)) {
            try {
                if (this.a.matcher(str).find() && this.b.matcher(str).find()) {
                    z = true;
                } else {
                    z = false;
                }
                objCreateFailure = Boolean.valueOf(z);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.int.med2.ui.mul27", "iscom51te", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                try {
                    objCreateFailure2 = this.a.matcher(str);
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.li.int.med2.ui.mul27", "secon2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                Object obj = null;
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                Matcher matcher = (Matcher) objCreateFailure2;
                if (matcher == null) {
                    return;
                }
                try {
                    objCreateFailure3 = this.b.matcher(str);
                    Result.m1866constructorimpl(objCreateFailure3);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.a.li.int.med2.ui.mul27", "secon2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure3 = ResultKt.createFailure(th3);
                    Result.m1866constructorimpl(objCreateFailure3);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure3)) {
                    obj = objCreateFailure3;
                }
                Matcher matcher2 = (Matcher) obj;
                if (matcher2 == null) {
                    return;
                }
                while (matcher.find()) {
                    InterfaceC307740Bv7 interfaceC307740Bv7 = this.c;
                    Intrinsics.checkNotNull(interfaceC307740Bv7);
                    spannableStringBuilder.setSpan(interfaceC307740Bv7.LIZ(), matcher.start(0), matcher.end(0), 17);
                }
                while (matcher2.find()) {
                    InterfaceC307740Bv7 interfaceC307740Bv72 = this.d;
                    Intrinsics.checkNotNull(interfaceC307740Bv72);
                    spannableStringBuilder.setSpan(interfaceC307740Bv72.LIZ(), matcher2.start(0), matcher2.end(0), 17);
                }
                setText(spannableStringBuilder);
                return;
            }
        }
        setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiPkTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[^\\d]+");
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
        this.a = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[\\d]+");
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2, "compile(...)");
        this.b = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2;
    }
}
