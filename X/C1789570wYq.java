package X;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.hotcache.AutoEmojiDatabase;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wYq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1789570wYq {
    public static AutoEmojiDatabase LIZIZ;
    public static String LIZJ;
    public static final C1789570wYq LIZ = new C1789570wYq();
    public static final C1789560wYp LIZLLL = new Migration() { // from class: X.0wYp
        @Override // androidx.room.migration.Migration
        public final void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("CREATE TABLE IF NOT EXISTS useless_keyword_cache (keyword TEXT NOT NULL,update_time INTEGER NOT NULL,PRIMARY KEY (keyword))");
        }
    };

    public static String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auto_emoji__");
        sb.append(C0FQE.LIZ());
        sb.append(".db");
        return StringBuilderCache.release(sb);
    }

    public final synchronized AutoEmojiDatabase LIZIZ() {
        try {
            String strLIZJ = LIZJ();
            if (LIZIZ == null) {
                LIZIZ = LIZ(C1740710vI2.LIZJ(), strLIZJ);
            } else if (!Intrinsics.areEqual(LIZJ, strLIZJ)) {
                AutoEmojiDatabase autoEmojiDatabase = LIZIZ;
                if (autoEmojiDatabase != null) {
                    autoEmojiDatabase.close();
                }
                LIZIZ = LIZ(C1740710vI2.LIZJ(), strLIZJ);
            }
            LIZJ = strLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.aut20.hot5.aut41", "gcuusdb", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZLLL("AutoEmojiCacheDBHelper", "getCurrentUserDb error", e);
        }
        return LIZIZ;
    }

    public static AutoEmojiDatabase LIZ(Context context, String str) {
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(context, AutoEmojiDatabase.class, str);
        builderDatabaseBuilder.addMigrations(LIZLLL);
        RoomDatabase roomDatabaseBuild = builderDatabaseBuilder.build();
        Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "build(...)");
        return (AutoEmojiDatabase) roomDatabaseBuild;
    }
}
