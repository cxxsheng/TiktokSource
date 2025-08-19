package com.bytedance.android.live.liveinteract.voicechat.fight.view;

import X.C0XNL;
import X.InterfaceC307730Bv6;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.widget.GradientTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class FightTitleTextView extends GradientTextView {
    public final Pattern d;
    public final Pattern e;
    public InterfaceC307730Bv6 f;
    public InterfaceC307730Bv6 g;

    @Override // com.bytedance.android.livesdk.widget.GradientTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.fig.v.fig1", "com_bytedance_android_live_liveinteract_voicechat_fight_view_FightTitleTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPkTitle(String str) {
        Matcher matcher;
        if (!TextUtils.isEmpty(str) && this.f != null && this.g != null && str != null && !TextUtils.isEmpty(str) && this.d.matcher(str).find() && this.e.matcher(str).find()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            try {
                Matcher matcher2 = this.d.matcher(str);
                if (matcher2 == null || (matcher = this.e.matcher(str)) == null) {
                    return;
                }
                while (matcher2.find()) {
                    InterfaceC307730Bv6 interfaceC307730Bv6 = this.f;
                    Intrinsics.checkNotNull(interfaceC307730Bv6);
                    spannableStringBuilder.setSpan(interfaceC307730Bv6.LIZ(), matcher2.start(0), matcher2.end(0), 17);
                }
                while (matcher.find()) {
                    InterfaceC307730Bv6 interfaceC307730Bv62 = this.g;
                    Intrinsics.checkNotNull(interfaceC307730Bv62);
                    spannableStringBuilder.setSpan(interfaceC307730Bv62.LIZ(), matcher.start(0), matcher.end(0), 17);
                }
                setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.fig.v.fig1", "sepktit", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setPkTitle make exception: ");
                sb.append(e.getMessage());
                ALogger.e("FightTitleTextView", StringBuilderCache.release(sb));
                return;
            }
        }
        setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FightTitleTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[^\\d]+");
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
        this.d = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[\\d]+");
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2, "compile(...)");
        this.e = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2;
    }
}
