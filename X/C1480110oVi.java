package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ILiveMessage;
import com.bytedance.android.live.base.model.message.LiveMessageInject;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.bl.LiveMessage;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.message.ExternalMessageInject;
import com.bytedance.android.livesdkapi.message.ExternalMessageType;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0oVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480110oVi {
    @JvmStatic
    public static IProtoDecoder LIZIZ(Class cls) {
        IProtoDecoder protoDecoder = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).getProtoDecoder(cls);
        if (protoDecoder == null) {
            IProtoDecoder iProtoDecoder = ExternalMessageInject.LIZIZ().LIZIZ.get(cls);
            if (!(iProtoDecoder instanceof IProtoDecoder)) {
                return null;
            }
            return iProtoDecoder;
        }
        return protoDecoder;
    }

    @JvmStatic
    public static void LIZLLL(String str) {
        if (str == null) {
            return;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "Webcast", false, 2, null)) {
            ((HashSet) C1620750sAY.c).add(str);
            return;
        }
        Set<String> set = C1620750sAY.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Webcast");
        sb.append(str);
        ((HashSet) set).add(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static Class LIZ(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        Class<? extends ILiveMessage> cls = LiveMessageInject.INSTANCE.getExternalMessage().get(method);
        if (cls == null) {
            Class<? extends BaseLiveMessage> messageClass = LiveMessage.getMessageClass(method);
            if (messageClass == null) {
                Class<? extends IBaseLiveMessage> cls2 = ExternalMessageInject.LIZIZ().LIZ.get(method);
                if (cls2 == null) {
                    if (TextUtils.equals(method, "WebcastGameCPBaseMessage") || TextUtils.equals(method, "WebcastGameCPAnchorPromoteInfoMessage") || TextUtils.equals(method, "WebcastGameCPUserRoomMetaMessage")) {
                        return ExternalMessageInject.LIZIZ().LIZ.get(method);
                    }
                    return cls2;
                }
                return cls2;
            }
            return messageClass;
        }
        return cls;
    }

    @JvmStatic
    public static boolean LIZJ(IMessage iMessage, String method) {
        boolean z;
        Intrinsics.checkNotNullParameter(method, "method");
        if (iMessage != null && iMessage.getIntType() == ExternalMessageType.LYNX_DYNAMIC_MESSAGE.getMin()) {
            z = true;
        } else {
            z = false;
        }
        if (((HashSet) C1620750sAY.c).contains(method) || z) {
            return true;
        }
        return false;
    }
}
