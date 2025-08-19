package Y;

import X.C2212041Bb5;
import android.text.TextUtils;
import com.byted.cast.common.api.pin.IQRListener;
import com.byted.cast.common.bean.SinkInfoBean;
import com.byted.cast.common.source.IPlayerListener;
import com.byted.cast.common.source.ServiceInfo;
import com.oplus.channel.client.ClientProxy;
import com.oplus.channel.client.ClientProxy.e;
import com.oplus.channel.client.ClientProxy.g;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class ARunnableS46S1200000_47 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$3(ARunnableS46S1200000_47 aRunnableS46S1200000_47) {
        IPlayerListener iPlayerListener = (IPlayerListener) aRunnableS46S1200000_47.l1;
        ServiceInfo serviceInfo = (ServiceInfo) aRunnableS46S1200000_47.l2;
        String str = aRunnableS46S1200000_47.s0;
        if (iPlayerListener != null) {
            iPlayerListener.onDramaId(serviceInfo, str);
        }
    }

    public static final void run$0(ARunnableS46S1200000_47 aRunnableS46S1200000_47) {
        ClientProxy this$0 = (ClientProxy) aRunnableS46S1200000_47.l1;
        String resUri = aRunnableS46S1200000_47.s0;
        byte[] bArr = (byte[]) aRunnableS46S1200000_47.l2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(resUri, "$resUri");
        this$0.LIZJ(this$0.new g(resUri, bArr));
    }

    public static final void run$1(ARunnableS46S1200000_47 aRunnableS46S1200000_47) {
        ClientProxy this$0 = (ClientProxy) aRunnableS46S1200000_47.l1;
        String resUri = aRunnableS46S1200000_47.s0;
        byte[] bArr = (byte[]) aRunnableS46S1200000_47.l2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(resUri, "$resUri");
        this$0.LIZJ(this$0.new e(resUri, bArr));
    }

    public static final void run$2(ARunnableS46S1200000_47 aRunnableS46S1200000_47) {
        String str;
        C2212041Bb5 c2212041Bb5 = (C2212041Bb5) aRunnableS46S1200000_47.l1;
        String str2 = aRunnableS46S1200000_47.s0;
        SinkInfoBean sinkInfoBean = (SinkInfoBean) aRunnableS46S1200000_47.l2;
        IQRListener iQRListener = c2212041Bb5.LJJIJL;
        StringBuilder sb = new StringBuilder("net=");
        if (str2 != null) {
            str = "true";
        } else {
            str = "false";
        }
        sb.append(str);
        sb.append("&pcl=");
        sb.append(sinkInfoBean.getPrivate_channel());
        sb.append("&svn=");
        sb.append(sinkInfoBean.getSdk_version());
        sb.append("&");
        String protocols = sinkInfoBean.getProtocols();
        if (str2 == null) {
            sb.append("ip=");
            List<String> ip = sinkInfoBean.getIp();
            if (ip != null && !ip.isEmpty()) {
                for (int i = 0; i < ip.size(); i++) {
                    sb.append((Object) ip.get(i));
                    if (i != ip.size() - 1) {
                        sb.append(";");
                    }
                }
            }
            sb.append("&");
            if (!TextUtils.isEmpty(protocols)) {
                sb.append("protocols=");
                sb.append(protocols.replaceAll("BDCloud", ""));
                sb.append("&");
            }
            sb.append("port=");
            sb.append(sinkInfoBean.getPort());
            sb.append("&mpt=");
            sb.append(sinkInfoBean.getMirror_port());
        } else {
            sb.append("protocols=");
            sb.append(protocols);
            sb.append("&se=");
            sb.append(str2);
        }
        iQRListener.onQRReady(sb.toString());
    }

    public ARunnableS46S1200000_47(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
