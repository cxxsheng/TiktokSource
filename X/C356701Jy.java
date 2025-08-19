package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("video_drawback_text")
/* renamed from: X.01Jy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C356701Jy {
    public static String LIZ;

    @JvmStatic
    public static final String LIZ() {
        if (LIZ == null) {
            LIZ = ABManager.getInstance().getStringValue(true, "video_drawback_text", 31744, "当前内容处于非公开状态，你暂无查看权限");
        }
        String str = LIZ;
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
        return str;
    }
}
