package X;

import com.bytedance.im.core.model.Message;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731260v2n {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(Message message) {
        String str;
        Map<String, String> ext;
        if (message != null && (ext = message.getExt()) != null) {
            str = ext.get("a:effect_biz_scene");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "pattern_new_year");
    }
}
