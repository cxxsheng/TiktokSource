package X;

import com.bytedance.android.live.base.model.message.ITrayEffectMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.common.CommonTrayPSTopView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rZU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597770rZU implements InterfaceC1597720rZP, OnMessageListener {
    public Disposable a;
    public InterfaceC1597590rZC b;
    public final Map<String, C1597780rZV> c = new HashMap();
    public final String d = "CommonTrayViewManager";

    @Override // X.InterfaceC1597720rZP
    public final String getId() {
        return this.d;
    }

    @Override // X.InterfaceC1597720rZP
    public final void onUnload() {
        ALogger.i("CommonTrayViewManager", "onUnload");
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = null;
        this.b = null;
    }

    @Override // X.InterfaceC1597720rZP
    public final void LIZIZ(InterfaceC1597590rZC container) {
        Disposable disposableLIZJ;
        Intrinsics.checkNotNullParameter(container, "container");
        ALogger.i("CommonTrayViewManager", "onLoad");
        this.b = container;
        IMessageManager iMessageManagerLIZIZ = C1576400r11.LIZIZ(container.getDataCenter());
        if (iMessageManagerLIZIZ != null) {
            disposableLIZJ = C1576400r11.LIZJ(iMessageManagerLIZIZ, "WebcastTrayEffectMessage", this);
        } else {
            disposableLIZJ = null;
        }
        this.a = disposableLIZJ;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        boolean z;
        if ((iMessage instanceof ITrayEffectMessage) && C1414510mnu.LIZ.getValue().booleanValue()) {
            ITrayEffectMessage iTrayEffectMessage = (ITrayEffectMessage) iMessage;
            String scene = iTrayEffectMessage.getScene();
            int i = 0;
            if (scene != null && scene.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scene is null or empty. msgId=");
                sb.append(iTrayEffectMessage.getMessageId());
                ALogger.e("CommonTrayViewManager", StringBuilderCache.release(sb));
                return;
            }
            if (iTrayEffectMessage.getContent() == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("content is null. msgId=");
                sb2.append(iTrayEffectMessage.getMessageId());
                ALogger.e("CommonTrayViewManager", StringBuilderCache.release(sb2));
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onMessage. id=");
            sb3.append(iTrayEffectMessage.getMessageId());
            sb3.append(" scene=");
            sb3.append(iTrayEffectMessage.getScene());
            sb3.append(" subScene=");
            sb3.append(iTrayEffectMessage.getSubScene());
            sb3.append(" pri=");
            ITrayEffectMessage.PriorityConfig priorityConfig = iTrayEffectMessage.getPriorityConfig();
            if (priorityConfig != null) {
                i = priorityConfig.priority;
            }
            sb3.append(i);
            ALogger.i("CommonTrayViewManager", StringBuilderCache.release(sb3));
            C1597780rZV c1597780rZV = (C1597780rZV) ((HashMap) this.c).get(scene);
            if (c1597780rZV == null) {
                c1597780rZV = new C1597780rZV();
                ((HashMap) this.c).put(scene, c1597780rZV);
            }
            CommonTrayPSTopView commonTrayPSTopView = new CommonTrayPSTopView(String.valueOf(iTrayEffectMessage.getMessageId()), iTrayEffectMessage, c1597780rZV);
            InterfaceC1597590rZC interfaceC1597590rZC = this.b;
            if (interfaceC1597590rZC != null) {
                interfaceC1597590rZC.LIZIZ(commonTrayPSTopView);
            }
        }
    }
}
