package X;

import com.bytedance.android.ec.host.api.core.api.IECImageXService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch.ECPrefetchSetting;
import com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch.NAMallPrefetchSetting;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0NFL, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NFL {
    public static final C0NFL LIZ = new C0NFL();

    public static Map LIZ() {
        String str;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        ECPrefetchSetting.LIZ.getClass();
        boolean zLIZ = ECPrefetchSetting.LIZ().LIZ();
        String str3 = ProfileManager.VERSION;
        if (!zLIZ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        if (!ECPrefetchSetting.LIZ().LIZJ()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        sb2.append(str2);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        List<String> listLJFF = ECPrefetchSetting.LIZ().LJFF();
        if (listLJFF == null || listLJFF.isEmpty()) {
            str3 = "0";
        }
        sb3.append(str3);
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ec_mall_preload_image_opt", StringBuilderCache.release(sb3)));
    }

    public static void LIZIZ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ECPrefetchSetting.LIZ.getClass();
        List<String> listLJFF = ECPrefetchSetting.LIZ().LJFF();
        if (listLJFF != null) {
            linkedHashSet.addAll(listLJFF);
        }
        NAMallPrefetchSetting.LIZ.getClass();
        List<String> listLJI = NAMallPrefetchSetting.LIZ().LJI();
        if (listLJI != null) {
            linkedHashSet.addAll(listLJI);
        }
        C592460N5l.LIZ.getClass();
        List<String> listLJIILL = C592460N5l.LIZ().LJIILL();
        if (listLJIILL != null) {
            linkedHashSet.addAll(listLJIILL);
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            IECImageXService iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
            if (iECImageXService != null) {
                iECImageXService.urlPreConnect(str);
            }
        }
    }
}
