package X;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.store.db.StoreDatabase;

/* renamed from: X.0Nwp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614560Nwp {
    public static final C614560Nwp LIZ = new C614560Nwp();
    public static StoreDatabase LIZIZ;

    public final synchronized StoreDatabase LIZ() {
        IECHostAppInfo iECHostAppInfo;
        StoreDatabase storeDatabase = LIZIZ;
        if (storeDatabase != null) {
            return storeDatabase;
        }
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService == null || (iECHostAppInfo = iECHostService.getIECHostAppInfo()) == null) {
            return null;
        }
        Context applicationContext = iECHostAppInfo.getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(applicationContext, StoreDatabase.class, "store_db");
        builderDatabaseBuilder.fallbackToDestructiveMigration();
        StoreDatabase storeDatabase2 = (StoreDatabase) builderDatabaseBuilder.build();
        LIZIZ = storeDatabase2;
        return storeDatabase2;
    }
}
