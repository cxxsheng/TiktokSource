package X;

import android.hardware.camera2.TotalCaptureResult;
import java.util.HashMap;

/* renamed from: X.0vtn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1764120vtn {
    public TotalCaptureResult LIZIZ;
    public int LIZLLL;
    public int LJ;
    public int LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LIZ = -1;
    public int LIZJ = -1;
    public int LJFF = -1;
    public int LJI = -1;
    public int LJII = -1;
    public float LJIIIIZZ = 1.0f;
    public float LJIIIZ = -1.0f;
    public float LJIIJ = -1.0f;

    public final HashMap<String, Object> LIZ() {
        int i;
        HashMap<String, Object> map = new HashMap<>();
        int i2 = this.LIZJ;
        if (i2 != -1) {
            map.put("iso", Integer.valueOf(i2));
        }
        int i3 = this.LIZLLL;
        if (i3 != -1) {
            map.put("maxiso", Integer.valueOf(i3));
        }
        int i4 = this.LJ;
        if (i4 != -1) {
            map.put("minIso", Integer.valueOf(i4));
        }
        map.put("aeState", Integer.valueOf(this.LJFF));
        map.put("afState", Integer.valueOf(this.LJI));
        map.put("flashState", Integer.valueOf(this.LJII));
        map.put("currentZoom", Float.valueOf(this.LJIIIIZZ));
        map.put("fovX", Float.valueOf(this.LJIIIZ));
        map.put("fovY", Float.valueOf(this.LJIIJ));
        map.put("exposuretime", Integer.valueOf(this.LJIIJJI));
        map.put("exposuretimeInt64", Long.valueOf(this.LJIIL));
        if (this.LJII == 3) {
            i = 1;
        } else {
            i = 0;
        }
        map.put("Flash", Integer.valueOf(i));
        return map;
    }
}
