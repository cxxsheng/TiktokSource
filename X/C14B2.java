package X;

import android.net.Uri;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.preload.PreloadKeyAdaptionAB;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14B2, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14B2 {
    public static String LIZIZ(C2194581Ao1 c2194581Ao1) {
        String id = null;
        if (c2194581Ao1 != null) {
            String playUri = c2194581Ao1.getPlayUri();
            if (playUri != null && playUri.length() != 0) {
                if (c2194581Ao1 != null) {
                    id = c2194581Ao1.getPlayUri();
                }
                String strHexDigest = Md5Utils.hexDigest(Uri.parse(id).getPath());
                Intrinsics.checkNotNullExpressionValue(strHexDigest, "hexDigest(...)");
                return strHexDigest;
            }
            if (c2194581Ao1 != null) {
                id = c2194581Ao1.getId();
            }
        }
        return String.valueOf(id);
    }

    public static String LIZ(C2194581Ao1 c2194581Ao1) {
        String id;
        int intValue = ABManager.getInstance().getIntValue(true, "music_preload_cachekey_gen", 31744, 0);
        if ((c2194581Ao1 instanceof C2194651Ao8) && intValue == 1 && ((Boolean) PreloadKeyAdaptionAB.LIZ.getValue()).booleanValue()) {
            return LIZIZ(c2194581Ao1);
        }
        StringBuilder sb = new StringBuilder();
        String playUri = null;
        if (c2194581Ao1 != null) {
            id = c2194581Ao1.getId();
        } else {
            id = null;
        }
        sb.append(id);
        sb.append('_');
        if (c2194581Ao1 != null) {
            playUri = c2194581Ao1.getPlayUri();
        }
        sb.append(Md5Utils.hexDigest(playUri));
        return sb.toString();
    }

    public static String LIZJ(Long l) {
        String strRelease;
        if (l != null) {
            float fLongValue = l.longValue();
            if (fLongValue > 1048576.0f) {
                StringBuilder sb = StringBuilderCache.get();
                String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fLongValue / 1048576.0f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
                sb.append("MB");
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fLongValue / 1024.0f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                sb2.append(str2);
                sb2.append("KB");
                strRelease = StringBuilderCache.release(sb2);
            }
        } else {
            strRelease = null;
        }
        return String.valueOf(strRelease);
    }
}
