package Y;

import X.InterfaceC1777650wFc;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.service.developmode.DevelopModeIpcProvider;
import com.ss.android.vesdk.VEImage;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ARunnableS9S0210000_35 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS9S0210000_35 aRunnableS9S0210000_35) {
        DevelopModeIpcProvider developModeIpcProvider = (DevelopModeIpcProvider) aRunnableS9S0210000_35.l0;
        final boolean z = aRunnableS9S0210000_35.z2;
        final BdpDevelopModeService.OnGetAppListListener onGetAppListListener = (BdpDevelopModeService.OnGetAppListListener) aRunnableS9S0210000_35.l1;
        developModeIpcProvider.getDevelopAppList(z, new IpcBaseCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.developmode.b
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public final void onResponse(int i, String str, Object obj) {
                boolean z2 = z;
                BdpDevelopModeService.OnGetAppListListener onGetAppListListener2 = onGetAppListListener;
                String str2 = (String) obj;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ipc get develop app list, useCache:");
                sb.append(z2);
                BdpLogger.i("BdpDevelopModeServiceImpl", StringBuilderCache.release(sb), ", statusCode:", Integer.valueOf(i), ", message:", str, "result:", str2);
                if (i == 100) {
                    if (str2 == null) {
                        onGetAppListListener2.onResult(new ArrayList());
                        return;
                    } else {
                        onGetAppListListener2.onResult(Arrays.asList(str2.split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
                        return;
                    }
                }
                onGetAppListListener2.onResult(new ArrayList());
            }
        });
    }

    public static final void run$1(ARunnableS9S0210000_35 aRunnableS9S0210000_35) {
        VEImage this$0 = (VEImage) aRunnableS9S0210000_35.l0;
        boolean z = aRunnableS9S0210000_35.z2;
        InterfaceC1777650wFc interfaceC1777650wFc = (InterfaceC1777650wFc) aRunnableS9S0210000_35.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TEImageInterface tEImageInterface = this$0.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.renderLayerQueue(z);
        }
        if (interfaceC1777650wFc != null) {
            interfaceC1777650wFc.LIZ();
        }
    }

    public ARunnableS9S0210000_35(Object obj, boolean z, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z2 = z;
        this.l1 = obj2;
    }
}
