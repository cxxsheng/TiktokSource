package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.upload.PublishType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745020T4f {
    public final String LIZ;
    public final PublishType LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public String LJI;
    public boolean LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Record(creationId='");
        sb.append(this.LIZ);
        sb.append("', type=");
        sb.append(this.LIZIZ);
        sb.append(", initMB=");
        sb.append(this.LIZJ);
        sb.append(", beforeCompileMB=");
        sb.append(this.LIZLLL);
        sb.append(", afterCompileMB=");
        sb.append(this.LJ);
        sb.append(", compileFileMB=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C745020T4f(String creationId, PublishType type) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = creationId;
        this.LIZIZ = type;
        this.LIZJ = 0.0f;
        this.LIZLLL = 0.0f;
        this.LJ = 0.0f;
        this.LJFF = 0.0f;
        this.LJI = "";
        this.LJII = true;
    }
}
