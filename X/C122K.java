package X;

import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.122K, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C122K {
    public static void onPlayEvent(InterfaceC197468127r interfaceC197468127r, IXPlayApiForLive.PlayerEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlayEvent(interfaceC197468127r, event);
    }

    public static void onCommonBizEvent(InterfaceC197468127r interfaceC197468127r, int i, Map<String, String> map) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onCommonBizEvent(interfaceC197468127r, i, map);
    }
}
