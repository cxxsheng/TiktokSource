package X;

import android.content.SharedPreferences;
import com.bytedance.kite_device.constants.WorkerStatusEnum;

/* renamed from: X.0I5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC465070I5m {
    public Long LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public C0HOD LIZLLL;
    public final C0HQW LJ;

    public abstract long LIZ();

    public abstract String LIZIZ();

    public WorkerStatusEnum LIZJ() {
        return null;
    }

    public abstract Integer LIZLLL();

    public abstract void LJ();

    public abstract boolean LJFF();

    public abstract void LJI(C464990I5e c464990I5e);

    public AbstractC465070I5m(C0HQW c0hqw) {
        this.LJ = c0hqw;
        SharedPreferences sharedPreferences = c0hqw.LJI;
        this.LIZ = Long.valueOf(sharedPreferences != null ? sharedPreferences.getLong(LIZIZ(), 0L) : 0L);
    }
}
