package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.DuxDialogUtils;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS148S1200000_19;
import kotlin.jvm.internal.ALambdaS195S1100000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0VLL, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VLL {
    public static final C0VLL LIZ = new C0VLL();

    public static void LIZIZ(Integer num, Function0 handleFromSmsTab, Function0 handleFromPasswordTab) {
        Intrinsics.checkNotNullParameter(handleFromSmsTab, "handleFromSmsTab");
        Intrinsics.checkNotNullParameter(handleFromPasswordTab, "handleFromPasswordTab");
        if (num != null) {
            if (num.intValue() == 0) {
                handleFromSmsTab.invoke();
            } else {
                if (num.intValue() != 1) {
                    return;
                }
                handleFromPasswordTab.invoke();
            }
        }
    }

    public static void LIZJ(Context context, BaseAccountLoginFragment fragment, PhoneNumberUtil.PhoneNumber phone, boolean z, Function0 realSendCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(realSendCode, "realSendCode");
        CharSequence charSequenceLIZ = LIZ("重新发送验证码至", context, phone, false, z);
        C806930VeK c806930VeK = new C806930VeK(null);
        c806930VeK.LIZ = "手机号是否正确？";
        c806930VeK.LIZIZ = charSequenceLIZ;
        C806930VeK.LIZ(c806930VeK, "确认并发送", new ALambdaS148S1200000_19((BaseAccountFlowFragment) fragment, (BaseAccountFlowFragment) "手机号是否正确？", (String) realSendCode, (Function0<Unit>) 3));
        c806930VeK.LJIIIZ = new ALambdaS195S1100000_19(fragment, "手机号是否正确？", 6);
        c806930VeK.LJIILIIL = false;
        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823"));
        ALambdaS195S1100000_19 aLambdaS195S1100000_19 = new ALambdaS195S1100000_19(fragment, "手机号是否正确？", 7);
        c806930VeK.LJFF = "取消";
        c806930VeK.LJI = numValueOf;
        c806930VeK.LJII = aLambdaS195S1100000_19;
        c806930VeK.LJIIJ = AFLambdaS317S0000000_19.get$arr$(252);
        c806930VeK.LJIIJJI = new ALambdaS195S1100000_19(fragment, "手机号是否正确？", 8);
        DuxDialogUtils.LIZIZ(context, c806930VeK, "account_privacy_dialog");
        AccountMobHelper.LJIILLIIL(fragment, new C798140VCn("window", "submit", "手机号是否正确？"), false, null);
    }

    public static CharSequence LIZ(String desc, Context context, PhoneNumberUtil.PhoneNumber phone, boolean z, boolean z2) {
        String strRelease;
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phone, "phone");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06174f);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse);
        String strValueOf = String.valueOf(phone.getNationalNumber());
        if (phone.getCountryCode() == 86 && strValueOf.length() == 11) {
            if (z2) {
                strValueOf = PhoneNumberUtil.LJFF(phone);
            }
            StringBuilder sb = new StringBuilder(strValueOf);
            sb.insert(3, " ");
            sb.insert(8, " ");
            strValueOf = sb.toString();
            Intrinsics.checkNotNullExpressionValue(strValueOf, "toString(...)");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        if (!z && phone.getCountryCode() == 86) {
            strRelease = "";
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" +");
            sb3.append(phone.getCountryCode());
            sb3.append(' ');
            strRelease = StringBuilderCache.release(sb3);
        }
        sb2.append(strRelease);
        sb2.append(strValueOf);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(desc);
        sb4.append(strRelease2);
        String strRelease3 = StringBuilderCache.release(sb4);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease3);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), 0, desc.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22), desc.length(), strRelease3.length(), 33);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), desc.length(), strRelease3.length(), 33);
        return spannableStringBuilder;
    }

    public static void LIZLLL(Context context, BaseAccountLoginFragment fragment, PhoneNumberUtil.PhoneNumber phone, Function1 realSendVoiceCode, Function0 onDismiss) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(realSendVoiceCode, "realSendVoiceCode");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        CharSequence charSequenceLIZ = LIZ("", context, phone, false, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "1.确认手机号 ");
        spannableStringBuilder.append(charSequenceLIZ);
        spannableStringBuilder.append((CharSequence) " 是否填写正确\n2.检查短信是否被安全软件拦截\n3.使用语音验证码");
        C806930VeK c806930VeK = new C806930VeK(null);
        c806930VeK.LIZ = "收不到验证码？";
        c806930VeK.LIZIZ = spannableStringBuilder;
        C806930VeK.LIZ(c806930VeK, "发送语音验证码", new ALambdaS148S1200000_19(realSendVoiceCode, (Function1<? super Boolean, Unit>) fragment, (BaseAccountFlowFragment) "收不到验证码？", (String) 4));
        c806930VeK.LJIIIZ = new ALambdaS195S1100000_19(fragment, "收不到验证码？", 9);
        c806930VeK.LJIILIIL = false;
        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823"));
        ALambdaS195S1100000_19 aLambdaS195S1100000_19 = new ALambdaS195S1100000_19(fragment, "收不到验证码？", 10);
        c806930VeK.LJFF = "取消";
        c806930VeK.LJI = numValueOf;
        c806930VeK.LJII = aLambdaS195S1100000_19;
        c806930VeK.LJIIJ = new ALambdaS850S0100000_19(onDismiss, (Function0<? extends ArrayList<C0A26>>) 331);
        DuxDialogUtils.LIZIZ(context, c806930VeK, "account_privacy_dialog");
        AccountMobHelper.LJIILLIIL(fragment, new C798140VCn("window", "submit", "收不到验证码？"), false, null);
    }
}
