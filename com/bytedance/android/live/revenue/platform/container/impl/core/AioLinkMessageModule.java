package com.bytedance.android.live.revenue.platform.container.impl.core;

import X.C1486800ogV;
import X.C21092317Ze;
import X.C21092617Zh;
import X.C21122317eU;
import X.C21133517gI;
import X.C21136417gl;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.platform.aio.channel.js.JsBridgeChannelClient;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.WritableMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes39.dex */
public final class AioLinkMessageModule extends LynxModule {
    @LynxMethod
    public final WritableMap onMessage(String param) {
        JavaOnlyMap javaOnlyMapFrom;
        C21133517gI c21133517gI;
        if (LynxBridgeHook.INSTANCE.hookParams(this.mContext, new String[]{"com/bytedance/android/live/revenue/platform/container/impl/core/AioLinkMessageModule", "onMessage", "(Ljava/lang/String;)Lcom/lynx/react/bridge/WritableMap;"}, param)) {
            return new JavaOnlyMap();
        }
        Intrinsics.checkNotNullParameter(param, "param");
        try {
            Object obj = this.mParam;
            if ((obj instanceof C21092617Zh) && ((C21092617Zh) obj) != null) {
                C21136417gl message = (C21136417gl) Json.getGson().fromJson(param, TypesJVMKt.getJavaType(Reflection.typeOf(C21136417gl.class)));
                Intrinsics.checkNotNullParameter(message, "message");
                C21122317eU c21122317eU = ((C21092317Ze) C1486800ogV.LIZ(C21092317Ze.class)).c;
                if (c21122317eU != null && (c21133517gI = c21122317eU.LIZ) != null) {
                    JsBridgeChannelClient jsBridgeChannelClientLIZLLL = c21133517gI.LIZLLL();
                    jsBridgeChannelClientLIZLLL.getClass();
                    jsBridgeChannelClientLIZLLL.LJI(message, true);
                }
            }
            javaOnlyMapFrom = JavaOnlyMap.from(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("code", 1)));
            Intrinsics.checkNotNull(javaOnlyMapFrom);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.pla.con.im.co.aio3", "ome", "java/lang/Exception", ProfileManager.VERSION);
            javaOnlyMapFrom = JavaOnlyMap.from(MapsKt__MapsKt.mapOf(TuplesKt.to("code", 0), TuplesKt.to("message", e.getMessage())));
            Intrinsics.checkNotNull(javaOnlyMapFrom);
        }
        LynxBridgeHook.INSTANCE.hookReturn(javaOnlyMapFrom);
        return javaOnlyMapFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AioLinkMessageModule(Context context, Object invoker) {
        super(context, invoker);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(invoker, "invoker");
    }
}
