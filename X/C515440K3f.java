package X;

import com.ss.android.ugc.aweme.utils.InitVESDKBeforeGetFileInfo;
import com.ss.android.vesdk.VEUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C515440K3f {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        String mimeType = VEUtils.getMimeType(path);
        Intrinsics.checkNotNullExpressionValue(mimeType, "getMimeType(...)");
        return mimeType;
    }

    public static VEUtils.VEVideoFileInfo LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        if (((Boolean) InitVESDKBeforeGetFileInfo.LIZ.getValue()).booleanValue()) {
            C2268221DjV.LIZ().LJJJJLL().initVESDK();
        }
        return VEUtils.getVEVideoFileInfo(str);
    }
}
