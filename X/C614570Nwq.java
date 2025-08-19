package X;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.window.base.db.WindowDatabase;

/* renamed from: X.0Nwq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614570Nwq {
    public static final C614570Nwq LIZ = new C614570Nwq();
    public static WindowDatabase LIZIZ;

    public final synchronized WindowDatabase LIZ() {
        IECHostAppInfo iECHostAppInfo;
        WindowDatabase windowDatabase = LIZIZ;
        if (windowDatabase != null) {
            return windowDatabase;
        }
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService == null || (iECHostAppInfo = iECHostService.getIECHostAppInfo()) == null) {
            return null;
        }
        Context applicationContext = iECHostAppInfo.getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(applicationContext, WindowDatabase.class, "store_db");
        builderDatabaseBuilder.fallbackToDestructiveMigration();
        WindowDatabase windowDatabase2 = (WindowDatabase) builderDatabaseBuilder.build();
        LIZIZ = windowDatabase2;
        return windowDatabase2;
    }
}
