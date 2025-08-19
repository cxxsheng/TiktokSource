package X;

import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AWd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268160AWd {
    public static final String LIZ(IBattleUserInfo iBattleUserInfo) {
        String strRelease;
        Intrinsics.checkNotNullParameter(iBattleUserInfo, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BattleUser{pkResult=");
        sb.append(iBattleUserInfo.getPkResult());
        if (iBattleUserInfo.getMultiPkTeamId() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(", multiPkTeamId=");
            sb2.append(iBattleUserInfo.getMultiPkTeamId());
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
