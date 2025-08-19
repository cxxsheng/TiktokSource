package X;

import com.bytedance.android.livesdk.interactivity.api.comment.event.DefaultLandingPanel;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qzN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1575380qzN {
    public final OpenInputSource LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final Map<Object, Object> LIZLLL;
    public JsonObject LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1575380qzN)) {
            return false;
        }
        C1575380qzN c1575380qzN = (C1575380qzN) obj;
        return this.LIZ == c1575380qzN.LIZ && this.LIZIZ == c1575380qzN.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1575380qzN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1575380qzN.LIZLLL);
    }

    public final int hashCode() {
        OpenInputSource openInputSource = this.LIZ;
        int iHashCode = openInputSource == null ? 0 : openInputSource.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        Map<Object, Object> map = this.LIZLLL;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrepareInputParam(openInputSource=");
        sb.append(this.LIZ);
        sb.append(", triggerTime=");
        sb.append(this.LIZIZ);
        sb.append(", defaultLandingPanel=");
        sb.append(this.LIZJ);
        sb.append(", extraMap=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1575380qzN() {
        this(OpenInputSource.Unknow, System.currentTimeMillis(), DefaultLandingPanel.Default.getPanel(), null);
    }

    public C1575380qzN(OpenInputSource openInputSource, long j, String str, Map<Object, ? extends Object> map) {
        this.LIZ = openInputSource;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = map;
    }
}
