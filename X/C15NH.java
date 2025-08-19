package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakShowReportSettings;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.RandomKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.15NH, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15NH {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(boolean z) {
        double dLJFF;
        String channel = PlatformAbility.LIZIZ.getApplication().getChannel();
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        Intrinsics.checkNotNullParameter(channel, "<this>");
        String lowerCase = channel.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        boolean zContains$default = StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "gray", false, 2, (Object) null);
        if (z) {
            if (zContains$default) {
                dLJFF = ((C15NG) IMStreakShowReportSettings.LIZIZ.getValue()).LIZ();
            } else {
                dLJFF = ((C15NG) IMStreakShowReportSettings.LIZIZ.getValue()).LIZIZ();
            }
        } else if (zContains$default) {
            dLJFF = ((C15NG) IMStreakShowReportSettings.LIZIZ.getValue()).LJ();
        } else {
            dLJFF = ((C15NG) IMStreakShowReportSettings.LIZIZ.getValue()).LJFF();
        }
        if (RandomKt.Random(System.currentTimeMillis()).nextDouble() >= dLJFF) {
            return false;
        }
        return true;
    }
}
