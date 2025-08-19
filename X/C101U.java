package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.excitingvideo.model.StyleInfo;
import com.ss.android.excitingvideo.utils.GsonUtil;
import kotlin.jvm.JvmStatic;

/* renamed from: X.101U, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C101U {
    @JvmStatic
    public static StyleInfo LIZ(String str) {
        if (str != null && str.length() != 0) {
            return (StyleInfo) GsonProtectorUtils.fromJson(GsonUtil.INSTANCE.getGson(), str, StyleInfo.class);
        }
        return null;
    }
}
