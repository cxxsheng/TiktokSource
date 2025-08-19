package X;

import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rzs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614130rzs {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, Object> LIZLLL;

    public final Spm LIZ() {
        C1614140rzt c1614140rzt = Spm.Companion;
        String str = this.LIZ;
        c1614140rzt.getClass();
        Spm spmLIZ = C1614140rzt.LIZ(str);
        Map<String, Object> map = this.LIZLLL;
        if (map != null) {
            spmLIZ.addArgs(map);
        }
        String str2 = this.LIZJ;
        if (str2 != null && str2.length() != 0) {
            spmLIZ.fromSpm(this.LIZJ);
        }
        return spmLIZ;
    }

    public C1614130rzs(String spm, String tagSuffix) {
        Intrinsics.checkNotNullParameter(spm, "spm");
        Intrinsics.checkNotNullParameter(tagSuffix, "tagSuffix");
        this.LIZ = spm;
        this.LIZIZ = tagSuffix;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public final void LIZIZ(String reason, int i) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!C632580Okn.LIZ.getValue().booleanValue()) {
            return;
        }
        Spm spmLIZ = LIZ();
        spmLIZ.result(i);
        spmLIZ.reason(reason);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicSpmMonitor");
        sb.append(this.LIZIZ);
        C1614210s00.LIZIZ(spmLIZ, StringBuilderCache.release(sb));
    }

    public final void LIZJ(String reason, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!C632580Okn.LIZ.getValue().booleanValue()) {
            return;
        }
        Spm spmLIZ = LIZ();
        spmLIZ.reason(reason);
        if (map != null) {
            spmLIZ.args(map);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicSpmMonitor");
        sb.append(this.LIZIZ);
        C1614210s00.LIZIZ(spmLIZ, StringBuilderCache.release(sb));
    }
}
