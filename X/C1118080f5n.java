package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.FakeIconType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0f5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118080f5n {
    public static final Keva LIZ;

    public static String LIZ() {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    static {
        boolean z;
        Keva repo = Keva.getRepo("fake_icon_widget_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
        String string = repo.getString("key_version_code", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, currentVersionCode: ");
        sb.append(string);
        sb.append(", versionCode: 1.0");
        CrashlyticsWrapper.log(4, "FakeIconWidgetKeva", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(string);
        if (string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || !Intrinsics.areEqual(string, "1.0")) {
            repo.clear();
            repo.storeString("key_version_code", "1.0");
        }
    }

    public static int LIZIZ(FakeIconType fakeIconType) {
        Intrinsics.checkNotNullParameter(fakeIconType, "fakeIconType");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fakeIconType.getType());
        sb.append("key_show_count");
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public static int LIZJ(FakeIconType fakeIconType) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(fakeIconType, "fakeIconType");
        int i = 0;
        try {
            Keva keva = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fakeIconType.getType());
            sb.append("key_everyday_enter_count");
            String string = keva.getString(StringBuilderCache.release(sb), "");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getSceneEnterCount todayCount: ");
            sb2.append(string);
            sb2.append(", currentDate: ");
            sb2.append(LIZ());
            CrashlyticsWrapper.log(4, "FakeIconWidgetKeva", StringBuilderCache.release(sb2));
            Intrinsics.checkNotNull(string);
            if (!StringsKt__StringsJVMKt.startsWith$default(string, LIZ(), false, 2, null)) {
                return 0;
            }
            String strSubstring = string.substring(10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            i = Integer.parseInt(strSubstring);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.fak4", "gsceencou", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getSceneEnterCount error, exception: ");
            sb3.append(e);
            CrashlyticsWrapper.log(6, "FakeIconWidgetKeva", StringBuilderCache.release(sb3));
            return i;
        }
    }

    public static void LIZLLL(FakeIconType fakeIconType, long j) {
        Intrinsics.checkNotNullParameter(fakeIconType, "fakeIconType");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fakeIconType.getType());
        sb.append("key_last_dialog_show_time");
        keva.storeLong(StringBuilderCache.release(sb), j);
    }
}
