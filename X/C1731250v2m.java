package X;

import com.ss.android.ugc.aweme.im.sdk.abtest.ABAllMsgCellViewHolderExpNormal;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABAllMsgCellViewHolderExpPrecise;

/* renamed from: X.0v2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731250v2m {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (!ABAllMsgCellViewHolderExpPrecise.INSTANCE.isTestOpen() && !ABAllMsgCellViewHolderExpNormal.INSTANCE.isTestOpen()) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(int i) {
        boolean zLIZ;
        ABAllMsgCellViewHolderExpPrecise aBAllMsgCellViewHolderExpPrecise = ABAllMsgCellViewHolderExpPrecise.INSTANCE;
        if (!aBAllMsgCellViewHolderExpPrecise.isWhiteListOpen() && !ABAllMsgCellViewHolderExpNormal.INSTANCE.isWhiteListOpen()) {
            if (!C19913712p2.LIZ(String.valueOf(i))) {
                zLIZ = true;
            } else {
                zLIZ = false;
            }
        } else {
            zLIZ = C19913712p2.LIZ(String.valueOf(i));
        }
        if ((!aBAllMsgCellViewHolderExpPrecise.isEnable() && !ABAllMsgCellViewHolderExpNormal.INSTANCE.isEnable()) || !zLIZ) {
            return false;
        }
        return true;
    }
}
