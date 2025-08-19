package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jkp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505200Jkp {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i, String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Keva keva = C1754050vdY.LJ().LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KEY_PASSWORD_DETAIL_");
        sb.append(groupId);
        sb.append('_');
        sb.append(i);
        return keva.getString(StringBuilderCache.release(sb), null);
    }
}
