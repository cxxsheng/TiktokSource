package X;

import android.graphics.PointF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1BnU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219731BnU {
    public final List<C2366761He3> LIZ;
    public PointF LIZIZ;
    public boolean LIZJ;

    public C2219731BnU() {
        this.LIZ = new ArrayList();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShapeData{numCurves=");
        sb.append(((ArrayList) this.LIZ).size());
        sb.append("closed=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2219731BnU(PointF pointF, boolean z, List<C2366761He3> list) {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        this.LIZIZ = pointF;
        this.LIZJ = z;
        arrayList.addAll(list);
    }
}
