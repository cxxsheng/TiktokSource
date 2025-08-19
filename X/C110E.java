package X;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.LocalBasicUserService;
import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.110E, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C110E {
    @JvmStatic
    public static final void LIZLLL(TextView textView, LocalBasicUser user, String keyword) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(keyword)) {
            textView.setText(LocalBasicUserService.INSTANCE.getLocalBasicUserDisplayName(user));
            return;
        }
        if (user.getSearchType() == 3) {
            LocalBasicUserService localBasicUserService = LocalBasicUserService.INSTANCE;
            keyword = localBasicUserService.convertPinyinToChinese(localBasicUserService.getLocalBasicUserRemarkName(user), user.getRemarkNamePinYin(), user.getRemarkNamePinYinInitial(), keyword);
        } else if (user.getSearchType() == 2) {
            keyword = LocalBasicUserService.INSTANCE.convertPinyinToChinese(user.getNickName(), user.getNickNamePinYin(), user.getNickNamePinYinInitial(), keyword);
        }
        LIZ(0, textView, LocalBasicUserService.INSTANCE.getLocalBasicUserDisplayName(user), keyword);
    }

    @JvmStatic
    public static final void LJ(TextView textView, IMUser user, String keyword) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(keyword)) {
            textView.setText(UserNameUtils.LIZIZ(user, ""));
            return;
        }
        if (user.getSearchType() == 5) {
            keyword = IMProxy.get().getContactService().convertPinyinToChinese(UserNameUtils.LIZLLL(user), user.getRemarkPinyin(), user.getRemarkInitial(), keyword);
        } else if (user.getSearchType() == 3) {
            keyword = IMProxy.get().getContactService().convertPinyinToChinese(user.getNickName(), user.getNickNamePinyin(), user.getNickNameInitial(), keyword);
        }
        LIZ(0, textView, UserNameUtils.LIZIZ(user, ""), keyword);
    }

    @JvmStatic
    public static final void LIZ(int i, TextView textView, String str, String str2) {
        String keyword = str2;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060180);
        if (StringsKt__StringsKt.contains$default((CharSequence) keyword, (CharSequence) ".", false, 2, (Object) null)) {
            keyword = StringsKt__StringsJVMKt.replace$default(keyword, ".", "\\.", false, 4, (Object) null);
        }
        SpannableString spannableString = new SpannableString(str);
        try {
            Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(keyword);
            Intrinsics.checkNotNull(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
            try {
                Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(spannableString);
                if (matcher.find()) {
                    int iStart = matcher.start();
                    int iEnd = matcher.end();
                    if (iStart >= i) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), iStart, iEnd, 33);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ut.sea156", "ghigligkwo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } catch (PatternSyntaxException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fol.ut.sea156", "ghigligkwo", "java/util/regex/PatternSyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        textView.setText(spannableString);
    }

    @JvmStatic
    public static final void LIZIZ(TextView textView, LocalBasicUser localBasicUser, String keyword, String str) {
        String uniqueId;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (textView != null && localBasicUser != null) {
            if (TextUtils.isEmpty(keyword)) {
                textView.setVisibility(8);
            } else if (localBasicUser.getSearchType() == 3) {
                if (TextUtils.isEmpty(localBasicUser.getSignature())) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(localBasicUser.getSignature());
                    textView.setVisibility(0);
                }
            } else if (localBasicUser.getSearchType() == 2) {
                if (TextUtils.isEmpty(localBasicUser.getRemarkName())) {
                    if (TextUtils.isEmpty(localBasicUser.getSignature())) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(localBasicUser.getSignature());
                        textView.setVisibility(0);
                    }
                } else {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f1131d6, localBasicUser.getNickName());
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    LIZ(3, textView, string, LocalBasicUserService.INSTANCE.convertPinyinToChinese(localBasicUser.getNickName(), localBasicUser.getNickNamePinYin(), localBasicUser.getNickNamePinYinInitial(), keyword));
                    textView.setVisibility(0);
                }
            } else if (localBasicUser.getSearchType() == 1) {
                if (TextUtils.isEmpty(localBasicUser.getUniqueId())) {
                    uniqueId = localBasicUser.getShortId();
                } else {
                    uniqueId = localBasicUser.getUniqueId();
                }
                LocalBasicUserService localBasicUserService = LocalBasicUserService.INSTANCE;
                String strConvertChineseToPinyin = localBasicUserService.convertChineseToPinyin(uniqueId);
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = strConvertChineseToPinyin.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String strConvertPinyinToChinese = localBasicUserService.convertPinyinToChinese(uniqueId, lowerCase, localBasicUserService.convertChineseToPinyinInitial(uniqueId), keyword);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f113a77));
                sb.append(uniqueId);
                LIZ(4, textView, StringBuilderCache.release(sb), strConvertPinyinToChinese);
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            if (!TextUtils.isEmpty(str)) {
                textView.setText(str);
                textView.setVisibility(0);
            }
        }
    }

    @JvmStatic
    public static final void LIZJ(TextView textView, IMUser iMUser, String str, String str2) {
        if (textView != null && iMUser != null) {
            if (TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(iMUser.getSignature())) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(iMUser.getSignature());
                    textView.setVisibility(0);
                }
            } else if (iMUser.getSearchType() == 5) {
                if (TextUtils.isEmpty(iMUser.getSignature())) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(iMUser.getSignature());
                    textView.setVisibility(0);
                }
            } else if (iMUser.getSearchType() == 3) {
                if (TextUtils.isEmpty(UserNameUtils.LIZLLL(iMUser))) {
                    if (TextUtils.isEmpty(iMUser.getSignature())) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(iMUser.getSignature());
                        textView.setVisibility(0);
                    }
                } else {
                    String string = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f1131d6, iMUser.getNickName());
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    LIZ(3, textView, string, IMProxy.get().getContactService().convertPinyinToChinese(iMUser.getNickName(), iMUser.getNickNamePinyin(), iMUser.getNickNameInitial(), str));
                    textView.setVisibility(0);
                }
            } else if (iMUser.getSearchType() == 1) {
                String displayId = iMUser.getDisplayId();
                IExternalContactService contactService = IMProxy.get().getContactService();
                String strConvertChineseToPinyin = IMProxy.get().getContactService().convertChineseToPinyin(displayId);
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = strConvertChineseToPinyin.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String strConvertPinyinToChinese = contactService.convertPinyinToChinese(displayId, lowerCase, IMProxy.get().getContactService().convertChineseToPinyinInitial(displayId), str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f113a77));
                sb.append(displayId);
                LIZ(4, textView, StringBuilderCache.release(sb), strConvertPinyinToChinese);
                textView.setVisibility(0);
            } else if (iMUser.getSearchType() == 2) {
                String string2 = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f113d86, iMUser.getContactName());
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                LIZ(6, textView, string2, IMProxy.get().getContactService().convertPinyinToChinese(iMUser.getContactName(), iMUser.getContactNamePinyin(), iMUser.getContactNameInitial(), str));
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            if (!TextUtils.isEmpty(str2)) {
                textView.setText(str2);
                textView.setVisibility(0);
            }
        }
    }
}
