package X;

import android.os.Message;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.core.utils.recorder.ErrorNo;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sfm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1640110sfm<T> implements InterfaceC1639660sf3<T>, WeakHandler.IHandler, InterfaceC1640260sg1 {
    public String a = "BaseMsgManager";
    public InterfaceC1640220sfx b;
    public final WeakHandler c;
    public final int d;
    public int e;
    public final InterfaceC1640190sfu<T> f;
    public boolean g;
    public String h;

    public abstract InterfaceC1640190sfu<T> LJFF();

    @Override // X.InterfaceC1640260sg1
    public final void LIZIZ() {
        LJIIIIZZ();
    }

    @Override // X.InterfaceC1639660sf3
    public final void LIZ() {
        QmiHandler.removeMessages2(this.c, this.d);
    }

    public final int LJI() {
        return this.f.size();
    }

    @Override // X.InterfaceC1639660sf3
    public final InterfaceC1639790sfG<T> iterator() {
        return this.f.iterator();
    }

    public final void LJIIJ() {
        LJIIJJI("turn true from release", true);
        this.f.clear();
        C1638910sdq.LIZ(this.a, "unregisterConsumer ");
        this.e = -1;
        this.b = null;
        QmiHandler.removeCallbacksAndMessages2(this.c, null);
    }

    public AbstractC1640110sfm() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "BaseMsgManager_<init>_mHandler");
        this.c = weakHandler;
        this.d = 2;
        this.e = -1;
        this.g = true;
        this.h = "";
        InterfaceC1640190sfu<T> interfaceC1640190sfuLJFF = LJFF();
        this.f = interfaceC1640190sfuLJFF;
        interfaceC1640190sfuLJFF.LIZ(this);
    }

    @Override // X.InterfaceC1639660sf3
    public T LIZJ() {
        if (!this.g) {
            String str = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MsgManager is disabled,pollNextMessage return null ");
            sb.append(this.h);
            C1638910sdq.LIZJ(str, StringBuilderCache.release(sb));
            return null;
        }
        return this.f.pollFirst();
    }

    public final void LJIIIIZZ() {
        if (!this.g) {
            String str = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyConsumeMessage MsgManager is disabled,reason:");
            sb.append(this.h);
            C1638910sdq.LIZJ(str, StringBuilderCache.release(sb));
            return;
        }
        InterfaceC1640220sfx interfaceC1640220sfx = this.b;
        if (interfaceC1640220sfx != null) {
            interfaceC1640220sfx.tc();
        }
        if (this.b == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.a);
            sb2.append(' ');
            sb2.append(this);
            sb2.append(" ERROR!!! messageConsumer is null!!!!");
            String strRelease = StringBuilderCache.release(sb2);
            ErrorNo errorNo = ErrorNo.NO_CONSUMER;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.a);
            sb3.append(" consumer is null");
            C1640380sgD.LIZ("110", strRelease, GeckoXAdapter.INVALID_BUCKET_ID, new C1640400sgF(errorNo, StringBuilderCache.release(sb3)));
        }
    }

    @Override // X.InterfaceC1639660sf3
    public final boolean LIZLLL(NormalGiftMessage normalGiftMessage) {
        return this.f.LIZIZ(normalGiftMessage);
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        if (message != null) {
            numValueOf = Integer.valueOf(message.what);
        } else {
            numValueOf = null;
        }
        int i = this.d;
        if (numValueOf != null && numValueOf.intValue() == i) {
            LJII(message);
        }
    }

    public void LJII(Message message) {
        Object obj;
        Map map;
        Object obj2 = null;
        if (message != null) {
            obj = message.obj;
        } else {
            obj = null;
        }
        if ((obj instanceof Map) && (map = (Map) obj) != null) {
            obj2 = map.get("assetId");
        }
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Long");
        C1640740sgn.LIZJ(false, ((Long) obj2).longValue(), "", -114514, "consume_time_out", 0, "", "", MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), C1641370sho.LJ(), false, false);
        InterfaceC1640220sfx interfaceC1640220sfx = this.b;
        if (interfaceC1640220sfx != null) {
            interfaceC1640220sfx.jb(message);
        }
    }

    public final void LJIIIZ(InterfaceC1640220sfx consumer, int i) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerConsumer ");
        sb.append(consumer);
        sb.append(" type ");
        sb.append(i);
        C1638910sdq.LIZ(str, StringBuilderCache.release(sb));
        this.e = i;
        this.b = consumer;
    }

    public final void LJIIJJI(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.g = z;
        this.h = reason;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enable Changed:");
        sb.append(z);
        sb.append(" reason:");
        sb.append(reason);
        C1638910sdq.LIZJ(str, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1639660sf3
    public final void LJ(long j, long j2, String msgId) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        if (!this.g) {
            String str = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyConsumeMessageWhenTimeout MsgManager is disabled,reason:");
            sb.append(this.h);
            C1638910sdq.LIZJ(str, StringBuilderCache.release(sb));
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = this.d;
        messageObtain.arg1 = this.e;
        messageObtain.obj = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msgId", msgId), TuplesKt.to("assetId", Long.valueOf(j2)));
        LIZ();
        this.c.sendMessageDelayed(messageObtain, j);
    }
}
