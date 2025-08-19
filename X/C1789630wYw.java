package X;

import androidx.sqlite.db.SupportSQLiteDatabase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pizza_impl.db.PzDatabase;
import com.ss.android.ugc.aweme.pizza_impl.mob.BasePzSLO;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0wYw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1789630wYw extends BasePzSLO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (C1789690wZ2.LIZIZ()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msg", error.getMessage());
            BasePzSLO.LIZIZ(2, "db_error", jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.db.pzd", "reportDbError$pizza_impl_release", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJFF(int i) {
        if (C1789690wZ2.LIZIZ()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("row_count", i);
            BasePzSLO.LIZ("db_purge", 1, null, jSONObject, null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.db.pzd", "reportPurgeEvent$pizza_impl_release", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJ(PzDatabase instance) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (C1789690wZ2.LIZIZ()) {
            return;
        }
        try {
            SupportSQLiteDatabase writableDatabase = instance.getOpenHelper().getWritableDatabase();
            int version = writableDatabase.getVersion();
            File file = new File(writableDatabase.getPath());
            long length = 0;
            if (file.exists()) {
                length = 0 + file.length();
            }
            File parentFile = file.getParentFile();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(file.getName());
            sb.append("-shm");
            File file2 = new File(parentFile, StringBuilderCache.release(sb));
            if (file2.exists()) {
                length += file2.length();
            }
            File parentFile2 = file.getParentFile();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(file.getName());
            sb2.append("-wal");
            File file3 = new File(parentFile2, StringBuilderCache.release(sb2));
            if (file3.exists()) {
                length += file3.length();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("version(");
            sb3.append(version);
            sb3.append(") db file (");
            sb3.append(file.getAbsolutePath());
            sb3.append(' ');
            sb3.append(file.length());
            sb3.append(")  shmDbFile file (");
            sb3.append(file2.getAbsolutePath());
            sb3.append(' ');
            sb3.append(file2.length());
            sb3.append(") walDbFile file (");
            sb3.append(file3.getAbsolutePath());
            sb3.append(' ');
            sb3.append(file3.length());
            sb3.append(") totalSize(");
            sb3.append(length);
            sb3.append(')');
            C1789690wZ2.LIZJ(StringBuilderCache.release(sb3));
            LIZJ(length, null, true);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.db.pzd", "reportDbInit$pizza_impl_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LIZJ(-1L, thM1869exceptionOrNullimpl.getMessage(), false);
        }
    }

    public static void LIZJ(long j, String str, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("canOpen", z);
            if (!z) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("msg", str);
                BasePzSLO.LIZ("db_init", 2, jSONObject, null, jSONObject2);
            } else {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("filesize", j);
                BasePzSLO.LIZ("db_init", 1, jSONObject, jSONObject3, null);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.db.pzd", "dordbin", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJI(int i, long j, int i2, String method, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(method, "method");
        if (C1789690wZ2.LIZIZ()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", method);
            jSONObject.put("fail", i);
            if (z) {
                str = "query";
            } else {
                str = "log";
            }
            jSONObject.put("type", str);
            jSONObject.put("cache", i2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cost", j);
            int i3 = 1;
            if (i == 1) {
                i3 = 2;
            }
            BasePzSLO.LIZ("db_trace", i3, jSONObject, jSONObject2, null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.db.pzd", "reportTrace$pizza_impl_release", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
