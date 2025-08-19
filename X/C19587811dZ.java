package X;

import O.O;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.draft.monitor.DraftDBLog;
import com.ss.android.ugc.aweme.tools.draft.monitor.DraftDBTrackService;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.11dZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19587811dZ implements DatabaseErrorHandler {
    public static final /* synthetic */ int LIZ = 0;

    @Override // android.database.DatabaseErrorHandler
    public final void onCorruption(SQLiteDatabase dbObj) {
        Intrinsics.checkNotNullParameter(dbObj, "dbObj");
        DraftDBLog.LIZ(O.C("Corruption reported by sqlite on database: ", dbObj.getPath()));
        if (!dbObj.isOpen()) {
            String path = dbObj.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            LIZ(dbObj, path);
            return;
        }
        List<Pair<String, String>> attachedDbs = null;
        try {
            try {
                attachedDbs = dbObj.getAttachedDbs();
            } catch (SQLiteException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra20", "ocor4", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
            }
            try {
                dbObj.close();
            } catch (SQLiteException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.dr.dat1.dra20", "ocor4", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
            }
        } finally {
            if (attachedDbs != null) {
                Iterator<Pair<String, String>> it = attachedDbs.iterator();
                while (it.hasNext()) {
                    Object second = it.next().second;
                    Intrinsics.checkNotNullExpressionValue(second, "second");
                    LIZ(dbObj, (String) second);
                }
            } else {
                String path2 = dbObj.getPath();
                Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                LIZ(dbObj, path2);
            }
        }
    }

    public static void LIZ(SQLiteDatabase sQLiteDatabase, String str) {
        int i;
        boolean z;
        if (!StringsKt__StringsJVMKt.equals(str, ":memory:", true)) {
            int length = str.length() - 1;
            int i2 = 0;
            boolean z2 = false;
            while (i2 <= length) {
                if (!z2) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i2++;
                    }
                } else if (!z) {
                    break;
                } else {
                    length--;
                }
            }
            if (str.subSequence(i2, length + 1).toString().length() != 0) {
                DraftDBTrackService.LIZ(sQLiteDatabase);
                try {
                    SQLiteDatabase.deleteDatabase(new File(str));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.dra20", "deldatfi", "java/lang/Exception", ProfileManager.VERSION);
                    DraftDBLog.LIZ(O.C("delete failed: ", e.getMessage()));
                }
            }
        }
    }
}
