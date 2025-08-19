package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.se.favorite.FavoriteUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.collect.BdpCollectService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.titlemenu.MenuDialog;
import com.tt.miniapp.titlemenu.MenuService;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;

/* renamed from: X.0JAR, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JAR implements InterfaceC487050Iwe {
    public final /* synthetic */ Context LIZ;
    public final /* synthetic */ Activity LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ boolean LIZLLL;
    public final /* synthetic */ boolean LJ;
    public final /* synthetic */ FavoriteUtils LJFF;

    @Override // X.InterfaceC487050Iwe
    public final void LIZJ() {
    }

    @Override // X.InterfaceC487050Iwe
    public final void onLoginUnSupport() {
    }

    @Override // X.InterfaceC487050Iwe
    public final void onLoginWhenBackground() {
    }

    @Override // X.InterfaceC487050Iwe
    public final void onLoginSuccess(BdpUserInfo bdpUserInfo) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("FavoriteUtils", "onLoginSuccess");
        }
        ThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0JAV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0JAR c0jar = this.a;
                c0jar.LJFF.doClickFavoriteAction(c0jar.LIZIZ, c0jar.LIZJ, c0jar.LIZLLL, c0jar.LJ);
            }
        }, ThreadPools.longIO());
    }

    @Override // X.InterfaceC487050Iwe
    public final void onLoginFail(String str) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("FavoriteUtils", "onLoginFail");
        }
        if (!this.LJFF.isCollected()) {
            this.LJFF.showFavoriteResultToast(((BdpCollectService) BdpManager.getInst().getService(BdpCollectService.class)).getBdpCollectShowInfo(this.LIZ, false).getLoginHintText(), null, null);
        }
        this.LJFF.mFavoriteRequester.requestGetCollectList().map(AFLambdaS424S0000000_11.get$arr$(71)).start(null);
        BdpPool.runOnMain(new Runnable() { // from class: X.0JAS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MenuDialog menuDialog = ((MenuService) this.a.LJFF.getAppContext().getService(MenuService.class)).getMenuDialog();
                if (menuDialog != null) {
                    menuDialog.setOpenSource(FavoriteService.Type.NoBubble);
                }
            }
        });
    }

    public C0JAR(FavoriteUtils favoriteUtils, Context context, Activity activity, String str, boolean z, boolean z2) {
        this.LJFF = favoriteUtils;
        this.LIZ = context;
        this.LIZIZ = activity;
        this.LIZJ = str;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
