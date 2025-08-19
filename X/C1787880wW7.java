package X;

import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.moment3.db.AwemeDatabase;
import com.tencent.wcdb.compat.SQLiteCipherSpec;
import com.tencent.wcdb.compat.room.WCDBOpenHelperFactory;
import com.tencent.wcdb.core.Database;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0wW7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787880wW7 {
    public static final ConcurrentHashMap<String, C1788450wX2> LIZ = new ConcurrentHashMap<>();

    public static AwemeDatabase LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to createDb ");
        sb.append(str);
        C813402zp.LIZ(StringBuilderCache.release(sb));
        WCDBOpenHelperFactory wCDBOpenHelperFactory = new WCDBOpenHelperFactory();
        byte[] bytes = "aweme_database_passphrase".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        wCDBOpenHelperFactory.passphrase(bytes);
        SQLiteCipherSpec sQLiteCipherSpec = new SQLiteCipherSpec();
        sQLiteCipherSpec.setSQLCipherVersion(Database.CipherVersion.version3.ordinal());
        sQLiteCipherSpec.setPageSize(4096);
        sQLiteCipherSpec.setKDFIteration(64000);
        wCDBOpenHelperFactory.cipherSpec(sQLiteCipherSpec);
        wCDBOpenHelperFactory.writeAheadLoggingEnabled(true);
        wCDBOpenHelperFactory.asyncCheckpointEnabled(true);
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(AppContextManager.INSTANCE.getApplicationContext(), AwemeDatabase.class, str);
        builderDatabaseBuilder.allowMainThreadQueries();
        builderDatabaseBuilder.openHelperFactory(wCDBOpenHelperFactory);
        RoomDatabase roomDatabaseBuild = builderDatabaseBuilder.build();
        Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "build(...)");
        return (AwemeDatabase) roomDatabaseBuild;
    }
}
