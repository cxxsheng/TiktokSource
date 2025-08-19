package X;

import android.content.Context;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.message.LiveImUnifyMessageConfig;
import com.bytedance.android.livesdk.unify.business.UnifyLiveMessageManagerProvider;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409310mfW implements InterfaceC1409360mfb {
    public final /* synthetic */ C1410900mi5 a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
    public final BaseStatefulMethod<?, ?> provideMethod() {
        final C1410900mi5 c1410900mi5 = this.a;
        c1410900mi5.getClass();
        return new BaseStatefulMethod<JSONObject, JSONObject>() { // from class: X.0mfU
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
            public final void onTerminate() {
            }

            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
            public final void invoke(JSONObject jSONObject, CallContext context) throws JSONException {
                IMessageManager iMessageManagerLIZ;
                Integer numValueOf;
                Iterator<String> itKeys;
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                c1410900mi5.getClass();
                C1410900mi5.LIZIZ("connect message manager");
                c1410900mi5.LIZ();
                JSONObject jSONObject2 = new JSONObject();
                String strOptString = params.optString("roomID", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString);
                if (longOrNull == null) {
                    jSONObject2.put("code", 0);
                    finishWithResult(jSONObject2);
                    return;
                }
                String strOptString2 = params.optString(Scene.SCENE_SERVICE, "venue");
                int iOptInt = params.optInt("service", 0);
                int iOptInt2 = params.optInt("method", 0);
                JSONObject jSONObjectOptJSONObject = params.optJSONObject("custom_params");
                HashMap map = new HashMap();
                if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObjectOptJSONObject.get(next).toString());
                    }
                }
                map.put("room_id", longOrNull.toString());
                C1410900mi5 c1410900mi52 = c1410900mi5;
                if (iOptInt > 0 && iOptInt2 > 0) {
                    context.getContext();
                    iMessageManagerLIZ = C1407680mct.LIZJ(iOptInt, iOptInt2, map);
                } else {
                    Context context2 = context.getContext();
                    long jLongValue = longOrNull.longValue();
                    Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new C1606410rnQ(jLongValue));
                    IInterceptor iInterceptorLIZLLL = C1407680mct.LIZLLL();
                    if (iInterceptorLIZLLL != null) {
                        arrayList.add(iInterceptorLIZLLL);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (iInterceptorLIZLLL instanceof OnInterceptListener) {
                        arrayList2.add(iInterceptorLIZLLL);
                    }
                    C1DLJ c1dlj = new C1DLJ(context2, strOptString2, jLongValue, currentUserIdStr, mapEmptyMap, arrayList, arrayList2);
                    LiveImUnifyMessageConfig outer = LiveImUnifyMessageConfig.getOuter(strOptString2);
                    if (outer != null && outer.useUnify() && outer.getService() > 0 && outer.getMethod() > 0) {
                        iMessageManagerLIZ = UnifyLiveMessageManagerProvider.LIZ(outer.getService(), outer.getMethod(), c1dlj.LIZIZ(), arrayList, arrayList2, Collections.emptyList());
                    } else {
                        iMessageManagerLIZ = C1408970mey.LIZ(c1dlj);
                    }
                }
                c1410900mi52.LIZJ = iMessageManagerLIZ;
                IMessageManager iMessageManager = c1410900mi5.LIZJ;
                if (iMessageManager != null) {
                    iMessageManager.startMessage();
                }
                C1410900mi5 c1410900mi53 = c1410900mi5;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create and start message manager: ");
                IMessageManager iMessageManager2 = c1410900mi5.LIZJ;
                if (iMessageManager2 != null) {
                    numValueOf = Integer.valueOf(iMessageManager2.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", roomId: ");
                sb.append(longOrNull);
                String strRelease = StringBuilderCache.release(sb);
                c1410900mi53.getClass();
                C1410900mi5.LIZIZ(strRelease);
                jSONObject2.put("code", 1);
                finishWithResult(jSONObject2);
            }
        };
    }

    @Override // X.InterfaceC1409360mfb
    public final void release() {
        this.a.getClass();
        C1410900mi5.LIZIZ("venue jsb release");
        this.a.LIZ();
    }

    public C1409310mfW(C1410900mi5 c1410900mi5) {
        this.a = c1410900mi5;
    }
}
