package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.OpenPlatformGameCardMesssage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465890o8m implements InterfaceC1466170o9E<C1465880o8l>, OnMessageListener {
    public IMessageManager a;
    public InterfaceC1466190o9G b;

    @Override // X.InterfaceC1466170o9E
    public final void release() {
        IMessageManager iMessageManagerLIZIZ = LIZIZ();
        if (iMessageManagerLIZIZ != null) {
            iMessageManagerLIZIZ.removeMessageListener(this);
        }
    }

    public final IMessageManager LIZIZ() {
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        DataCenter value;
        if (this.a == null) {
            IMessageManager iMessageManager = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1()) != null && (value = interfaceC1162704ZyYl1.getValue()) != null) {
                iMessageManager = (IMessageManager) value.get("data_message_manager", (String) null);
            }
            this.a = iMessageManager;
        }
        return this.a;
    }

    public C1465890o8m(IMessageManager iMessageManager) {
        this.a = iMessageManager;
    }

    @Override // X.InterfaceC1466170o9E
    public final void LIZ(InterfaceC1466190o9G queue) {
        IMessageManager iMessageManagerLIZIZ;
        Intrinsics.checkNotNullParameter(queue, "queue");
        this.b = queue;
        if (C1464530o6a.LIZ.getValue().LIZ() && (iMessageManagerLIZIZ = LIZIZ()) != null) {
            iMessageManagerLIZIZ.addMessageListener(MessageType.OPEN_PLATFORM_GAME_CARD_MESSAGE.getIntType(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        int i;
        String str;
        boolean z;
        String str2;
        boolean z2;
        List<String> urls;
        String str3;
        List<String> urls2;
        InterfaceC1162704Zy<C828130WTw> interfaceC1162704ZyLl1;
        C828130WTw value;
        if (iMessage instanceof OpenPlatformGameCardMesssage) {
            C09WE c09we = ((OpenPlatformGameCardMesssage) iMessage).a;
            C1929207aJ.w.getClass();
            C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
            if (c1929207aJLIZ != null && (interfaceC1162704ZyLl1 = c1929207aJLIZ.ll1()) != null && (value = interfaceC1162704ZyLl1.getValue()) != null) {
                i = value.LJIIJ;
            } else {
                i = 0;
            }
            if (c09we != null && (str = c09we.e) != null) {
                try {
                    C1465900o8n c1465900o8n = (C1465900o8n) GsonHelper.get().fromJson(str, C1465900o8n.class);
                    Integer num = c09we.b;
                    if (num != null && num.intValue() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageModel imageModel = c1465900o8n.LIZLLL().c;
                    String str4 = "";
                    if (imageModel == null || (urls2 = imageModel.getUrls()) == null || (str2 = urls2.get(0)) == null) {
                        str2 = "";
                    }
                    ImageModel imageModel2 = c1465900o8n.LIZLLL().b;
                    if (imageModel2 != null && (urls = imageModel2.getUrls()) != null && (str3 = urls.get(0)) != null) {
                        str4 = str3;
                    }
                    String strLJFF = c1465900o8n.LJFF();
                    String strLIZIZ = c1465900o8n.LIZIZ();
                    String strLIZ = c1465900o8n.LIZ();
                    String strLIZJ = c1465900o8n.LIZJ();
                    Long l = c09we.h;
                    Long l2 = c09we.c;
                    if (l2 != null && l2.longValue() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C828130WTw c828130WTw = new C828130WTw(z, str2, str4, "", strLJFF, strLIZIZ, strLIZ, strLIZJ, "", l, i, z2);
                    InterfaceC1466190o9G interfaceC1466190o9G = this.b;
                    if (interfaceC1466190o9G != null) {
                        interfaceC1466190o9G.LIZ(new C1465880o8l(c828130WTw));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.ope.mes.gam137", "ggacari", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    Result.m1865boximpl(objCreateFailure);
                }
            }
        }
    }
}
