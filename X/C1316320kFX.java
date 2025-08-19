package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AddictionUserMaskDefaultTitleOpt;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.FastTimeManagerRemindHelper;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.ab.UserMaskStyleOptExperiment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kFX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316320kFX {
    public static final String LJFF() {
        String str = C1316620kG1.LIZ(false).LIZ;
        Lazy lazy = UserMaskStyleOptExperiment.LIZ;
        if ((((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) || str == null) {
            return LJIIIZ("休息一下吧！");
        }
        return str;
    }

    public static final String LJI() {
        boolean z = false;
        String strLJIIIZ = C1316620kG1.LIZ(false).LIZIZ;
        Lazy lazy = UserMaskStyleOptExperiment.LIZ;
        if (((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 2) {
            z = true;
        }
        if ((!z || strLJIIIZ == null) && (strLJIIIZ = LJIIIZ("你已经使用抖音{}啦")) == null) {
            return null;
        }
        return LJIIJJI(strLJIIIZ);
    }

    public static final String LJIIIIZZ() {
        String str = C1316620kG1.LIZ(true).LIZIZ;
        Lazy lazy = UserMaskStyleOptExperiment.LIZ;
        if ((((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) || str == null) {
            return LJIIIZ("你设置的睡觉时间到");
        }
        return str;
    }

    public static final String LJII() {
        String str = C1316620kG1.LIZ(true).LIZ;
        Lazy lazy = UserMaskStyleOptExperiment.LIZ;
        if ((((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) || str == null) {
            Platform.LIZ.getClass();
            if (FastTimeManagerRemindHelper.LIZIZ(System.currentTimeMillis())) {
                return LJIIIZ("该睡啦，做个好梦");
            }
            return LJIIIZ("到点啦，好好休息");
        }
        return str;
    }

    public static final String LJIIIZ(String str) {
        if (((Boolean) AddictionUserMaskDefaultTitleOpt.LIZ.getValue()).booleanValue()) {
            return str;
        }
        return null;
    }

    public static final String LIZ(Function0<String> function0) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(function0, "default");
        AntiAddictionNoticeComponent.a.getClass();
        C1314450kCW c1314450kCWLIZIZ = AntiAddictionNoticeComponent.i.LIZLLL.LIZIZ();
        if (c1314450kCWLIZIZ != null && (strLIZIZ = c1314450kCWLIZIZ.LIZIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
            return strLIZIZ;
        }
        return function0.invoke();
    }

    public static final String LIZIZ(Function0<String> function0) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(function0, "default");
        AntiAddictionNoticeComponent.a.getClass();
        C1314450kCW c1314450kCWLIZIZ = AntiAddictionNoticeComponent.i.LIZLLL.LIZIZ();
        if (c1314450kCWLIZIZ != null && (strLIZJ = c1314450kCWLIZIZ.LIZJ()) != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
            return strLIZJ;
        }
        return function0.invoke();
    }

    public static final String LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Platform.LIZ.getClass();
        if (FastTimeManagerRemindHelper.LIZIZ(System.currentTimeMillis())) {
            String string = context.getString(R.string.__res_0x7f111dd6);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = context.getString(R.string.__res_0x7f111dd7);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public static final String LIZLLL(Function0<String> function0) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(function0, "default");
        AntiAddictionNoticeComponent.a.getClass();
        C1314450kCW c1314450kCWLIZIZ = AntiAddictionNoticeComponent.i.LIZLLL.LIZIZ();
        if (c1314450kCWLIZIZ == null) {
            return function0.invoke();
        }
        if (!c1314450kCWLIZIZ.LIZLLL() && (strLIZIZ = c1314450kCWLIZIZ.LIZIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
            return c1314450kCWLIZIZ.LIZIZ();
        }
        return function0.invoke();
    }

    public static final String LJ(Function0<String> function0) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(function0, "default");
        AntiAddictionNoticeComponent.a.getClass();
        C1314450kCW c1314450kCWLIZIZ = AntiAddictionNoticeComponent.i.LIZLLL.LIZIZ();
        if (c1314450kCWLIZIZ == null) {
            return function0.invoke();
        }
        if (!c1314450kCWLIZIZ.LIZLLL() && (strLIZJ = c1314450kCWLIZIZ.LIZJ()) != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
            return c1314450kCWLIZIZ.LIZJ();
        }
        return function0.invoke();
    }

    public static final String LJIIJJI(String str) {
        String strRelease;
        if (str == null) {
            return null;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "{}", false, 2, (Object) null)) {
            return str;
        }
        AntiAddictionNoticeComponent.a.getClass();
        int iLIZ = AntiAddictionNoticeComponent.i.LJII.LIZ();
        if (iLIZ <= 0) {
            return null;
        }
        if (iLIZ == 30) {
            strRelease = "30分钟";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iLIZ / 60);
            sb.append("小时");
            strRelease = StringBuilderCache.release(sb);
        }
        return StringsKt__StringsJVMKt.replace$default(str, "{}", strRelease, false, 4, (Object) null);
    }

    public static final boolean LJIIJ(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(str, context.getString(R.string.__res_0x7f111dd6)) && Intrinsics.areEqual(str2, context.getString(R.string.__res_0x7f111e1b))) {
            return true;
        }
        return false;
    }
}
