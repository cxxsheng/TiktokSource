package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSaveLivePhotoFixExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K4j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C515740K4j {
    public static C515730K4i LIZ(String str, String str2, String tmpDecodedVideoPath) {
        Intrinsics.checkNotNullParameter(tmpDecodedVideoPath, "tmpDecodedVideoPath");
        if (((Boolean) ImSaveLivePhotoFixExperiment.LIZ.getValue()).booleanValue()) {
            InterfaceC1745160vPD avTools = PlatformAbility.LIZIZ.getAvTools();
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            C515730K4i c515730K4iLJJIJIIJIL = avTools.LJJIJIIJIL(str, str2);
            IMModuleTag iMModuleTag = IMModuleTag.SAVE_VIDEO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("encodeLivePhoto new encodeLivePhotoResult ");
            sb.append(c515730K4iLJJIJIIJIL);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return c515730K4iLJJIJIIJIL;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC1745160vPD avTools2 = PlatformAbility.LIZIZ.getAvTools();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int iLJJIJL = avTools2.LJJIJL(str, str2, tmpDecodedVideoPath);
        IMModuleTag iMModuleTag2 = IMModuleTag.SAVE_VIDEO;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("encodeLivePhoto old resultCode ");
        sb2.append(iLJJIJL);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        return new C515730K4i(iLJJIJL, CollectionsKt__CollectionsKt.arrayListOf(tmpDecodedVideoPath), System.currentTimeMillis() - jCurrentTimeMillis, false, "");
    }
}
