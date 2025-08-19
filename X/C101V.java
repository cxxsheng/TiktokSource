package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.excitingvideo.model.ImageInfo;
import com.ss.android.excitingvideo.utils.GsonUtil;
import kotlin.jvm.JvmStatic;

/* renamed from: X.101V, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C101V {
    @JvmStatic
    public static ImageInfo LIZ(String str) {
        if (str != null && str.length() != 0) {
            return (ImageInfo) GsonProtectorUtils.fromJson(GsonUtil.INSTANCE.getGson(), str, ImageInfo.class);
        }
        return null;
    }
}
