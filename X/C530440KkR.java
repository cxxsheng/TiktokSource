package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;

/* renamed from: X.0KkR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C530440KkR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2) {
        IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT_GROUP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tag: ");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease == null) {
            strRelease = "";
        }
        IMLog2.LJIIJ(iMModuleTag, strRelease, null);
    }
}
