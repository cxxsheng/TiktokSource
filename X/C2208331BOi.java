package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208331BOi {
    public static final Keva LIZ = Keva.getRepo("home_data");
    public static Long LIZIZ;
    public static Long LIZJ;

    public static int LIZJ() {
        if (LIZIZ == null) {
            LIZIZ = Long.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
        }
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("home_tab_process_status_");
        sb.append(LIZIZ);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public static boolean LJ() {
        if (LIZIZ == null) {
            LIZIZ = Long.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
        }
        if (LIZJ == null) {
            Keva keva = LIZ;
            long jLongValue = 0;
            LIZJ = Long.valueOf(keva.getLong("app_update_version_code", 0L));
            Long l = LIZIZ;
            if (l != null) {
                jLongValue = l.longValue();
            }
            keva.storeLong("app_update_version_code", jLongValue);
        }
        return !Intrinsics.areEqual(LIZJ, LIZIZ);
    }

    public static C1BOO LIZIZ(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        GsonUtil.LIZ.getClass();
        return (C1BOO) GsonUtil.LIZ(data, C1BOO.class);
    }

    public static boolean LJFF(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_first_sync");
        sb.append(uid);
        return keva.getBoolean(StringBuilderCache.release(sb), true);
    }

    public static String LIZLLL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("home_data_");
        sb.append(uid);
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static void LJII(int i) {
        if (LIZIZ == null) {
            LIZIZ = Long.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
        }
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("home_tab_process_status_");
        sb.append(LIZIZ);
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    public static C2208301BOf LIZ(String uid) {
        boolean z;
        Object objCreateFailure;
        List<C1BOY> listLIZIZ;
        Intrinsics.checkNotNullParameter(uid, "uid");
        String string = LIZ.getString(O.C("home_edited_tab_", uid), "");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            GsonUtil gsonUtil = GsonUtil.LIZ;
            objCreateFailure = (C2208301BOf) GsonUtil.LIZ(string, new TypeToken<C2208301BOf>() { // from class: X.1BOj
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.dat.hom15", "gedi1tab", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C806920VeJ.LIZIZ.LIZ("HomeTabDataStore", O.C("getEditedTab, ", thM1869exceptionOrNullimpl.getMessage()));
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C2208301BOf c2208301BOf = (C2208301BOf) objCreateFailure;
        if (c2208301BOf != null && (listLIZIZ = c2208301BOf.LIZIZ()) != null && !listLIZIZ.isEmpty() && c2208301BOf != null && Intrinsics.areEqual(c2208301BOf.LJI(), Boolean.FALSE) && c2208301BOf != null && Intrinsics.areEqual(c2208301BOf.LJFF(), Boolean.FALSE)) {
            c2208301BOf.LJII(Boolean.TRUE);
        }
        return c2208301BOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00b1 A[Catch: all -> 0x00fc, TryCatch #0 {all -> 0x00fc, blocks: (B:4:0x000c, B:8:0x0017, B:58:0x00f6, B:9:0x002e, B:11:0x0034, B:13:0x003a, B:22:0x0051, B:24:0x0057, B:33:0x006d, B:35:0x0073, B:37:0x0079, B:41:0x0086, B:43:0x008c, B:47:0x0099, B:49:0x009f, B:51:0x00a9, B:52:0x00ad, B:54:0x00b5, B:56:0x00c3, B:57:0x00cb, B:53:0x00b1, B:45:0x0093, B:39:0x0080, B:26:0x005d, B:28:0x0063, B:15:0x0040, B:17:0x0046), top: B:70:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c3 A[Catch: all -> 0x00fc, TryCatch #0 {all -> 0x00fc, blocks: (B:4:0x000c, B:8:0x0017, B:58:0x00f6, B:9:0x002e, B:11:0x0034, B:13:0x003a, B:22:0x0051, B:24:0x0057, B:33:0x006d, B:35:0x0073, B:37:0x0079, B:41:0x0086, B:43:0x008c, B:47:0x0099, B:49:0x009f, B:51:0x00a9, B:52:0x00ad, B:54:0x00b5, B:56:0x00c3, B:57:0x00cb, B:53:0x00b1, B:45:0x0093, B:39:0x0080, B:26:0x005d, B:28:0x0063, B:15:0x0040, B:17:0x0046), top: B:70:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(java.lang.String r21, X.C2208301BOf r22) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2208331BOi.LJI(java.lang.String, X.1BOf):void");
    }
}
