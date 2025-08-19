package X;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.entity.dto.ImagePreloadConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.common.Priority;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585240Mqd {
    public static final HashMap<String, Object> LIZ() {
        IHybridHostABService hostAB;
        C584300Mp7 c584300Mp7LJIIJJI;
        String str;
        String str2;
        HashMap<String, Object> map = new HashMap<>();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (c584300Mp7LJIIJJI = hostAB.LJIIJJI()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            boolean z = c584300Mp7LJIIJJI.LIZ;
            String str3 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            if (!c584300Mp7LJIIJJI.LIZIZ) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            sb2.append(str2);
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append(c584300Mp7LJIIJJI.LIZ());
            String strRelease3 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease3);
            if (!c584300Mp7LJIIJJI.LJ) {
                str3 = "0";
            }
            sb4.append(str3);
            map.put("ec_na_mall_preload_image_opt", StringBuilderCache.release(sb4));
        }
        return map;
    }

    public static final int LIZIZ(ECNAMallCardExtra eCNAMallCardExtra, Priority priority, C587350Mu2<String> c587350Mu2, boolean z) {
        List<String> imageUrls;
        InterfaceC589740Mxt iHybridHostFrescoService;
        Intrinsics.checkNotNullParameter(eCNAMallCardExtra, "<this>");
        Intrinsics.checkNotNullParameter(priority, "priority");
        int i = 0;
        if (c587350Mu2 == null) {
            return 0;
        }
        ImagePreloadConfig preloadConfig = eCNAMallCardExtra.getPreloadConfig();
        if (preloadConfig != null && (imageUrls = preloadConfig.getImageUrls()) != null) {
            for (String str : imageUrls) {
                if (c587350Mu2.get(str) == null) {
                    IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                    if (iHybridHostServiceObtainECHostService != null && (iHybridHostFrescoService = iHybridHostServiceObtainECHostService.getIHybridHostFrescoService()) != null) {
                        String bizTag = preloadConfig.getBizTag();
                        String str2 = "";
                        if (bizTag == null) {
                            bizTag = "";
                        }
                        String sceneTag = preloadConfig.getSceneTag();
                        if (sceneTag != null) {
                            str2 = sceneTag;
                        }
                        iHybridHostFrescoService.LJFF(str, priority, bizTag, str2, LIZ(), z, null, null, null);
                    }
                    i++;
                    c587350Mu2.put(str, C587350Mu2.LIZ);
                }
            }
        }
        return i;
    }
}
