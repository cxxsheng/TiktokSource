package X;

import com.bytedance.ies.argus.base.ArgusReportPlatform;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pdQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523330pdQ {
    public final boolean LIZ;
    public boolean LIZIZ;
    public Function0<? extends JSONObject> LIZJ;
    public ArgusReportPlatform LIZLLL;

    public C1523330pdQ(int i) {
        ArgusReportPlatform reportPlatform = ArgusReportPlatform.ONLY_SLARDAR;
        Intrinsics.checkNotNullParameter(reportPlatform, "reportPlatform");
        this.LIZ = true;
        this.LIZIZ = false;
        this.LIZJ = null;
        this.LIZLLL = reportPlatform;
    }
}
