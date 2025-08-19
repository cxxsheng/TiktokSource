package X;

import com.ss.android.ml.process.bl.AfOPModel;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.13Af, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20008213Af {
    public final HashMap<String, Object> LIZ;
    public final float[] LIZIZ;
    public final List<String> LIZJ;
    public final InterfaceC20010213Az LIZLLL;
    public final InterfaceC20008013Ad LJ;
    public final List<String> LJFF;
    public final float[][] LJI;
    public final JSONObject LJII;

    public C20008213Af(float[] fArr, List list, AfOPModel afOPModel) {
        this.LIZIZ = fArr;
        this.LIZJ = list;
        this.LJ = afOPModel;
    }

    public C20008213Af(HashMap<String, Object> map, InterfaceC20010213Az interfaceC20010213Az, List<String> list) {
        this.LIZ = map;
        this.LIZLLL = interfaceC20010213Az;
        this.LJFF = list;
    }

    public C20008213Af(float[][] fArr, JSONObject jSONObject, AfOPModel afOPModel, HashMap map) {
        this.LJI = fArr;
        this.LJII = jSONObject;
        this.LJ = afOPModel;
        this.LIZ = map;
    }
}
