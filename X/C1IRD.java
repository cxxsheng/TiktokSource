package X;

import com.bytedance.map.api.model.BDLatLng;
import com.bytedance.map.api.model.IMarker;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1IRD, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IRD {
    public final IMarker LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public BDLatLng LJ;
    public int LJFF;
    public int LJI;
    public String LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollisionTextModel{marker=");
        sb.append(this.LIZ);
        sb.append(", mWidth=");
        sb.append(this.LIZIZ);
        sb.append(", mHeight=");
        sb.append(this.LIZJ);
        sb.append(", mContentPadding=");
        sb.append(this.LIZLLL);
        sb.append(", mLatLng=");
        sb.append(this.LJ);
        sb.append(", mZIndex=");
        sb.append(this.LJFF);
        sb.append(", mAlignmentType=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1IRD(IMarker iMarker) {
        this.LIZ = iMarker;
    }
}
