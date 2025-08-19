package Y;

import X.C12WB;
import X.C12WV;
import X.C19759612Cp;
import X.C19807512Va;
import X.C19808512Vk;
import X.C19809712Vw;
import X.C19810012Vz;
import X.C1EWE;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bdlynx.view.BDLynxView;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class ARunnableS170S0200000_39 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$3(ARunnableS170S0200000_39 aRunnableS170S0200000_39) {
        BDLynxView this$0 = (BDLynxView) aRunnableS170S0200000_39.l0;
        TemplateData templateData = (TemplateData) aRunnableS170S0200000_39.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(templateData, "$templateData");
        this$0.getLynxView().updateData(templateData);
    }

    public static final void run$4(ARunnableS170S0200000_39 aRunnableS170S0200000_39) {
        C19808512Vk this$0 = (C19808512Vk) aRunnableS170S0200000_39.l0;
        C12WB chain = (C12WB) aRunnableS170S0200000_39.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(chain, "$chain");
        this$0.getClass();
        C19808512Vk.LIZ(chain);
    }

    public static final void run$0(ARunnableS170S0200000_39 aRunnableS170S0200000_39) {
        C19807512Va nativeAppLinkModel = (C19807512Va) aRunnableS170S0200000_39.l0;
        C12WV wechatLinkCallback = (C12WV) aRunnableS170S0200000_39.l1;
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "$nativeAppLinkModel");
        Intrinsics.checkNotNullParameter(wechatLinkCallback, "$wechatLinkCallback");
        if (C19810012Vz.LJI == 1 && System.currentTimeMillis() - C19810012Vz.LIZJ > 1000) {
            C19809712Vw.LIZJ(nativeAppLinkModel, 4, wechatLinkCallback);
        }
    }

    public static final void run$1(ARunnableS170S0200000_39 aRunnableS170S0200000_39) {
        C19807512Va nativeAppLinkModel = (C19807512Va) aRunnableS170S0200000_39.l0;
        C12WV wechatLinkCallback = (C12WV) aRunnableS170S0200000_39.l1;
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "$nativeAppLinkModel");
        Intrinsics.checkNotNullParameter(wechatLinkCallback, "$wechatLinkCallback");
        if (C19810012Vz.LJI == 1) {
            if (System.currentTimeMillis() - C19810012Vz.LIZJ <= 1000) {
                C19809712Vw.LIZLLL(nativeAppLinkModel, wechatLinkCallback);
                return;
            } else {
                C19809712Vw.LIZJ(nativeAppLinkModel, 3, wechatLinkCallback);
                return;
            }
        }
        C19809712Vw.LIZLLL(nativeAppLinkModel, wechatLinkCallback);
    }

    public static final void run$2(ARunnableS170S0200000_39 aRunnableS170S0200000_39) {
        boolean zIsNotLoginOrNotRealName;
        C19759612Cp c19759612Cp = (C19759612Cp) aRunnableS170S0200000_39.l0;
        IXPlayApiForLive.PlayerListener playerListener = (IXPlayApiForLive.PlayerListener) aRunnableS170S0200000_39.l1;
        c19759612Cp.getClass();
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.XplayApiImpl", "isNotLoginOrNotRealName", "java/lang/Throwable", ProfileManager.VERSION);
            C1EWE.LIZLLL("XplayApiImpl", "fun isNotLoginOrNotRealName error", th);
        }
        if (c19759612Cp.LIZIZ != null) {
            zIsNotLoginOrNotRealName = c19759612Cp.LIZIZ.isNotLoginOrNotRealName();
        } else {
            zIsNotLoginOrNotRealName = true;
        }
        C1EWE.LIZIZ(4, "XplayApiImpl", "fun isNotLoginOrNotRealName result " + zIsNotLoginOrNotRealName);
        boolean z = true ^ zIsNotLoginOrNotRealName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkLoginStatus result = ");
        sb.append(z);
        C1EWE.LIZIZ(4, "XplayApiImpl", StringBuilderCache.release(sb));
        if (z) {
            playerListener.onLogin();
        }
        if (c19759612Cp.LJII != null) {
            ThreadUtils.LIZ(c19759612Cp.LJII);
        }
        c19759612Cp.LJII = null;
    }

    public ARunnableS170S0200000_39(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
