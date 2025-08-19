package X;

import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.AlbumData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1879630yu6 {
    public final C1880570yvc LIZ;
    public C756160Ted LIZIZ;
    public volatile C760930TmK LIZJ;
    public volatile C1879620yu5 LIZLLL;
    public Pair<Integer, Integer> LJ;
    public volatile List<C1880060yun> LJFF;
    public volatile String LJI;
    public volatile MaterialFeatureBean LJII;
    public LinkedBlockingQueue<C1879820yuP> LJIIIIZZ;
    public AlbumData LJIIIZ;
    public final Map<String, Object> LJIIJ;

    public C1879630yu6() {
        throw null;
    }

    public String LIZ() {
        return this.LJI;
    }

    public MaterialFeatureBean LIZIZ() {
        return this.LJII;
    }

    public Pair<Integer, Integer> LJFF() {
        return this.LJ;
    }

    public List<C1880060yun> LIZJ() {
        if (this.LJFF == null) {
            this.LJFF = new ArrayList();
        }
        List<C1880060yun> list = this.LJFF;
        Intrinsics.checkNotNull(list);
        return list;
    }

    public C760930TmK LIZLLL() {
        if (this.LIZJ == null) {
            this.LIZJ = new C760930TmK(this.LIZ.LIZ);
        }
        C760930TmK c760930TmK = this.LIZJ;
        Intrinsics.checkNotNull(c760930TmK);
        return c760930TmK;
    }

    public LinkedBlockingQueue<C1879820yuP> LJ() {
        if (this.LJIIIIZZ == null) {
            this.LJIIIIZZ = new LinkedBlockingQueue<>();
        }
        LinkedBlockingQueue<C1879820yuP> linkedBlockingQueue = this.LJIIIIZZ;
        Intrinsics.checkNotNull(linkedBlockingQueue);
        return linkedBlockingQueue;
    }

    public C1879620yu5 LJI() {
        if (this.LIZLLL == null) {
            this.LIZLLL = new C1879620yu5(this.LIZ.toString(), this.LIZIZ);
        }
        C1879620yu5 c1879620yu5 = this.LIZLLL;
        Intrinsics.checkNotNull(c1879620yu5);
        return c1879620yu5;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TarotModel(rawResource=");
        sb.append(this.LIZ);
        sb.append(", metaInfo=");
        sb.append(this.LIZIZ);
        sb.append(", fileResultInfo=");
        sb.append(this.LIZJ);
        sb.append(", videoSegment=");
        sb.append(this.LIZLLL);
        sb.append(", pickColor=");
        sb.append(LJFF());
        sb.append(", editInfo=");
        sb.append(LIZ());
        sb.append(", extractFeatureResult=");
        sb.append(LIZIZ());
        sb.append("frameBufferQueue=");
        sb.append(this.LJIIIIZZ);
        sb.append(", albumData=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public void LJII(String str) {
        this.LJI = str;
    }

    public void LJIIIIZZ(MaterialFeatureBean materialFeatureBean) {
        this.LJII = materialFeatureBean;
    }

    public void LJIIIZ(Pair<Integer, Integer> pair) {
        this.LJ = pair;
    }

    public C1879630yu6(C1880570yvc rawResource, C756160Ted metaInfo, int i) {
        LinkedHashMap bundle;
        if ((i & 1024) != 0) {
            bundle = new LinkedHashMap();
        } else {
            bundle = null;
        }
        Intrinsics.checkNotNullParameter(rawResource, "rawResource");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ = rawResource;
        this.LIZIZ = metaInfo;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = bundle;
    }
}
