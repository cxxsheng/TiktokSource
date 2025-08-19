package X;

import com.ss.android.ugc.aweme.utils.netdowngrade.IMNetSceneTag;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248361CsZ {
    public static IMNetSceneTag LIZ(String clientTag) {
        Intrinsics.checkNotNullParameter(clientTag, "clientTag");
        for (IMNetSceneTag iMNetSceneTag : IMNetSceneTag.values()) {
            String[] clientTag2 = iMNetSceneTag.getClientTag();
            if (clientTag2 != null && ArraysKt___ArraysKt.contains(clientTag2, clientTag)) {
                return iMNetSceneTag;
            }
        }
        return IMNetSceneTag.OTHER;
    }
}
