package X;

import O.O;
import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.DefaultDatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.DBHelper;

/* renamed from: X.19iY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21657119iY {
    public final C21656619iT LIZ;

    public void LIZ(InterfaceC21657719ie interfaceC21657719ie) {
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.19iT] */
    public C21657119iY(final int i, final Context context, final String str) {
        this.LIZ = new SQLiteOpenHelper(context, str, this, i) { // from class: X.19iT
            public final C21657119iY a;

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onCreate(SQLiteDatabase sQLiteDatabase) {
                this.a.LIZ(new C21656819iV(sQLiteDatabase));
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
                if (DBHelper.walCleanTime >= 0) {
                    sQLiteDatabase.enableWriteAheadLogging();
                }
                if (DBHelper.mmapSize > 0 && Build.VERSION.SDK_INT >= 33) {
                    try {
                        sQLiteDatabase.execPerConnectionSQL("PRAGMA mmap_size = " + DBHelper.mmapSize + ";", null);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.com.app1.db.SQLiteOpenHelper$OrgSQLiteOpenHelper", "onConfigure", "java/lang/Throwable", ProfileManager.VERSION);
                        C21657319ia.LIZ.LJIIJJI("set_mmap_error", th, true);
                    }
                }
                if (DBHelper.closeSynchronous && Build.VERSION.SDK_INT >= 33) {
                    try {
                        sQLiteDatabase.execPerConnectionSQL("PRAGMA synchronous = OFF", null);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.com.app1.db.SQLiteOpenHelper$OrgSQLiteOpenHelper", "onConfigure", "java/lang/Throwable", ProfileManager.VERSION);
                        C21657319ia.LIZ.LJIIJJI("close_synchronous_error", th2, true);
                    }
                }
            }

            @Override // android.database.sqlite.SQLiteOpenHelper
            public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
                C21657119iY c21657119iY = this.a;
                C21656819iV c21656819iV = new C21656819iV(sQLiteDatabase);
                for (String str2 : DBHelper.ALL_TABLE) {
                    try {
                        new StringBuilder();
                        c21656819iV.LIZLLL(O.C("DROP TABLE IF EXISTS ", str2));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.com.app1.DBHelper$OpenHelper", "odow2", "java/lang/Throwable", ProfileManager.VERSION);
                        C21655719iK.LIZIZ(O.C("drop table failed, ", str2), th);
                    }
                }
                c21657119iY.LIZ(c21656819iV);
            }

            /* JADX WARN: Can't wrap try/catch for region: R(30:0|2|(4:(1:4)(30:16|(29:18|(28:20|(27:22|(26:24|(25:26|(24:28|(23:30|(0)|13|(2:90|33)(19:36|(15:38|(13:40|(0)|55|(4:88|57|102|60)(5:63|(2:65|(1:104))|94|77|78)|92|68|86|71|98|74|94|77|78)|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|11|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|10|11|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|9|10|11|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|8|9|10|11|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|7|8|9|10|11|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|6|7|8|9|10|11|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|94|77|78)|5|6|7|8|9|10|11|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|(1:(0))) */
            /* JADX WARN: Can't wrap try/catch for region: R(33:0|2|(1:4)(30:16|(29:18|(28:20|(27:22|(26:24|(25:26|(24:28|(23:30|(0)|13|(2:90|33)(19:36|(15:38|(13:40|(0)|55|(4:88|57|102|60)(5:63|(2:65|(1:104))|94|77|78)|92|68|86|71|98|74|94|77|78)|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|11|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|10|11|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|9|10|11|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|8|9|10|11|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|7|8|9|10|11|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|6|7|8|9|10|11|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78)|5|6|7|8|9|10|11|12|13|(0)(0)|82|43|96|46|100|49|84|52|55|(0)(0)|92|68|86|71|98|74|94|77|78|(1:(0))) */
            /* JADX WARN: Code restructure failed: missing block: B:44:0x0090, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:45:0x0091, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.com.app1.DBHelper$OpenHelper", "oupg", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                X.C21655719iK.LIZIZ("alter table add column failed", r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:47:0x009d, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:48:0x009e, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.com.app1.DBHelper$OpenHelper", "oupg", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                X.C21655719iK.LIZIZ("alter table add column failed", r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:50:0x00af, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:51:0x00b0, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.com.app1.DBHelper$OpenHelper", "oupg", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                X.C21655719iK.LIZIZ("alter table add column failed", r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:53:0x00c1, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:54:0x00c2, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.com.app1.DBHelper$OpenHelper", "oupg", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                X.C21655719iK.LIZIZ("alter table add column failed", r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:69:0x00f6, code lost:
            
                r1 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:70:0x00f7, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.s.a.com.app1.DBHelper$OpenHelper", "oupg", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                X.C21655719iK.LIZIZ("create table forward failed on upgrade", r1);
             */
            /* JADX WARN: Code restructure failed: missing block: B:72:0x0103, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:73:0x0104, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.com.app1.DBHelper$OpenHelper", "oupg", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                X.C21655719iK.LIZIZ("alter table add column failed", r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:75:0x010e, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:76:0x010f, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.com.app1.DBHelper$OpenHelper", "oupg", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                X.C21655719iK.LIZIZ("alter table add column failed", r0);
             */
            /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x00e7  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:90:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // android.database.sqlite.SQLiteOpenHelper
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onUpgrade(android.database.sqlite.SQLiteDatabase r11, int r12, int r13) throws android.database.SQLException {
                /*
                    Method dump skipped, instructions count: 291
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21656619iT.onUpgrade(android.database.sqlite.SQLiteDatabase, int, int):void");
            }

            {
                DatabaseErrorHandler databaseErrorHandler = new DatabaseErrorHandler(i) { // from class: X.19iW
                    public final DatabaseErrorHandler LIZ;

                    {
                        if (i != 1) {
                            this.LIZ = null;
                        } else {
                            this.LIZ = new DefaultDatabaseErrorHandler();
                        }
                    }

                    @Override // android.database.DatabaseErrorHandler
                    public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                        C21657319ia.LIZ.LJIIJJI("org database corruption", null, true);
                        DatabaseErrorHandler databaseErrorHandler2 = this.LIZ;
                        if (databaseErrorHandler2 != null) {
                            ((DefaultDatabaseErrorHandler) databaseErrorHandler2).onCorruption(sQLiteDatabase);
                        }
                    }
                };
                this.a = this;
            }
        };
    }
}
