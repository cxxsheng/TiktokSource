package X;

import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E6Z, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E6Z implements InterfaceC363410E6m {
    public final String LIZ;
    public NodeData LIZIZ;
    public C363290E6a LIZJ;
    public List<String> LIZLLL;
    public Map<String, ? extends Object> LJ;

    @Override // X.InterfaceC363410E6m
    public final C363290E6a LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC363410E6m
    public final Map<String, Object> LIZLLL() {
        return this.LJ;
    }

    @Override // X.InterfaceC363410E6m
    public final String getKey() {
        return this.LIZ;
    }

    @Override // X.InterfaceC363410E6m
    public final NodeData getNodeData() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC363410E6m
    public final boolean LIZIZ() {
        return this.LIZLLL.isEmpty();
    }

    @Override // X.InterfaceC363410E6m
    public final C0E6Z LIZJ() {
        return new C0E6Z(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        String str = this.LIZ;
        int iHashCode5 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        NodeData nodeData = this.LIZIZ;
        if (nodeData != null) {
            iHashCode2 = nodeData.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        C363290E6a c363290E6a = this.LIZJ;
        if (c363290E6a != null) {
            iHashCode3 = c363290E6a.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        List<String> list = this.LIZLLL;
        if (list != null) {
            iHashCode4 = list.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        Map<String, ? extends Object> map = this.LJ;
        if (map != null) {
            iHashCode5 = map.hashCode();
        }
        return i4 + iHashCode5;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NodeInfo(key=");
        sb.append(this.LIZ);
        sb.append(", nodeData=");
        sb.append(this.LIZIZ);
        sb.append(", nodeContainer=");
        sb.append(this.LIZJ);
        sb.append(", nodeChildrenKey=");
        sb.append(this.LIZLLL);
        sb.append(", globalFields=");
        sb.append(this.LJ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC363410E6m
    public final void LJ(NodeData nodeData) {
        this.LIZIZ = nodeData;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0E6Z) {
                C0E6Z c0e6z = (C0E6Z) obj;
                if (Intrinsics.areEqual(this.LIZ, c0e6z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0e6z.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0e6z.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0e6z.LIZLLL) && Intrinsics.areEqual(this.LJ, c0e6z.LJ)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public C0E6Z(String str, NodeData nodeData, C363290E6a c363290E6a, List<String> list, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = nodeData;
        this.LIZJ = c363290E6a;
        this.LIZLLL = list;
        this.LJ = map;
    }
}
