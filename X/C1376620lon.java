package X;

import android.content.Context;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376620lon {
    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(InterfaceC1361170lPs interfaceC1361170lPs, Context context, String str, String str2, String str3, String str4, HashMap map, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 64) != 0) {
            map = null;
        }
        interfaceC1361170lPs.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        EnterF2fParams enterF2fParams = new EnterF2fParams();
        if (str == null) {
            str = "";
        }
        enterF2fParams.setGroupId(str);
        if (str2 == null) {
            str2 = "douyidou";
        }
        enterF2fParams.setEnterFrom(str2);
        if (str3 == null) {
            str3 = "";
        }
        enterF2fParams.setEnterFromLog(str3);
        if (str4 == null) {
            str4 = "";
        }
        enterF2fParams.setEnterMethodLog(str4);
        enterF2fParams.setTicket(null);
        enterF2fParams.setExtMobParams(map);
        enterF2fParams.setEnterType(-1);
        C1376790lp4.LIZ(context, enterF2fParams);
    }
}
