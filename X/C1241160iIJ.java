package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0iIJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241160iIJ {
    public final long LIZ = System.nanoTime();
    public long LIZIZ = 0;
    public long LIZJ = 0;
    public long LIZLLL = 0;
    public long LJ = 0;
    public String LJFF = null;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadNurse(loadInitialTime=");
        sb.append(this.LIZIZ - this.LIZ);
        sb.append(", perf_external_file_io=");
        sb.append(this.LIZJ);
        sb.append(", perf_internal_file_io=");
        sb.append(this.LIZLLL);
        sb.append(", perf_resolve_config_perf=");
        sb.append(this.LJ);
        sb.append(", errorMsg=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(String str, boolean z) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            str2 = "internal-";
        } else {
            str2 = "external-";
        }
        sb.append(str2);
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (this.LJFF != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LJFF);
            sb2.append(';');
            sb2.append(strRelease);
            strRelease = StringBuilderCache.release(sb2);
        }
        this.LJFF = strRelease;
    }
}
