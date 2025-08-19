package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.176C, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C176C {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ() {
        int iLJII = AnonymousClass1768.LJII();
        Preference preference = AnonymousClass1768.LJJZ;
        KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
        preference.setValue(null, kPropertyArr[71], Integer.valueOf(iLJII));
        AnonymousClass1768.LJJZZI.setValue(null, kPropertyArr[72], Integer.valueOf(AnonymousClass1768.LJIIIIZZ()));
    }

    @JvmStatic
    public static final boolean LIZ(long j) {
        AnonymousClass1704 anonymousClass1704 = AnonymousClass1704.LIZ;
        anonymousClass1704.getClass();
        ReadOnlyProperty readOnlyProperty = AnonymousClass1704.LIZJ;
        KProperty<?>[] kPropertyArr = AnonymousClass1704.LIZIZ;
        String str = (String) readOnlyProperty.getValue(anonymousClass1704, kPropertyArr[0]);
        anonymousClass1704.getClass();
        String str2 = (String) AnonymousClass1704.LIZLLL.getValue(anonymousClass1704, kPropertyArr[1]);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
        try {
            Date date = simpleDateFormat.parse(str);
            Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
            Date date2 = simpleDateFormat.parse(str2);
            Intrinsics.checkNotNullExpressionValue(date2, "parse(...)");
            Date date3 = simpleDateFormat.parse(simpleDateFormat.format(new Date(j)));
            Intrinsics.checkNotNullExpressionValue(date3, "parse(...)");
            Calendar calendar = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
            calendar.setTime(date);
            Calendar calendar2 = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)");
            calendar2.setTime(date2);
            Calendar calendar3 = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar3, "getInstance(...)");
            calendar3.setTime(date3);
            if (!calendar3.after(calendar)) {
                return false;
            }
            if (!calendar3.before(calendar2)) {
                return false;
            }
            return true;
        } catch (ParseException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ut.pkp2", "inpeaper7", "java/text/ParseException", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LIZJ(int i, int i2, boolean z) {
        String strValueOf = String.valueOf(Calendar.getInstance().get(6));
        if (z) {
            if (TextUtils.equals((String) AnonymousClass1768.LJJZZIII.getValue(null, AnonymousClass1768.LIZ[73]), strValueOf)) {
                return;
            }
            if (AnonymousClass1768.LJIIIIZZ() <= 1) {
                LIZIZ();
            }
            Preference preference = AnonymousClass1768.LJL;
            KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
            preference.setValue(null, kPropertyArr[74], Boolean.TRUE);
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            AnonymousClass1768.LJJZZIII.setValue(null, kPropertyArr[73], strValueOf);
        }
        AnonymousClass1768.LJJIIZI(i);
        AnonymousClass1768.LJJIJ(i2);
        if (!z) {
            LIZIZ();
        }
    }
}
