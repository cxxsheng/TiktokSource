package X;

import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.storage.db.BasicUserDatabase;
import com.tencent.wcdb.compat.SQLiteCipherSpec;
import com.tencent.wcdb.compat.room.WCDBOpenHelperFactory;
import com.tencent.wcdb.core.Database;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0wW8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787890wW8 {
    public static final C1787890wW8 LIZ = new C1787890wW8();
    public static final ConcurrentHashMap<String, BasicUserDatabase> LIZIZ = new ConcurrentHashMap<>();

    public final synchronized void LIZ() {
        ALog.d("LocalBasicUserDatabaseCreate", "close all db.");
        ConcurrentHashMap<String, BasicUserDatabase> concurrentHashMap = LIZIZ;
        Collection<BasicUserDatabase> collectionValues = concurrentHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List list = CollectionsKt___CollectionsKt.toList(collectionValues);
        concurrentHashMap.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((BasicUserDatabase) it.next()).close();
        }
    }

    public static BasicUserDatabase LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("curUserId: ");
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append(", dbName: ");
        sb.append(str);
        ALog.i("LocalBasicUserDatabaseCreate", StringBuilderCache.release(sb));
        byte[] bytes = "dy_basic_user_search_passphrase".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(AppContextManager.INSTANCE.getApplicationContext(), BasicUserDatabase.class, str);
        builderDatabaseBuilder.allowMainThreadQueries();
        builderDatabaseBuilder.addMigrations(C1787930wWC.LIZ);
        builderDatabaseBuilder.addMigrations(C1787930wWC.LIZIZ);
        WCDBOpenHelperFactory wCDBOpenHelperFactory = new WCDBOpenHelperFactory();
        wCDBOpenHelperFactory.passphrase(bytes);
        SQLiteCipherSpec sQLiteCipherSpec = new SQLiteCipherSpec();
        sQLiteCipherSpec.setSQLCipherVersion(Database.CipherVersion.version3.ordinal());
        sQLiteCipherSpec.setPageSize(4096);
        sQLiteCipherSpec.setKDFIteration(64000);
        wCDBOpenHelperFactory.cipherSpec(sQLiteCipherSpec);
        wCDBOpenHelperFactory.writeAheadLoggingEnabled(true);
        wCDBOpenHelperFactory.asyncCheckpointEnabled(true);
        builderDatabaseBuilder.openHelperFactory(wCDBOpenHelperFactory);
        RoomDatabase roomDatabaseBuild = builderDatabaseBuilder.build();
        Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "build(...)");
        return (BasicUserDatabase) roomDatabaseBuild;
    }
}
