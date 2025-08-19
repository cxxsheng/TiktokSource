package X;

import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS165S1200000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12hp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19869012hp {
    public static final ConcurrentHashMap<String, AbstractC19869112hq> LIZ = new ConcurrentHashMap<>();

    /* JADX WARN: Code restructure failed: missing block: B:100:0x003c, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.bytedance.bdp.bdpbase.schema.SchemaInfo r8, com.bytedance.bdp.service.plug.dynamic_container.service.optimize.SchemaConfig r9) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19869012hp.LIZ(com.bytedance.bdp.bdpbase.schema.SchemaInfo, com.bytedance.bdp.service.plug.dynamic_container.service.optimize.SchemaConfig):boolean");
    }

    public static void LIZIZ(Context context, SchemaInfo schemaInfo, String timing) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(timing, "timing");
        BdpPool.postIOQuickly(new ALambdaS165S1200000_39(timing, schemaInfo, context, 15));
    }
}
