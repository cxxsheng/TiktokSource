package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724880usV {
    public static String LIZ(UserActiveFetchScene fetchScene, String groupId) {
        String str;
        Intrinsics.checkNotNullParameter(fetchScene, "fetchScene");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        int i = C1854340yFJ.LIZ[fetchScene.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            str = "chat";
        } else {
            str = "share";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(groupId);
        return StringBuilderCache.release(sb);
    }
}
