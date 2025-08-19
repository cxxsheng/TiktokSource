package X;

import com.ss.android.ugc.aweme.wavepublish.infini.compile.ToolsCompileImageHeifEnable;

/* renamed from: X.0l74, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349510l74 {
    public static final String LIZ(String str) {
        if (!ToolsCompileImageHeifEnable.LIZ() || str == null) {
            return ".jpeg";
        }
        switch (str.hashCode()) {
            case -1487464693:
                if (!str.equals("image/heic")) {
                    return ".jpeg";
                }
                return ".heic";
            case -1487464690:
                if (!str.equals("image/heif")) {
                    return ".jpeg";
                }
                return ".heif";
            case -1487394660:
                str.equals("image/jpeg");
                return ".jpeg";
            case -1487018032:
                if (!str.equals("image/webp")) {
                    return ".jpeg";
                }
                return ".webp";
            case -879272239:
                if (!str.equals("image/bmp")) {
                    return ".jpeg";
                }
                return ".bmp";
            case -879267568:
                if (!str.equals("image/gif")) {
                    return ".jpeg";
                }
                return ".gif";
            case -879258763:
                if (!str.equals("image/png")) {
                    return ".jpeg";
                }
                return ".png";
            case 1127302601:
                if (!str.equals("image/awebp")) {
                    return ".jpeg";
                }
                return ".awebp";
            default:
                return ".jpeg";
        }
    }
}
