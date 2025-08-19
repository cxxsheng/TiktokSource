package X;

import O.O;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.115o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC194865115o extends SQLiteOpenHelper {
    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            super.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.contactsKit.in.db.bas10", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            C194855115e.LIZIZ(O.C("BaseDaoHelper.close: ", th.getMessage()));
        }
    }

    public final synchronized boolean LIZIZ(Function1<? super SQLiteDatabase, Unit> function1) {
        SQLiteDatabase writableDatabase;
        boolean z;
        synchronized (this) {
            try {
                writableDatabase = getWritableDatabase();
                try {
                    writableDatabase.beginTransaction();
                    function1.invoke(writableDatabase);
                    writableDatabase.setTransactionSuccessful();
                    try {
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.contactsKit.in.db.bas10", "tra4", "java/lang/Throwable", ProfileManager.VERSION);
                        C194855115e.LIZIZ(O.C("BaseDaoHelper.transaction: ", th.getMessage()));
                    }
                    z = true;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.contactsKit.in.db.bas10", "tra4", "java/lang/Throwable", ProfileManager.VERSION);
                        C194855115e.LIZIZ(O.C("BaseDaoHelper.transaction: ", th.getMessage()));
                        if (writableDatabase != null) {
                            try {
                                writableDatabase.endTransaction();
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.contactsKit.in.db.bas10", "tra4", "java/lang/Throwable", ProfileManager.VERSION);
                                C194855115e.LIZIZ(O.C("BaseDaoHelper.transaction: ", th3.getMessage()));
                            }
                        }
                        z = false;
                        return z;
                    } finally {
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                writableDatabase = null;
            }
        }
        return z;
    }

    public AbstractC194865115o(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 2);
    }
}
