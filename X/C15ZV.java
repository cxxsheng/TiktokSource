package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.15ZV, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15ZV {
    public final String LIZ;
    public String LIZIZ;
    public final Map<String, String> LIZJ;

    public C15ZV() {
        DefaultFlavorService.LIZIZ().LJ();
        this.LIZ = "snssdk1128";
        this.LIZJ = new LinkedHashMap();
    }

    public final String LIZIZ() {
        String str = this.LIZIZ;
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append("://");
            sb.append(this.LIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            if (true ^ this.LIZJ.isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append('?');
                String strRelease2 = StringBuilderCache.release(sb2);
                for (Map.Entry entry : ((LinkedHashMap) this.LIZJ).entrySet()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease2);
                    sb3.append((String) entry.getKey());
                    sb3.append('=');
                    sb3.append((String) entry.getValue());
                    sb3.append('&');
                    strRelease2 = StringBuilderCache.release(sb3);
                }
                return StringsKt__StringsKt.removeSuffix(strRelease2, (CharSequence) "&");
            }
            return strRelease;
        }
        return "";
    }

    public final void LIZ(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            this.LIZJ.put(str, str2);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addParam exception key is ");
        sb.append(str);
        sb.append(", value is ");
        sb.append(str2);
        IMLog.e("IMShareUriBuilder", StringBuilderCache.release(sb));
    }
}
