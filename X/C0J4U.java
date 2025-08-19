package X;

import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0J4U, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J4U implements BdpShowModalCallback {
    public final /* synthetic */ MetaInfo LIZ;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ C492590JDi LIZJ;
    public final /* synthetic */ C0J4L LIZLLL;

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
    public final /* synthetic */ void onConfirmClickWithContent(String str) {
        BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
    public final /* synthetic */ void onShow() {
        BdpShowModalCallback.CC.$default$onShow(this);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
    public final void onCancelClick() {
        LIZ(false);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
    public final void onConfirmClick() {
        LIZ(true);
    }

    public final void LIZ(boolean z) {
        BdpAppContext bdpAppContext = this.LIZLLL.LIZJ;
        String str = this.LIZ.appId;
        boolean z2 = this.LIZIZ;
        int i = C482310Ip0.LIZIZ;
        C0J9U.LJFF(new RunnableC482400Ip9(bdpAppContext, str, false, z, z2), ThreadPools.backGround(), true);
        if (!z) {
            C492590JDi c492590JDi = this.LIZJ;
            if (c492590JDi != null) {
                c492590JDi.LIZ(2, "user denied", this.LIZLLL.LIZLLL);
            }
            AppBrandLogger.d("_MG_D.Helper", "jump2Game: confirm dialog cancel");
            return;
        }
        C0J9U.LIZJ(new Runnable() { // from class: X.0J4g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0J4U c0j4u = this.a;
                c0j4u.LIZLLL.LIZJ(c0j4u.LIZ, c0j4u.LIZJ);
            }
        }, 200L);
        AppBrandLogger.d("_MG_D.Helper", "jump2Game: confirm dialog confirmed");
    }

    public C0J4U(C0J4L c0j4l, MetaInfo metaInfo, boolean z, C492590JDi c492590JDi) {
        this.LIZLLL = c0j4l;
        this.LIZ = metaInfo;
        this.LIZIZ = z;
        this.LIZJ = c492590JDi;
    }
}
