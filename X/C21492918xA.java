package X;

import android.content.Context;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.AdData;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18xA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21492918xA extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.shouldShowAdComponent";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        C21505818zF c21505818zF;
        InterfaceC21493018xB interfaceC21493018xB;
        Context context;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        String packageName = null;
        if (mannorContextProviderFactory == null) {
            c21505818zF = null;
        } else {
            c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class);
        }
        MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
        if (mannorContextProviderFactory2 == null) {
            interfaceC21493018xB = null;
        } else {
            interfaceC21493018xB = (InterfaceC21493018xB) mannorContextProviderFactory2.LIZIZ(InterfaceC21493018xB.class);
        }
        if (interfaceC21493018xB != null) {
            iReturn.onSuccess(new JSONObject().put("value", interfaceC21493018xB.LIZ(C21502818yl.LJ(component, c21505818zF), params)));
            return;
        }
        C21505118z8.LIZ.LIZ();
        if (c21505818zF == null) {
            context = null;
        } else {
            context = c21505818zF.LIZ;
            AdData adData = c21505818zF.LIZIZ;
            if (adData != null) {
                packageName = adData.getPackageName();
            }
        }
        boolean z = true;
        if (context != null && packageName != null && packageName.length() != 0) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), packageName, ViewCompat.MEASURED_STATE_TOO_SMALL) != null) {
                    z = false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.man1.met.MannorShouldShowAdComponentMethod", "isins3app", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        iReturn.onSuccess(new JSONObject().put("value", z));
    }
}
