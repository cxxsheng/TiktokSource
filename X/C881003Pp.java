package X;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.locallife.ab.LocalLifeBcmChainConfig;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.03Pp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C881003Pp extends AbstractC8145030a {
    public static final C881003Pp c = new C881003Pp();
    public static final String d = "local_life_sale_channel";

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return d;
    }

    @Override // X.AbstractC8145030a
    public final void LJIIIZ(C030M context) {
        Object objCreateFailure;
        JSONArray jSONArray;
        int length;
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LocalLifeBcmChainConfig.LIZ().LJIIIIZZ() == 1) {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity == null) {
                return;
            }
            JSONObject jSONObjectLJI = C1008860cFd.LJI(20, topActivity, false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LocalLifeSaleChannelProviderbcmChain = ");
            sb.append(jSONObjectLJI);
            System.out.println((Object) StringBuilderCache.release(sb));
            Object obj2 = null;
            if (jSONObjectLJI != null) {
                JSONArray jSONArray2 = new JSONArray();
                try {
                    jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObjectLJI, "chain");
                    length = jSONArray.length();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.bu.lo.loc80", "com14bc", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (length > 0) {
                    if (length == 1) {
                        obj = jSONArray.get(0);
                    } else {
                        obj = jSONArray.get(0);
                        obj2 = jSONArray.get(1);
                    }
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                        JSONObject jSONObject = (JSONObject) obj;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        Object obj3 = jSONObject.get("btm");
                        Object obj4 = jSONObject.get("btm_show_id");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("btm", obj3);
                        jSONObject2.put("btm_show_id", obj4);
                        jSONArray2.put(jSONObject2);
                    }
                    if (obj2 != null) {
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                        JSONObject jSONObject3 = (JSONObject) obj2;
                        if (jSONObject3 == null) {
                            jSONObject3 = new JSONObject();
                        }
                        Object obj5 = jSONObject3.get("btm");
                        Object obj6 = jSONObject3.get("btm_show_id");
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("btm", obj5);
                        jSONObject4.put("btm_show_id", obj6);
                        jSONArray2.put(jSONObject4);
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                    Result.m1869exceptionOrNullimpl(objCreateFailure);
                    this.a.LIZ(jSONArray2);
                    return;
                }
                return;
            }
            return;
        }
        System.out.println((Object) "LocalLifeSaleChannelProviderLocalLifeBcmChainConfig.enable() = false");
    }
}
