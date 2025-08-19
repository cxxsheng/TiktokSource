package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01u4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C522901u4 {
    public static final JSONObject LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 == null) {
            return jSONObject;
        }
        try {
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject2.opt(next);
                if (jSONObject.has(next)) {
                    Object objOpt2 = jSONObject.opt(next);
                    if ((objOpt instanceof JSONObject) && (objOpt2 instanceof JSONObject)) {
                        JSONObject jSONObject3 = (JSONObject) objOpt2;
                        LIZ(jSONObject3, (JSONObject) objOpt);
                        jSONObject.putOpt(next, jSONObject3);
                    } else {
                        if (objOpt2 != null && objOpt == null) {
                            objOpt = objOpt2;
                        }
                        jSONObject.putOpt(next, objOpt);
                    }
                } else {
                    jSONObject.putOpt(next, objOpt);
                }
            }
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.aw.i.pla.hos.bu.cro1.IMHunterDataUtilsKt", "recursiveMerge", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.HUNTER, O.C("IMHunterDataUtils recursiveMerge, exception:", th.getMessage()));
            return jSONObject;
        }
    }
}
