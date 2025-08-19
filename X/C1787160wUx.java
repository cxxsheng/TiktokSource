package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wUx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787160wUx {
    public final Context LIZ;
    public final ComponentName LIZIZ;
    public ServiceConnectionC1787180wUz LIZJ;
    public final Set<String> LIZLLL;
    public final Map<String, C1787110wUs> LJ;
    public final TransmitHandler LJFF;
    public InterfaceC1787130wUu LJI;
    public final BinderC1787120wUt LJII;

    public final void LIZIZ() {
        ServiceConnectionC1787180wUz serviceConnectionC1787180wUz = this.LIZJ;
        if (serviceConnectionC1787180wUz != null) {
            Intrinsics.checkNotNull(serviceConnectionC1787180wUz);
            InterfaceC1787170wUy value = serviceConnectionC1787180wUz.a.getValue();
            if (value != null) {
                LIZ(value);
                return;
            }
            return;
        }
        Intent intent = new Intent("com.ss.android.ugc.cut_downloader.DOWNLOAD");
        intent.setComponent(this.LIZIZ);
        intent.setPackage(this.LIZ.getPackageName());
        List<ResolveInfo> listQueryIntentServices = this.LIZ.getPackageManager().queryIntentServices(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentServices, "context.packageManager.q…IntentServices(intent, 0)");
        if (listQueryIntentServices.size() > 0) {
            intent.setComponent(new ComponentName(listQueryIntentServices.get(0).serviceInfo.packageName, listQueryIntentServices.get(0).serviceInfo.name));
            ServiceConnectionC1787180wUz serviceConnectionC1787180wUz2 = new ServiceConnectionC1787180wUz(new MutableLiveData());
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.LIZ, intent, serviceConnectionC1787180wUz2, 1)) {
                this.LIZJ = serviceConnectionC1787180wUz2;
                serviceConnectionC1787180wUz2.a.observeForever(new Observer() { // from class: X.0wUw
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C1787160wUx this$0 = this.a;
                        InterfaceC1787170wUy interfaceC1787170wUy = (InterfaceC1787170wUy) obj;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        if (interfaceC1787170wUy != null) {
                            interfaceC1787170wUy.LJJIJIL(this$0.LJII);
                            this$0.LIZ(interfaceC1787170wUy);
                            return;
                        }
                        for (Map.Entry entry : ((LinkedHashMap) this$0.LJ).entrySet()) {
                            InterfaceC1787130wUu interfaceC1787130wUu = this$0.LJI;
                            if (interfaceC1787130wUu != null) {
                                interfaceC1787130wUu.onError((String) entry.getKey(), -10);
                            }
                        }
                        ((LinkedHashMap) this$0.LJ).clear();
                        for (String str : this$0.LIZLLL) {
                            InterfaceC1787130wUu interfaceC1787130wUu2 = this$0.LJI;
                            if (interfaceC1787130wUu2 != null) {
                                interfaceC1787130wUu2.onError(str, -11);
                            }
                        }
                        this$0.LIZLLL.clear();
                        this$0.LIZJ = null;
                    }
                });
                return;
            }
        }
        for (String str : this.LIZLLL) {
            InterfaceC1787130wUu interfaceC1787130wUu = this.LJI;
            if (interfaceC1787130wUu != null) {
                interfaceC1787130wUu.onError(str, -11);
            }
        }
        this.LIZLLL.clear();
    }

    public final void LIZ(InterfaceC1787170wUy interfaceC1787170wUy) {
        for (String str : this.LIZLLL) {
            this.LJ.put(str, new C1787110wUs());
            interfaceC1787170wUy.LJLJJL(str);
        }
        this.LIZLLL.clear();
    }

    public C1787160wUx(Context context, ComponentName componentName) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = componentName;
        this.LIZLLL = new LinkedHashSet();
        this.LJ = new LinkedHashMap();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Downloader_<init>_mainHandler");
        this.LJFF = transmitHandler;
        this.LJII = new BinderC1787120wUt(this);
    }
}
