package X;

import android.content.ContentValues;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.entity.BatteryLogEntity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;

/* renamed from: X.0H5O, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H5O extends C0H5N<BatteryLogEntity> {
    public static volatile C0H5O LJ;
    public static final String[] LJFF = {"_id", "front", "type", "timestamp", "accumulation", "version_id", "source", "status", Scene.SCENE_SERVICE, "process", "main_process", "sid"};

    public final synchronized void LJI(long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("delete_flag", (Integer) 1);
        try {
            GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(ApmContext.getContext().getContentResolver(), LIZ(), contentValues, "_id <= ? ", new String[]{String.valueOf(j)});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.bat13.da.BaseDao", "u", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final BatteryLogEntity LJ(C0H4N c0h4n) {
        int i;
        boolean z;
        boolean z2;
        long jLIZJ = c0h4n.LIZJ("_id");
        long jLIZJ2 = c0h4n.LIZJ("front");
        String strLIZLLL = c0h4n.LIZLLL("type");
        long jLIZJ3 = c0h4n.LIZJ("timestamp");
        long jLIZJ4 = c0h4n.LIZJ("accumulation");
        long jLIZJ5 = c0h4n.LIZJ("version_id");
        String strLIZLLL2 = c0h4n.LIZLLL("source");
        long jLIZJ6 = c0h4n.LIZJ("status");
        String strLIZLLL3 = c0h4n.LIZLLL(Scene.SCENE_SERVICE);
        try {
            i = c0h4n.LIZ.getInt(c0h4n.LIZIZ("main_process"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.bat13.da.BaseDao$CursorWrapper", "gint3", "java/lang/Throwable", ProfileManager.VERSION);
            i = -1;
        }
        String strLIZLLL4 = c0h4n.LIZLLL("process");
        boolean z3 = true;
        if (jLIZJ2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (jLIZJ6 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        BatteryLogEntity batteryLogEntity = new BatteryLogEntity(z, jLIZJ3, strLIZLLL, z2, strLIZLLL3, jLIZJ4, strLIZLLL2);
        batteryLogEntity.setProcessName(strLIZLLL4);
        batteryLogEntity.setId(jLIZJ);
        batteryLogEntity.setVersionId(jLIZJ5);
        if (i != 1) {
            z3 = false;
        }
        batteryLogEntity.setMainProcess(z3);
        batteryLogEntity.setStartUuid(c0h4n.LIZLLL("sid"));
        return batteryLogEntity;
    }

    public final synchronized void LJFF(BatteryLogEntity batteryLogEntity) {
        int i;
        int i2;
        try {
            ContentValues contentValues = new ContentValues();
            int i3 = 1;
            if (batteryLogEntity.isFront()) {
                i = 1;
            } else {
                i = 0;
            }
            contentValues.put("front", Integer.valueOf(i));
            contentValues.put("source", batteryLogEntity.getSource());
            contentValues.put("type", batteryLogEntity.getType());
            contentValues.put("timestamp", Long.valueOf(batteryLogEntity.getTime()));
            contentValues.put("accumulation", Long.valueOf(batteryLogEntity.getAccumulation()));
            contentValues.put("version_id", Long.valueOf(batteryLogEntity.getVersionId()));
            if (batteryLogEntity.isStatus()) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            contentValues.put("status", Integer.valueOf(i2));
            contentValues.put(Scene.SCENE_SERVICE, batteryLogEntity.getScene());
            if (!batteryLogEntity.isMainProcess()) {
                i3 = 0;
            }
            contentValues.put("main_process", Integer.valueOf(i3));
            contentValues.put("process", batteryLogEntity.getProcessName());
            contentValues.put("sid", batteryLogEntity.getStartUuid());
            LIZIZ(contentValues);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.bat13.da.tmp.BatteryTmpLogDao", "saveLog", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
