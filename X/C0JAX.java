package X;

import android.app.Activity;
import android.content.Context;
import com.byted.mgl.merge.service.api.collect.BdpGameCollectService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.minigame.merge.miniapp.favorite.FavoriteUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0JAX, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JAX implements InterfaceC487020Iwb {
    public final /* synthetic */ Context LIZ;
    public final /* synthetic */ Activity LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ boolean LIZLLL;
    public final /* synthetic */ boolean LJ;
    public final /* synthetic */ FavoriteUtils LJFF;

    @Override // X.InterfaceC487020Iwb
    public final void onLoginUnSupport() {
    }

    @Override // X.InterfaceC487020Iwb
    public final void onLoginWhenBackground() {
    }

    @Override // X.InterfaceC487020Iwb
    public final void onTriggerHostClientLogin(String str) {
    }

    @Override // X.InterfaceC487020Iwb
    public final void onLoginSuccess(BdpUserInfo bdpUserInfo) {
        AppBrandLogger.d("FavoriteUtils", "onLoginSuccess");
        C0J9U.LJFF(new Runnable() { // from class: X.0JAa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0JAX c0jax = this.a;
                c0jax.LJFF.doClickFavoriteAction(c0jax.LIZIZ, c0jax.LIZJ, c0jax.LIZLLL, c0jax.LJ);
            }
        }, ThreadPools.longIO(), true);
    }

    @Override // X.InterfaceC487020Iwb
    public final void onLoginFail(String str) {
        AppBrandLogger.d("FavoriteUtils", "onLoginFail");
        if (!this.LJFF.isCollected()) {
            ((BasicUiService) this.LJFF.getAppContext().getService(BasicUiService.class)).showToast(((BdpGameCollectService) BdpManager.getInst().getService(BdpGameCollectService.class)).getBdpCollectShowInfo(this.LIZ, this.LJFF.getAppContext().getAppInfo().isGame()).getLoginHintText(), 0L);
        }
        this.LJFF.mFavoriteRequester.LIZIZ().start(null);
    }

    public C0JAX(FavoriteUtils favoriteUtils, Context context, Activity activity, String str, boolean z, boolean z2) {
        this.LJFF = favoriteUtils;
        this.LIZ = context;
        this.LIZIZ = activity;
        this.LIZJ = str;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
