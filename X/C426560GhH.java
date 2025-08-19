package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.EcgTraceSpans;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GhH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426560GhH {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final void LIZ(String str) {
        EcgTraceSpans ecgTraceSpans = EcgTraceSpans.LIZ;
        String str2 = this.LIZ;
        String str3 = this.LIZIZ;
        String str4 = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end ===>");
        sb.append(str);
        if (ecgTraceSpans.LIZIZ(str2, str3, str4, StringBuilderCache.release(sb)) == null) {
            String str5 = this.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZJ);
            sb2.append("_end ===>");
            sb2.append(str);
            C426430Gh4.LIZIZ(str5, StringBuilderCache.release(sb2));
        }
    }

    public final void LIZIZ(String str) {
        if (EcgTraceSpans.LIZ.LIZJ(this.LIZ, this.LIZIZ, this.LIZJ, new Throwable(str)) == null) {
            String subTag = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZJ);
            sb.append("_error ===>");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(subTag, "subTag");
            C1G59.LJII(C0GFS.LIZIZ, subTag, strRelease);
        }
    }

    public final void LIZJ(String str) {
        EcgTraceSpans ecgTraceSpans = EcgTraceSpans.LIZ;
        String str2 = this.LIZ;
        String str3 = this.LIZIZ;
        String str4 = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("step ===>");
        sb.append(str);
        if (ecgTraceSpans.LIZIZ(str2, str3, str4, StringBuilderCache.release(sb)) == null) {
            String str5 = this.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZJ);
            sb2.append("_step ===>");
            sb2.append(str);
            C426430Gh4.LIZIZ(str5, StringBuilderCache.release(sb2));
        }
    }

    public C426560GhH(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
