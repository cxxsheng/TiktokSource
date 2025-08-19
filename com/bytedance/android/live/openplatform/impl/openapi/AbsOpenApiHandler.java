package com.bytedance.android.live.openplatform.impl.openapi;

import X.AbstractC1474130oM4;
import X.C1606010rmm;
import X.InterfaceC1474230oME;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public abstract class AbsOpenApiHandler implements InterfaceC1474230oME {
    public final OpenPlatformContext LIZ;
    public final String LIZIZ;
    public final Map<String, AbstractC1474130oM4> LIZJ;
    public final Map<String, Queue<Long>> LIZLLL;

    @Override // X.InterfaceC1474230oME
    public final void sendEvent(String eventName, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
        String str = this.LIZIZ;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("eventName", eventName);
        jSONObject2.put("data", jSONObject);
        iHostLiveOpenPlatformLJIJJ.dispatchHostEvent(str, "live_open_api", jSONObject2);
    }

    public final void LIZIZ(String methodName, Function1<? super Queue<Long>, ? extends AbstractC1474130oM4> methodProvider) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(methodProvider, "methodProvider");
        Map<String, AbstractC1474130oM4> map = this.LIZJ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZLLL;
        Object linkedList = linkedHashMap.get(methodName);
        if (linkedList == null) {
            linkedList = new LinkedList();
            linkedHashMap.put(methodName, linkedList);
        }
        map.put(methodName, methodProvider.invoke(linkedList));
    }

    public AbsOpenApiHandler(OpenPlatformContext openPlatformContext, String appId) {
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZ = openPlatformContext;
        this.LIZIZ = appId;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        LIZIZ("getRoomInfo", new ALambdaS914S0100000_30(this, 986));
        LIZIZ("getUserInfo", new ALambdaS914S0100000_30(this, 987));
        LIZIZ("isFollowingAnchor", new ALambdaS914S0100000_30(this, 988));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    @Override // X.InterfaceC1474230oME
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(org.json.JSONObject r10, X.InterfaceC1474210oMC r11) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.openapi.AbsOpenApiHandler.LIZ(org.json.JSONObject, X.0oMC):void");
    }
}
