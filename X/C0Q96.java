package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.message.model.RadioGiftCommentMessage;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q96, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q96 implements OnMessageListener {
    public final DataCenter a;
    public InterfaceC317250COy b;
    public IMessageManager c;
    public long d = System.currentTimeMillis();
    public Long e;
    public boolean f;

    public C0Q96(DataCenter dataCenter) {
        this.a = dataCenter;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Boolean bool;
        if (iMessage instanceof RadioGiftCommentMessage) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[RadioMessageComponent] message.msgType:");
            RadioGiftCommentMessage radioGiftCommentMessage = (RadioGiftCommentMessage) iMessage;
            sb.append(radioGiftCommentMessage.a);
            ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
            Integer num = radioGiftCommentMessage.a;
            if (num != null && num.intValue() == 1) {
                C2486609i1 c2486609i1 = radioGiftCommentMessage.b;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[RadioMessageComponent] meta content:");
                Long lValueOf = null;
                if (c2486609i1 != null) {
                    bool = c2486609i1.a;
                } else {
                    bool = null;
                }
                sb2.append(bool);
                ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb2));
                if (c2486609i1 != null && Intrinsics.areEqual(c2486609i1.a, Boolean.TRUE)) {
                    this.d = System.currentTimeMillis();
                    this.f = true;
                    InterfaceC317250COy interfaceC317250COy = this.b;
                    if (interfaceC317250COy != null) {
                        interfaceC317250COy.onStart();
                    }
                } else {
                    InterfaceC317250COy interfaceC317250COy2 = this.b;
                    if (interfaceC317250COy2 != null) {
                        interfaceC317250COy2.onStop();
                    }
                    this.f = false;
                }
                if (c2486609i1 != null) {
                    lValueOf = Long.valueOf(c2486609i1.b);
                }
                this.e = lValueOf;
            }
        }
    }
}
