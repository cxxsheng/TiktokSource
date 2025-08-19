package cn.ever.cloud.android.persistence;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import cn.ever.cloud.android.persistence.dao.AlbumDao;
import cn.ever.cloud.android.persistence.dao.AssetDao;
import cn.ever.cloud.android.persistence.dao.KeyValueDao;
import cn.ever.cloud.android.persistence.dao.TodoAssetDao;
import cn.ever.cloud.android.persistence.dao.UploadTaskDao;
import cn.ever.cloud.android.persistence.dao.UserDao;
import cn.ever.cloud.network.auth.UserId;
import cn.ever.cloud.utils.CtxUtil;
import cn.ever.cloud.utils.LogHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class SdkDatabase extends RoomDatabase {
    public static final Companion Companion = new Companion();

    public abstract AlbumDao albumDao();

    public abstract AssetDao assetDao();

    public abstract KeyValueDao keyValueDao();

    public abstract TodoAssetDao todoAssetDao();

    public abstract UploadTaskDao uploadTaskDao();

    public abstract UserDao userDao();

    /* loaded from: classes30.dex */
    public static final class Companion {
        public final void clear(SdkDatabase db) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(db, "db");
            db.close();
            SupportSQLiteOpenHelper openHelper = db.getOpenHelper();
            Intrinsics.checkNotNullExpressionValue(openHelper, "db.openHelper");
            String databaseName = openHelper.getDatabaseName();
            Context contextAppContext = CtxUtil.INSTANCE.appContext();
            if (contextAppContext != null) {
                boolValueOf = Boolean.valueOf(contextAppContext.deleteDatabase(databaseName));
            } else {
                boolValueOf = null;
            }
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleted database: ");
            sb.append(databaseName);
            sb.append(' ');
            sb.append(boolValueOf);
            logHelper.i("SdkDatabase", StringBuilderCache.release(sb));
        }

        public final SdkDatabase newInstance(UserId userId) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            Context contextAppContext = CtxUtil.INSTANCE.appContext();
            Intrinsics.checkNotNull(contextAppContext);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ever_cloud_sdk-");
            sb.append(userId.getEpUid());
            sb.append(".db");
            RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(contextAppContext, SdkDatabase.class, StringBuilderCache.release(sb));
            builderDatabaseBuilder.addCallback(new RoomDatabase.Callback() { // from class: cn.ever.cloud.android.persistence.SdkDatabase$Companion$newInstance$1
                @Override // androidx.room.RoomDatabase.Callback
                public void onCreate(SupportSQLiteDatabase db) {
                    Intrinsics.checkNotNullParameter(db, "db");
                    super.onCreate(db);
                    LogHelper logHelper = LogHelper.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onCreate, db:");
                    sb2.append(db.getPath());
                    logHelper.i("SdkDatabase", StringBuilderCache.release(sb2));
                }

                @Override // androidx.room.RoomDatabase.Callback
                public void onOpen(SupportSQLiteDatabase db) {
                    Intrinsics.checkNotNullParameter(db, "db");
                    super.onOpen(db);
                    LogHelper logHelper = LogHelper.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onOpen, db:");
                    sb2.append(db.getPath());
                    logHelper.i("SdkDatabase", StringBuilderCache.release(sb2));
                }
            });
            builderDatabaseBuilder.fallbackToDestructiveMigration();
            RoomDatabase roomDatabaseBuild = builderDatabaseBuilder.build();
            Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "Room.databaseBuilder(\n  …\n                .build()");
            return (SdkDatabase) roomDatabaseBuild;
        }
    }
}
