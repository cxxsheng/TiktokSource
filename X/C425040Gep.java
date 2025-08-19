package X;

import com.ss.android.ugc.aweme.pixelplastic.aigc.AigcTemplateCacheManager;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425040Gep {
    public static final List<AigcItem> LIZIZ(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Lazy lazy = AigcTemplateCacheManager.LIZ;
        return (List) AigcTemplateCacheManager.LIZ().get(effectId);
    }

    public static final void LIZ(String effectId, AigcItem cache) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Lazy lazy = AigcTemplateCacheManager.LIZ;
        if (AigcTemplateCacheManager.LIZ().get(effectId) == null) {
            AigcTemplateCacheManager.LIZ().put(effectId, new ArrayList());
        }
        List list = (List) AigcTemplateCacheManager.LIZ().get(effectId);
        if (list != null) {
            list.add(cache);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0080, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZJ(java.lang.String r8, com.ss.ugc.aweme.pixelplastic.AigcItem r9) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C425040Gep.LIZJ(java.lang.String, com.ss.ugc.aweme.pixelplastic.AigcItem):boolean");
    }
}
