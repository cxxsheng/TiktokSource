package X;

import android.os.Handler;
import android.os.Message;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.client.intelligence.IClientIntelligenceService;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;

/* renamed from: X.0Hem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450490Hem implements Handler.Callback {
    public final C448210Hb6 a = ((C450450Hei) C450450Hei.LIZ()).LJ().LJIILL();
    public final IClientIntelligenceService b = PushServiceManager.get().getPushExternalService().getClientIntelligenceService();
    public int c;
    public final WeakHandler d;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public C450490Hem() {
        C440770HAa c440770HAaLIZJ = C440770HAa.LIZJ();
        c440770HAaLIZJ.LIZ(this);
        this.d = c440770HAaLIZJ.a;
    }

    public final boolean LIZ(Message message) {
        if (message.what != 2091561) {
            return false;
        }
        if (this.b.curIsHighCtr()) {
            C450470Hek.LIZIZ("ClientIntelligenceLocalPushServiceImpl", "start request local push because cur is High Ctr");
            ((C450450Hei) C450450Hei.LIZ()).LIZLLL().LIZJ();
            this.c = 0;
            return true;
        }
        int i = this.c;
        if (i > this.a.b) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed request local push with client intelligence because mHasTryCheckClientStatusTimes is to max:mHasTryCheckClientStatusTimes is ");
            sb.append(this.c);
            sb.append(" maxTryPullTimes is ");
            sb.append(this.a.b);
            sb.append(" request local push now");
            C450470Hek.LIZIZ("ClientIntelligenceLocalPushServiceImpl", StringBuilderCache.release(sb));
            ((C450450Hei) C450450Hei.LIZ()).LIZLLL().LIZJ();
            this.c = 0;
            return true;
        }
        this.c = i + 1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("not allow request local push because cur is not High Ctr and mHasTryCheckClientStatusTimes is not to maxTryPullTimes, check client status after ");
        sb2.append(this.a.c);
        sb2.append(" mill");
        C450470Hek.LIZIZ("ClientIntelligenceLocalPushServiceImpl", StringBuilderCache.release(sb2));
        QmiHandler.removeMessages2(this.d, 2091561);
        this.d.sendEmptyMessageDelayed(2091561, this.a.c);
        return true;
    }
}
