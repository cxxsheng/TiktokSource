package X;

import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Objects;

/* renamed from: X.0J18, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J18 {
    public MetaInfo LIZ;
    public String LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public String LJFF;

    public final int hashCode() {
        MetaInfo metaInfo = this.LIZ;
        if (metaInfo != null) {
            return metaInfo.hashCode();
        }
        return 0;
    }

    public final String toString() {
        if (this.LIZ == null) {
            return "{}";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{");
        sb.append(this.LIZ.appId);
        sb.append(" / ");
        sb.append(this.LIZ.appName);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0J18.class == obj.getClass()) {
            return Objects.equals(this.LIZ, ((C0J18) obj).LIZ);
        }
        return false;
    }
}
