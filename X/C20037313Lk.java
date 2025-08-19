package X;

import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* renamed from: X.13Lk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20037313Lk {
    public static C20037313Lk LJI;
    public int LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public C0X67 LJ;
    public final Context LJFF;

    public static C20037313Lk LIZ() {
        if (LJI == null) {
            synchronized (C20037313Lk.class) {
                if (LJI == null) {
                    LJI = new C20037313Lk(AppContextManager.INSTANCE.getApplicationContext());
                }
            }
        }
        return LJI;
    }

    public C20037313Lk(Context context) {
        this.LJFF = context;
    }

    public final void LIZIZ(Intent intent) {
        boolean z;
        HandlerC1282360jMl handlerC1282360jMl;
        intent.getIntExtra("level", -1);
        intent.getIntExtra("scale", -1);
        int intExtra = intent.getIntExtra("status", -1);
        if (intExtra != 2 && intExtra != 5) {
            z = false;
        } else {
            z = true;
        }
        C1282370jMm c1282370jMmLIZ = C1282370jMm.LIZ();
        boolean z2 = this.LIZJ;
        if (c1282370jMmLIZ.LIZ > 0 && (handlerC1282360jMl = c1282370jMmLIZ.LIZJ) != null && (!c1282370jMmLIZ.LJ || z != z2)) {
            c1282370jMmLIZ.LJFF = z;
            c1282370jMmLIZ.LJ = true;
            handlerC1282360jMl.sendEmptyMessage(2);
        }
        if (this.LIZJ != z) {
            this.LIZJ = z;
            C1757560vjD.LIZ().LIZLLL(4);
        }
        int batteryLevel = C1281950jM6.LJIIZILJ(this.LJFF).getBatteryLevel();
        if (batteryLevel != this.LIZ) {
            this.LIZ = batteryLevel;
            C1757560vjD.LIZ().LIZLLL(1);
        }
        int intExtra2 = intent.getIntExtra("temperature", 0) / 10;
        if (intExtra2 != this.LIZIZ) {
            this.LIZIZ = intExtra2;
            C1757560vjD.LIZ().LIZLLL(2);
        }
    }
}
