package X;

import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.ab.SlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566200qkZ {
    public final C146D LIZ;

    public C1566200qkZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
    }

    public static void LIZ(C1566200qkZ c1566200qkZ, C1566270qkg c1566270qkg, String label, Map map) {
        C1566190qkY c1566190qkY;
        Integer feedCardType;
        c1566200qkZ.getClass();
        Intrinsics.checkNotNullParameter(label, "label");
        if (c1566270qkg != null && (c1566190qkY = c1566270qkg.LJFF) != null) {
            C1566250qke c1566250qke = c1566190qkY.LIZ;
            if (map != null) {
                map.putAll(c1566190qkY.LIZJ);
            }
            if (map != null) {
                map.put("is_scroll_back", Boolean.valueOf(SlideBackExperiment.LIZ(c1566200qkZ.LIZ, true)));
            }
            String str = c1566190qkY.LIZIZ;
            AdLynxContainerModel adLynxContainerModel = c1566270qkg.LJI;
            if (adLynxContainerModel != null && (feedCardType = adLynxContainerModel.getFeedCardType()) != null && feedCardType.intValue() == 1) {
                str = "card";
            }
            C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("draw_ad", label, c1566250qke.LIZJ, c1566250qke.LIZLLL, String.valueOf(c1566250qke.LJ), null);
            c19818112ZcLIZ.LIZLLL(str, "refer");
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_loki");
                c19818112ZcLIZ.LIZJ(StringBuilderCache.release(sb), "sub_refer");
            }
            c19818112ZcLIZ.LIZ(map);
            c19818112ZcLIZ.LJIIIZ();
        }
    }
}
