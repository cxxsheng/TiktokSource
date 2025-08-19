package Y;

import X.C0H58;
import X.C1181120gjT;
import X.C1C6P;
import X.C2214651BfI;
import X.C2219051BmO;
import X.C2219071BmQ;
import X.InterfaceC2232331CIq;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.source.IPlayerListener;
import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.oplus.channel.client.ClientProxy;
import com.oplus.channel.client.ClientProxy.i;
import com.oplus.channel.client.ClientProxy.k;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.o.common.view.ViewGroupStub;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* loaded from: classes43.dex */
public class ARunnableS96S0300000_47 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS96S0300000_47 aRunnableS96S0300000_47) {
        ClientProxy this$0 = (ClientProxy) aRunnableS96S0300000_47.l0;
        C2214651BfI cmd = (C2214651BfI) aRunnableS96S0300000_47.l1;
        byte[] bArr = (byte[]) aRunnableS96S0300000_47.l2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(cmd, "$cmd");
        this$0.LIZJ(this$0.new k(cmd, bArr));
    }

    public static final void run$4(ARunnableS96S0300000_47 aRunnableS96S0300000_47) {
        IPlayerListener iPlayerListener = (IPlayerListener) aRunnableS96S0300000_47.l0;
        ServiceInfo serviceInfo = (ServiceInfo) aRunnableS96S0300000_47.l1;
        DramaBean[] dramaBeanArr = (DramaBean[]) aRunnableS96S0300000_47.l2;
        if (iPlayerListener != null) {
            iPlayerListener.onDramaList(serviceInfo, dramaBeanArr);
        }
    }

    public static final void run$0(ARunnableS96S0300000_47 aRunnableS96S0300000_47) {
        C2219051BmO c2219051BmO = (C2219051BmO) aRunnableS96S0300000_47.l0;
        C2219071BmQ c2219071BmQ = (C2219071BmQ) aRunnableS96S0300000_47.l1;
        byte[] bArr = (byte[]) aRunnableS96S0300000_47.l2;
        c2219051BmO.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onImageLoaded - async decodeImage：");
        sb.append(c2219071BmQ.LIZ);
        C1181120gjT.LIZ("PClassify", StringBuilderCache.release(sb));
        c2219051BmO.LIZIZ.LIZIZ(c2219071BmQ, bArr);
    }

    public static final void run$2(ARunnableS96S0300000_47 aRunnableS96S0300000_47) {
        ClientProxy this$0 = (ClientProxy) aRunnableS96S0300000_47.l0;
        C2214651BfI cmd = (C2214651BfI) aRunnableS96S0300000_47.l1;
        byte[] bArr = (byte[]) aRunnableS96S0300000_47.l2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(cmd, "$cmd");
        C0H58.LIZ(Intrinsics.stringPlus("processRequest: cmd=", cmd));
        this$0.LIZJ(this$0.new i(bArr));
    }

    public static final void run$3(ARunnableS96S0300000_47 aRunnableS96S0300000_47) {
        ViewGroupStub viewGroupStub = (ViewGroupStub) aRunnableS96S0300000_47.l0;
        ViewGroup viewGroup = (ViewGroup) aRunnableS96S0300000_47.l1;
        InterfaceC2232331CIq interfaceC2232331CIq = (InterfaceC2232331CIq) aRunnableS96S0300000_47.l2;
        viewGroupStub.getClass();
        try {
            QExecutor.INSTANCE.main().post(new ARunnableS42S0400000_47(viewGroupStub, viewGroupStub.LIZIZ(viewGroup), viewGroup, interfaceC2232331CIq, 2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.com.v.vie8", "lam72asy3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void run$5(ARunnableS96S0300000_47 aRunnableS96S0300000_47) {
        C1C6P c1c6p = (C1C6P) aRunnableS96S0300000_47.l0;
        SocketRequest.OperateTask.Callback callback = (SocketRequest.OperateTask.Callback) aRunnableS96S0300000_47.l1;
        SocketRequest.OperateTask.Send send = (SocketRequest.OperateTask.Send) aRunnableS96S0300000_47.l2;
        if (c1c6p.LIZLLL.get()) {
            callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.Closed);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Sending data for taskId: ");
        sb.append(c1c6p.LIZ);
        sb.append("  data=");
        sb.append(send.data);
        BdpLogger.d("SocketSender", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(send.data)) {
            c1c6p.LIZIZ.sendText(c1c6p.LIZ, send.data, callback);
            return;
        }
        byte[] bArr = send.byteData;
        if (bArr != null) {
            c1c6p.LIZIZ.sendArrayBuffer(c1c6p.LIZ, ByteString.of(ByteBuffer.wrap(bArr)), callback);
        } else {
            callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.ParamInvalid);
        }
    }

    public ARunnableS96S0300000_47(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }

    public ARunnableS96S0300000_47(C2219051BmO c2219051BmO, C2219071BmQ c2219071BmQ, String str, byte[] bArr, int i) {
        this.$t = i;
        this.l0 = c2219051BmO;
        this.l1 = c2219071BmQ;
        this.l2 = bArr;
    }
}
