package X;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.Iterator;

/* renamed from: X.19k8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21666919k8 extends SQLiteOpenHelper {
    public final long a;
    public final /* synthetic */ C21664719jm b;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.beginTransaction();
            Iterator<AbstractC21665319js> it = this.b.LIZJ.values().iterator();
            while (it.hasNext()) {
                String strLIZIZ = it.next().LIZIZ();
                if (strLIZIZ != null) {
                    sQLiteDatabase.execSQL(strLIZIZ);
                }
            }
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        onUpgrade(sQLiteDatabase, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21666919k8(C21664719jm c21664719jm, Context context, String str) {
        long length;
        super(context, str, (SQLiteDatabase.CursorFactory) null, 57);
        this.b = c21664719jm;
        File databasePath = context.getDatabasePath(str);
        if (databasePath != null) {
            length = databasePath.length();
        } else {
            length = 0;
        }
        this.a = length;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.b.LJII().LIZIZ(5, "onUpgrade: v{} -> v{}", Integer.valueOf(i), Integer.valueOf(i2));
        try {
            sQLiteDatabase.beginTransaction();
            for (AbstractC21665319js abstractC21665319js : this.b.LIZJ.values()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DROP TABLE IF EXISTS ");
                sb.append(abstractC21665319js.LJIILL());
                sQLiteDatabase.execSQL(StringBuilderCache.release(sb));
            }
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            try {
                C12ZC.LJI(sQLiteDatabase);
                onCreate(sQLiteDatabase);
            } catch (Throwable th) {
            }
        }
        C12ZC.LJI(sQLiteDatabase);
        onCreate(sQLiteDatabase);
    }
}
