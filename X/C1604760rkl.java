package X;

import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.common.utility.Lists;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0rkl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604760rkl implements WeakHandler.IHandler {
    public int a;
    public boolean b;
    public final WeakHandler c;
    public InterfaceC1604780rkn d;

    public C1604760rkl() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "ImageDownloader_<init>_mHandler");
        this.c = weakHandler;
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null) {
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        InterfaceC1604780rkn interfaceC1604780rkn = this.d;
                        if (interfaceC1604780rkn != null) {
                            interfaceC1604780rkn.LIZ();
                        }
                        this.b = true;
                        return;
                    }
                    return;
                }
                InterfaceC1604780rkn interfaceC1604780rkn2 = this.d;
                if (interfaceC1604780rkn2 != null) {
                    interfaceC1604780rkn2.LIZIZ();
                }
                this.b = false;
                return;
            }
            InterfaceC1604780rkn interfaceC1604780rkn3 = this.d;
            if (interfaceC1604780rkn3 != null && !this.b) {
                interfaceC1604780rkn3.LIZJ();
            }
            this.b = true;
        }
    }

    public final void LIZ(List<? extends IImageModel> list, InterfaceC1604780rkn interfaceC1604780rkn) {
        if (Lists.isEmpty(list)) {
            return;
        }
        this.d = interfaceC1604780rkn;
        this.a = 0;
        this.c.sendEmptyMessageDelayed(1, 5000L);
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IImageModel iImageModel = (IImageModel) it.next();
            if (!TextUtils.isEmpty(((InterfaceC1604770rkm) ServiceManager.getService(InterfaceC1604770rkm.class)).LJJL(iImageModel))) {
                int i = this.a + 1;
                this.a = i;
                if (i == arrayList.size()) {
                    QmiHandler.removeMessages2(this.c, 1);
                    this.c.sendEmptyMessage(2);
                }
            } else if (iImageModel != null && !Lists.isEmpty(iImageModel.getUrls()) && !TextUtils.isEmpty(iImageModel.getUrls().get(0))) {
                ((InterfaceC1604770rkm) ServiceManager.getService(InterfaceC1604770rkm.class)).LJJLIIIIJ(iImageModel.getUrls().get(0), new C1604790rko(this, list, iImageModel));
            }
        }
    }
}
