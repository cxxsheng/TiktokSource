package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.excitingvideo.model.AdMeta;
import com.ss.android.excitingvideo.utils.GsonUtil;
import kotlin.jvm.JvmStatic;

/* renamed from: X.101T, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C101T {
    @JvmStatic
    public static AdMeta LIZ(String str) {
        if (str != null && str.length() != 0) {
            return (AdMeta) GsonProtectorUtils.fromJson(GsonUtil.INSTANCE.getGson(), str, AdMeta.class);
        }
        return null;
    }
}
