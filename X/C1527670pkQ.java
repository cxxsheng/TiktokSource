package X;

import android.net.Uri;
import android.util.LruCache;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.base.TraceEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pkQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527670pkQ {
    public static final C1527670pkQ LIZ = new C1527670pkQ();
    public static final LruCache<String, AnnieXLynxModel> LIZIZ = new LruCache<>(5);

    public static AnnieXLynxModel LIZIZ(Uri schema, TemplateData templateData, String bid, String sessionId) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        TraceEvent.beginSection("AnnieXLynxModelBuilder:preBuild");
        try {
            LIZ.getClass();
            AnnieXLynxModel annieXLynxModelLIZ = LIZIZ.get(sessionId);
            if (annieXLynxModelLIZ == null) {
                annieXLynxModelLIZ = LIZ(schema, templateData, bid, sessionId);
            }
            return annieXLynxModelLIZ;
        } finally {
            TraceEvent.endSection("AnnieXLynxModelBuilder:preBuild");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012a A[PHI: r10
      0x012a: PHI (r10v1 com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService) = 
      (r10v0 com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService)
      (r10v3 com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService)
      (r10v3 com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService)
     binds: [B:40:0x0116, B:42:0x0119, B:44:0x0128] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0144 A[PHI: r5 r10
      0x0144: PHI (r5v4 java.util.Map<java.lang.String, ? extends java.lang.Object>) = 
      (r5v1 java.util.Map<java.lang.String, ? extends java.lang.Object>)
      (r5v5 java.util.Map<java.lang.String, ? extends java.lang.Object>)
     binds: [B:56:0x0142, B:44:0x0128] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r10v2 com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService) = 
      (r10v1 com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService)
      (r10v3 com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService)
     binds: [B:56:0x0142, B:44:0x0128] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0158 A[PHI: r5
      0x0158: PHI (r5v2 java.util.Map<java.lang.String, ? extends java.lang.Object>) = 
      (r5v1 java.util.Map<java.lang.String, ? extends java.lang.Object>)
      (r5v4 java.util.Map<java.lang.String, ? extends java.lang.Object>)
      (r5v4 java.util.Map<java.lang.String, ? extends java.lang.Object>)
     binds: [B:56:0x0142, B:58:0x0151, B:60:0x0155] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.anniex.model.AnnieXLynxModel LIZ(android.net.Uri r35, com.lynx.tasm.TemplateData r36, java.lang.String r37, java.lang.String r38) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1527670pkQ.LIZ(android.net.Uri, com.lynx.tasm.TemplateData, java.lang.String, java.lang.String):com.bytedance.android.anniex.model.AnnieXLynxModel");
    }
}
