package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01pN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C493801pN {
    public static final HashMap<String, String> LIZ(String str, String str2) {
        boolean z;
        HashMap<String, String> map = new HashMap<>();
        if (str != null && str2 != null) {
            if (str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z || !Intrinsics.areEqual("awli4y4n2of8jsz1", str)) {
                return map;
            }
            try {
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str2), "track_info");
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt != null) {
                        map.put(next, objOpt.toString());
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                return map;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.sicily.anc40", "getSicilyAnchorParams", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return map;
    }
}
