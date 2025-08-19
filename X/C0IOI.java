package X;

import android.text.TextUtils;
import com.ss.ttvideoengine.model.BareVideoInfo;
import com.ss.ttvideoengine.model.VideoInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0IOI, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0IOI {
    public String LIZ;
    public double LIZIZ;
    public float LIZJ;
    public long LIZLLL;
    public int LJFF;
    public List<VideoInfo> LJI;
    public String LJ = "";
    public final Map<String, Object> LJII = new HashMap();
    public String LJIIIIZZ = "";
    public int LJIIIZ = -1;
    public double LJIIJ = -1.0d;

    public final C0IOH LIZIZ() {
        C0IOH c0ioh = new C0IOH();
        c0ioh.LIZ = this.LIZ;
        c0ioh.LIZIZ = this.LJ;
        c0ioh.LJII = this.LJIIIIZZ;
        c0ioh.LIZJ = this.LIZIZ;
        c0ioh.LIZLLL = this.LIZJ;
        c0ioh.LJ = this.LIZLLL;
        c0ioh.LJI = this.LJFF;
        if (this.LJI == null) {
            this.LJI = new ArrayList();
        }
        c0ioh.LJFF = this.LJI;
        c0ioh.LJIIJJI = this.LJII;
        c0ioh.LJIIIZ = this.LJIIIZ;
        c0ioh.LJIIJ = this.LJIIJ;
        return c0ioh;
    }

    public final void LIZJ(String str) {
        this.LIZ = str;
        if (TextUtils.isEmpty(this.LJIIIIZZ)) {
            this.LJIIIIZZ = str;
        }
    }

    public final void LIZ(BareVideoInfo bareVideoInfo) {
        if (this.LJI == null) {
            this.LJI = new ArrayList();
        }
        ((ArrayList) this.LJI).add(bareVideoInfo);
    }
}
