package X;

import com.ss.android.ugc.aweme.im.abtest.IMSharePanelAddSearchExp;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e92, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081650e92 {
    public static final boolean LIZ(IMShareContactType iMShareContactType) {
        Intrinsics.checkNotNullParameter(iMShareContactType, "<this>");
        if (IMSharePanelAddSearchExp.LIZ()) {
            if (iMShareContactType == IMShareContactType.MORE || iMShareContactType == IMShareContactType.SEARCH) {
                return true;
            }
            return false;
        }
        if (iMShareContactType == IMShareContactType.MORE) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(String typeStr) {
        Intrinsics.checkNotNullParameter(typeStr, "typeStr");
        if (IMSharePanelAddSearchExp.LIZ()) {
            if (!Intrinsics.areEqual(typeStr, IMShareContactType.MORE.getKey()) && !Intrinsics.areEqual(typeStr, IMShareContactType.SEARCH.getKey())) {
                return false;
            }
            return true;
        }
        return Intrinsics.areEqual(typeStr, IMShareContactType.MORE.getKey());
    }
}
