package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15mR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20662015mR implements InterfaceC20659715m4 {
    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(9:4|(0)(1:10)|33|13|16|(1:32)(1:20)|21|(1:31)(1:25)|(1:29)(1:35))(1:11)|12|33|13|16|(2:18|32)(0)|21|(2:23|31)(0)|(0)|29) */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.com2.sd.f.vi.ecv10", "isecvi", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r2 = new java.util.ArrayList();
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20662015mR.LIZIZ(java.lang.Object):boolean");
    }

    @Override // X.InterfaceC20659715m4
    public final void LIZ(SharePackage sharePackage, C20660015m7 c20660015m7, Function1<? super SharePackage, Unit> function1) throws JSONException {
        C20661015mH c20661015mHLIZ;
        String strLIZ;
        String strLIZ2;
        C20661015mH c20661015mHLIZ2;
        C20661915mQ c20661915mQLJ;
        C20661515mM c20661515mMLIZ;
        String strLIZIZ;
        JSONObject jSONObjectLJ;
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Bundle extras = sharePackage.getExtras();
        if (c20660015m7 != null && (c20661015mHLIZ2 = c20660015m7.LIZ()) != null && (c20661915mQLJ = c20661015mHLIZ2.LJ()) != null && (c20661515mMLIZ = c20661915mQLJ.LIZ()) != null && (strLIZIZ = c20661515mMLIZ.LIZIZ()) != null && (jSONObjectLJ = C1027390cjW.LJ(strLIZIZ)) != null) {
            Pair[] pairArr = new Pair[2];
            C20661515mM c20661515mMLIZ2 = c20660015m7.LIZ().LJ().LIZ();
            if (c20661515mMLIZ2 != null) {
                numLIZJ = c20661515mMLIZ2.LIZJ();
            } else {
                numLIZJ = null;
            }
            pairArr[0] = TuplesKt.to("msgType", numLIZJ);
            pairArr[1] = TuplesKt.to("msgContent", jSONObjectLJ);
            extras.putString("im_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(pairArr))));
        }
        extras.putBoolean("data_ready", true);
        if (c20660015m7 != null && (c20661015mHLIZ = c20660015m7.LIZ()) != null && (strLIZ = c20661015mHLIZ.LIZ()) != null && (strLIZ2 = C550160Lb9.LIZ(strLIZ)) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bcm_share_id", strLIZ2);
            extras.putString("bcm", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        if (function1 != null) {
            function1.invoke(sharePackage);
        }
    }
}
