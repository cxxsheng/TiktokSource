package X;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.security.privicy.ImAbSendMessageCheckBindToastSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lu0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561850Lu0 {
    public static final C561850Lu0 LIZ = new C561850Lu0();

    static {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("请阅读：");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, spannableString.length(), 17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(16, true), 0, spannableString.length(), 17);
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) "当非QA人员，您可关闭该信息上报。");
        SpannableString spannableString2 = new SpannableString("当您作为QA人员，建议保持当前默认选项。");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ForegroundColorSpan(-65536), 0, spannableString2.length(), 17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new StyleSpan(1), 0, spannableString2.length(), 17);
        SpannableStringBuilder spannableStringBuilderAppend2 = spannableStringBuilderAppend.append((CharSequence) spannableString2).append((CharSequence) "后续可去IM测试页后续可去");
        SpannableString spannableString3 = new SpannableString("IM测试页（长按会话cell触发）-> 点击 「切换消息串发信息补充上报」 进行关闭");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString3, new ForegroundColorSpan(-16711936), 0, spannableString3.length(), 17);
        SpannableStringBuilder spannableStringBuilderAppend3 = spannableStringBuilderAppend2.append((CharSequence) spannableString3).append((CharSequence) "\n");
        SpannableString spannableString4 = new SpannableString("收集说明：");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString4, new StyleSpan(1), 0, spannableString4.length(), 17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString4, new AbsoluteSizeSpan(16, true), 0, spannableString4.length(), 17);
        spannableStringBuilderAppend3.append((CharSequence) spannableString4).append((CharSequence) "当收到本弹窗，代表检测到您发送了消息且未接入串发监控方案(如果已经接入则不会发送该信息)，系统会收集当前的堆栈信息(只会在测试包具有该功能)，以便于收集消息发送的场景入口，使用过程中因收集堆栈信息或有一些卡顿属正常现象。本弹窗只会弹出一次，后续收集时只会发送toast提示");
    }

    public static void LIZ(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        ((Boolean) ImAbSendMessageCheckBindToastSettings.LIZ.getValue()).booleanValue();
    }
}
