package X;

import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.hybrid.RequestSystemContactPermissionMethod;
import com.ss.android.ugc.aweme.hybrid.ShowInnerPushMethod;
import com.ss.android.ugc.aweme.hybrid.XFeedCommentMethod;
import com.ss.android.ugc.aweme.pineapple.RPNormalConfig;
import com.ss.android.ugc.aweme.pineapple.RPNormalSettings;
import com.ss.android.ugc.aweme.pineapple.RPStorageRepo;
import com.ss.android.ugc.aweme.pineapple.RelationRPServiceImpl;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fu3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149240fu3 {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static void LIZ(String str) {
        ALog.i("relation_jsb", str);
    }

    public static void LJFF(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        AtomicBoolean atomicBoolean = LIZ;
        if (atomicBoolean.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register jsb, scene=");
            sb.append(scene);
            sb.append(", already registered, skip");
            LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("register jsb, scene=");
        sb2.append(scene);
        LIZ(StringBuilderCache.release(sb2));
        atomicBoolean.set(true);
        RPNormalConfig rPNormalConfig = (RPNormalConfig) RPNormalSettings.LIZ.getValue();
        if (rPNormalConfig == null) {
            RPNormalConfig.Companion.getClass();
            rPNormalConfig = RPNormalConfig.DEFAULT;
        }
        String commentJsbSpace = rPNormalConfig.getCommentJsbSpace();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("register comment method in space:");
        sb3.append(commentJsbSpace);
        C1102370egS.LIZIZ(StringBuilderCache.release(sb3));
        if (commentJsbSpace != null && commentJsbSpace.length() != 0) {
            XBridge.INSTANCE.registerMethod(XFeedCommentMethod.class, XBridgePlatformType.ALL, commentJsbSpace);
        } else {
            XBridge.INSTANCE.registerMethod(XFeedCommentMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        }
        XBridge xBridge = XBridge.INSTANCE;
        xBridge.registerIDLMethod(C1343350kx8.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(RequestSystemContactPermissionMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1149200ftz.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1149210fu0.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1149280fu7.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1149310fuA.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1149300fu9.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(ShowInnerPushMethod.class, XBridgePlatformType.ALL, "DEFAULT");
        xBridge.registerMethod(C1149340fuD.class, XBridgePlatformType.ALL, "DEFAULT");
        EventCenter.registerJsEventSubscriber("red_packet_state_event", new JsEventSubscriber() { // from class: X.1D8u
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params == null) {
                    return;
                }
                String strOptString = XCollectionsKt.optString(params, "aweme_id", "");
                int iOptInt = XCollectionsKt.optInt(params, "result_code", Integer.MIN_VALUE);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onReceive red_packet_state_event , ");
                sb4.append(strOptString);
                sb4.append(", ");
                sb4.append(iOptInt);
                String msg = StringBuilderCache.release(sb4);
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (iOptInt != Integer.MIN_VALUE) {
                    int i = 0;
                    if (strOptString == null || strOptString.length() == 0) {
                        return;
                    }
                    switch (iOptInt) {
                        case 1:
                        case 2:
                            i = 1;
                            break;
                        case 3:
                            i = 3;
                            break;
                        case 4:
                            i = 4;
                            break;
                        case 5:
                        case 6:
                            i = 5;
                            break;
                    }
                    C1D93 c1d93 = new C1D93();
                    c1d93.LIZ = strOptString;
                    c1d93.LIZIZ = i;
                    RelationRPServiceImpl relationRPServiceImpl = RelationRPServiceImpl.LIZ;
                    RPStorageRepo.LIZIZ().LJ(c1d93.LIZIZ, c1d93.LIZ);
                    RelationRPServiceImpl.LIZIZ.onNext(c1d93);
                }
            }
        });
    }

    public static void LIZIZ(XReadableMap param, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call -> name=");
        sb.append(name);
        sb.append(", ");
        sb.append(FormatExtensionKtKt.toJSONString(param.toMap()));
        LIZ(StringBuilderCache.release(sb));
    }

    public static void LIZJ(String name, String msg) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("log -> name=");
        sb.append(name);
        sb.append(", ");
        sb.append(msg);
        LIZ(StringBuilderCache.release(sb));
    }

    public static void LJ(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resp -> name=");
        sb.append(name);
        sb.append(", call failed, msg=");
        sb.append(str);
        LIZ(StringBuilderCache.release(sb));
    }

    public static void LIZLLL(String name, String str, Map resp) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(resp, "resp");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resp -> name=");
        sb.append(name);
        sb.append(", ");
        sb.append(FormatExtensionKtKt.toJSONString(resp));
        sb.append(", msg=");
        sb.append(str);
        LIZ(StringBuilderCache.release(sb));
    }
}
