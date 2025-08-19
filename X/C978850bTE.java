package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bTE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978850bTE {
    public static final /* synthetic */ int LIZIZ = 0;
    public final NearbyPageType LIZ;

    public C978850bTE(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public final void LIZ(int i, String eventName, String str, HashMap map) {
        String string;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("enter_from", C979750bUg.LJIIJ(this.LIZ));
            jSONObject2.put("life_homepage_fresh_type", C997300bwz.LIZIZ(this.LIZ));
            jSONObject2.put("tab_city", NearbyC2CardMobUtils.LJI());
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject2.put((String) entry.getKey(), entry.getValue());
                }
            }
            if (str != null) {
                C021S.LIZLLL(jSONObject2, new JSONObject(str), true);
                jSONObject = jSONObject2;
            } else {
                jSONObject = null;
            }
            Result.m1866constructorimpl(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.ut.res31", "r", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        NearbyPageType nearbyPageType = this.LIZ;
        if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
            Map mapLIZ = C987290bgq.LIZ(nearbyPageType);
            Object objOpt = jSONObject2.opt("life_extra_info");
            if (objOpt != null && (objOpt instanceof String) && ((CharSequence) objOpt).length() > 0) {
                JSONObject jSONObject3 = new JSONObject((String) objOpt);
                Iterator<String> itKeys = jSONObject3.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt2 = jSONObject3.opt(next);
                    if ((objOpt2 instanceof String) && objOpt2 != null) {
                        Intrinsics.checkNotNull(next);
                        mapLIZ.put(next, objOpt2);
                    }
                }
            }
            jSONObject2.put("life_extra_info", C021S.LJIIIIZZ(mapLIZ));
        }
        try {
            String string2 = "";
            if (!jSONObject2.has("first_pull_scene")) {
                string = "";
            } else {
                string = JSONObjectProtectorUtils.getString(jSONObject2, "first_pull_scene");
            }
            if (jSONObject2.has("resource_type")) {
                string2 = JSONObjectProtectorUtils.getString(jSONObject2, "resource_type");
            }
            if (i == 1) {
                if (!TextUtils.equals(string2, "dot") || !TextUtils.equals(string, "20")) {
                    return;
                }
            } else if (i == 2 && (!TextUtils.equals(string2, "bubble") || !TextUtils.equals(string, "20"))) {
                return;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bas1.ut.res31", "r", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        C1002310c54.LIZLLL(eventName, jSONObject2);
    }
}
