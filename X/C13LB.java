package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.IPortraitService;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.13LB, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13LB {
    public final IPortraitService LIZ;
    public final Map<String, List<String>> LIZIZ = new HashMap();

    public C13LB() {
        IPortraitService iPortraitService = (IPortraitService) InjectedConfigManager.getConfig(IPortraitService.class);
        iPortraitService = iPortraitService == null ? IPortraitService.EMPTY : iPortraitService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IPortraitService: ");
        sb.append(iPortraitService);
        LIZIZ(StringBuilderCache.release(sb));
        this.LIZ = iPortraitService;
    }

    public static void LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            C20101313eC.LIZ("PortraitService", str);
        }
    }

    public static MetaInfo LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        SimVideoUrlModel simVideoUrlModelLIZJ = C1232350i46.LIZ.LIZJ(str);
        if (simVideoUrlModelLIZJ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMetaInfoByVid not find media in list,videoId = ");
            sb.append(str);
            LIZIZ(StringBuilderCache.release(sb));
            return null;
        }
        if (TextUtils.isEmpty(simVideoUrlModelLIZJ.getMeta())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getMetaInfoByVid media meta is null,videoId = ");
            sb2.append(str);
            LIZIZ(StringBuilderCache.release(sb2));
            return null;
        }
        return MetaInfo.from(simVideoUrlModelLIZJ.getMeta());
    }
}
