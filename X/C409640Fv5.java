package X;

import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatFeatureConf;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatFeatureMap;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatUIItemConf;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fv5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409640Fv5 {
    public static final C0FQ7 LIZ(GroupChatUIItemConf groupChatUIItemConf, GroupChatFeatureMap groupChatFeatureMap) {
        Map<String, GroupChatFeatureConf> mapLIZ;
        GroupChatFeatureConf groupChatFeatureConf;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(groupChatUIItemConf, "<this>");
        C0FQ7 c0fq7 = new C0FQ7(null, null, 0, 63);
        String featureID = groupChatUIItemConf.getFeatureID();
        Intrinsics.checkNotNullParameter(featureID, "<set-?>");
        c0fq7.LIZLLL = featureID;
        c0fq7.LIZ = groupChatUIItemConf.getFeatureTitle();
        c0fq7.LIZIZ = groupChatUIItemConf.getFeatureSubTitle();
        if (groupChatFeatureMap != null && (mapLIZ = groupChatFeatureMap.LIZ()) != null && (groupChatFeatureConf = mapLIZ.get(groupChatUIItemConf.getFeatureID())) != null && (ext = groupChatFeatureConf.getExt()) != null) {
            c0fq7.LJFF = ext;
        }
        return c0fq7;
    }
}
