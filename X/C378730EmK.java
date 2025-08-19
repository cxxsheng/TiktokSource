package X;

import com.ss.android.ugc.aweme.localize.biz.follow.LocalizeFollowTableRefactorEnable;
import com.ss.android.ugc.aweme.localize.biz.friend.LocalizeFriendTableRefactorEnable;
import com.ss.android.ugc.aweme.localize.settings.LocalizeDataRefactorEnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EmK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378730EmK {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (((Boolean) LocalizeFollowTableRefactorEnable.LIZ.getValue()).booleanValue() && LocalizeDataRefactorEnable.LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (((Boolean) LocalizeFriendTableRefactorEnable.LIZ.getValue()).booleanValue() && LocalizeDataRefactorEnable.LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(String idlTableName) {
        Intrinsics.checkNotNullParameter(idlTableName, "idlTableName");
        if (LocalizeDataRefactorEnable.LIZ() && C378490Elw.LIZIZ.LIZIZ().LIZIZ(idlTableName)) {
            return true;
        }
        return false;
    }
}
