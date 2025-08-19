package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.lynx.lynx_adapter.annotation.LynxPropWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS620S0200000_44;
import org.json.JSONException;

/* renamed from: X.19Pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21576119Pg extends AbstractC1533550ptu<C05X7> {
    public String LJFF;
    public long LJI;
    public int LJII;
    public C05X7 LJIIIIZZ;
    public final C1572290quO LJIIIZ;

    public C21576119Pg(C1572290quO c1572290quO) {
        super(c1572290quO);
        this.LJIIIZ = c1572290quO;
        this.LJFF = "";
    }

    @LynxPropWrapper(name = "schema")
    public final void openSchema(String str) throws JSONException {
        this.LJFF = str;
        this.LJI = System.currentTimeMillis();
        BdpLogger.i("OneCardLynxView", "lynx openSchema", str);
        final C05X7 c05x7 = this.LJIIIIZZ;
        if (c05x7 == null) {
            BdpLogger.logOrThrow("OneCardLynxView", new RuntimeException("container == null"));
            return;
        }
        C19HS.LIZJ("oc_schema_open_start", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("schema", str)));
        try {
            BdpStartUpParam bdpStartUpParam = new BdpStartUpParam();
            bdpStartUpParam.setAppContainer(new BdpAppContainer(c05x7));
            bdpStartUpParam.setAssignedTechType(11);
            ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).open(str, bdpStartUpParam, new AbstractC2229591C8c() { // from class: X.19Ph
                @Override // X.AbstractC2229591C8c
                public final void LIZ() {
                    BdpLogger.w("OneCardLynxView", "onFirstScreen");
                    c05x7.LIZ();
                }

                @Override // X.AbstractC2229591C8c
                public final void LIZIZ() {
                    BdpLogger.i("OneCardLynxView", "onPageUpdate");
                    c05x7.LIZ();
                }

                @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                public final void onLaunchFinish(int i, String str2, Bundle bundle) {
                    BdpLogger.i("OneCardLynxView", "onLaunchFinish", Integer.valueOf(i), str2);
                }
            });
            BdpLogger.w("OneCardLynxView", "lynx bdp.open");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.one1.ly.OneCardLynxView", "openByBdp", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.w("OneCardLynxView", "lynx bdp.open fail");
        }
    }

    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
    public final View createView(Context context, Object obj) throws JSONException {
        BdpLogger.d("OneCardLynxView", "lynx createView", obj);
        C19HS.LIZJ("oc_rn_createview", new LinkedHashMap());
        C05X7 c05x7 = new C05X7(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c05x7, new ViewGroup.LayoutParams(-2, -2));
        c05x7.setTask(new ALambdaS620S0200000_44(this, context, 2));
        this.LJIIIIZZ = c05x7;
        return c05x7;
    }
}
