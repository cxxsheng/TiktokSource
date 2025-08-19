package X;

import android.net.Uri;
import com.bytedance.bdp.service.plug.dynamic_container.service.optimize.SchemaConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19869112hq {
    public final String LIZ;
    public final Uri LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public long LJ;

    public long LIZIZ() {
        return this.LIZLLL;
    }

    public String LIZ() {
        String string = this.LIZIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        return string;
    }

    public final boolean LIZJ() {
        if (this.LJ == -1 || System.currentTimeMillis() - this.LJ < LIZIZ()) {
            return true;
        }
        return false;
    }

    public final String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type=");
        sb.append(this.LIZ);
        sb.append(" schema=");
        sb.append(LIZ());
        return StringBuilderCache.release(sb);
    }

    public AbstractC19869112hq(String type, Uri uri, SchemaConfig config) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = type;
        this.LIZIZ = uri;
        this.LIZJ = "default_bid";
        this.LIZLLL = 60000L;
        this.LJ = -1L;
    }
}
