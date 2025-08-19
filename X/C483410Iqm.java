package X;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Iqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C483410Iqm {
    public static volatile C483410Iqm LIZIZ;
    public final String LIZ;

    public static C483410Iqm LIZ() {
        if (LIZIZ == null) {
            synchronized (C483410Iqm.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C483410Iqm();
                }
            }
        }
        return LIZIZ;
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("/systemdown");
        return StringBuilderCache.release(sb);
    }

    public C483410Iqm() {
        this.LIZ = "https://developer.toutiao.com";
        String strReplaceOpenApiDomain = ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).replaceOpenApiDomain();
        this.LIZ = "https://developer.toutiao.com";
        if (!TextUtils.isEmpty(strReplaceOpenApiDomain)) {
            this.LIZ = strReplaceOpenApiDomain;
        }
    }
}
