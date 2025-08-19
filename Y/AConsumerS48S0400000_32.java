package Y;

import X.C1615950s2o;
import X.C1615970s2q;
import X.InterfaceC1607800rpf;
import X.ViewOnClickListenerC1575330qzI;
import com.bytedance.android.live.browser.jsbridge.base.GetMessageBoardDataResultModel;
import com.bytedance.android.live.profit.vip.IEmoji;
import com.bytedance.android.livesdk.event.ISendCommentEvent;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.interact.RefreshVSMessageBoardDataEvent;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes27.dex */
public class AConsumerS48S0400000_32 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS48S0400000_32 aConsumerS48S0400000_32, Object obj) {
        C1615950s2o c1615950s2o = (C1615950s2o) aConsumerS48S0400000_32.l0;
        GetMessageBoardDataResultModel getMessageBoardDataResultModel = (GetMessageBoardDataResultModel) aConsumerS48S0400000_32.l1;
        InterfaceC1607800rpf interfaceC1607800rpf = (InterfaceC1607800rpf) aConsumerS48S0400000_32.l2;
        List<String> list = c1615950s2o.a;
        ((C1615970s2q) aConsumerS48S0400000_32.l3).getClass();
        C1615950s2o.LJIIIIZZ(getMessageBoardDataResultModel, interfaceC1607800rpf, list);
        RxBus.LIZJ().LIZ(new RefreshVSMessageBoardDataEvent());
    }

    public static final void accept$1(AConsumerS48S0400000_32 aConsumerS48S0400000_32, Object obj) {
        ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI = (ViewOnClickListenerC1575330qzI) aConsumerS48S0400000_32.l0;
        Long l = (Long) aConsumerS48S0400000_32.l1;
        IEmoji iEmoji = (IEmoji) aConsumerS48S0400000_32.l2;
        CommentFlowContext commentFlowContext = (CommentFlowContext) aConsumerS48S0400000_32.l3;
        viewOnClickListenerC1575330qzI.getClass();
        if (((Boolean) obj).booleanValue()) {
            viewOnClickListenerC1575330qzI.bi(l.longValue(), (int) iEmoji.getEmojiScaleType(), iEmoji.isNew(), ISendCommentEvent.Sender.CommentWidget, new HashMap(), commentFlowContext, new HashMap());
        }
    }

    public AConsumerS48S0400000_32(ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI, Long l, IEmoji iEmoji, CommentFlowContext commentFlowContext, int i) {
        this.$t = i;
        this.l0 = viewOnClickListenerC1575330qzI;
        this.l1 = l;
        this.l2 = iEmoji;
        this.l3 = commentFlowContext;
    }

    public AConsumerS48S0400000_32(C1615950s2o c1615950s2o, GetMessageBoardDataResultModel getMessageBoardDataResultModel, InterfaceC1607800rpf interfaceC1607800rpf, long j, C1615970s2q c1615970s2q, int i) {
        this.$t = i;
        this.l0 = c1615950s2o;
        this.l1 = getMessageBoardDataResultModel;
        this.l2 = interfaceC1607800rpf;
        this.l3 = c1615970s2q;
    }
}
