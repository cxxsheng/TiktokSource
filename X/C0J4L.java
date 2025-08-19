package X;

import android.app.Dialog;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICertainCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.minigame.merge.miniapp.game.more.common.MGUtil;
import com.minigame.merge.miniapp.game.more.v1.ui.MGListDialog;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: X.0J4L, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J4L {
    public WeakReference<MGListDialog> LIZ;
    public WeakReference<Dialog> LIZIZ;
    public final BdpAppContext LIZJ;
    public String LIZLLL = "showMoreGamesModal";

    public C0J4L(BdpAppContext bdpAppContext) {
        this.LIZJ = bdpAppContext;
    }

    public final void LIZJ(MetaInfo metaInfo, C492590JDi c492590JDi) {
        if (MGUtil.getResFromMsg(C488540Iz3.LIZ(this.LIZJ, MGUtil.extractAppInfoData(this.LIZJ.getAppInfo()), MGUtil.extractMetaInfoData(metaInfo, SchemaInfo.VersionType.current), null, true, false))) {
            if (c492590JDi != null) {
                c492590JDi.LIZ(0, "success", this.LIZLLL);
            }
        } else {
            if (c492590JDi == null) {
                return;
            }
            c492590JDi.LIZ(1, "error appInfo", this.LIZLLL);
        }
    }

    public final void LIZIZ(FragmentActivity fragmentActivity, final C492590JDi c492590JDi) {
        Dialog dialog;
        MetaInfo boxMetaInfo = ((MGDataManager) this.LIZJ.getService(MGDataManager.class)).getBoxMetaInfo();
        if (boxMetaInfo != null) {
            LIZ(boxMetaInfo, true, c492590JDi);
            return;
        }
        WeakReference<Dialog> weakReference = this.LIZIZ;
        if (weakReference != null && (dialog = weakReference.get()) != null && dialog.isShowing()) {
            BdpLogger.w("_MG_D.Helper", "jump2GameCenter: isLoading.");
            return;
        }
        final Dialog loadingDialog = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getLoadingDialog(fragmentActivity, C496360JRv.LJIIJJI(R.string.__res_0x7f1158d9));
        if (loadingDialog != null) {
            loadingDialog.setCancelable(true);
            loadingDialog.setCanceledOnTouchOutside(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(loadingDialog);
            this.LIZIZ = new WeakReference<>(loadingDialog);
        }
        String str = ((MGDataManager) this.LIZJ.getService(MGDataManager.class)).getSetting().LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jump2GameCenter: gameCenterId=");
        sb.append(str);
        BdpLogger.d("_MG_D.Helper", StringBuilderCache.release(sb));
        Chain<MetaInfo> chainLIZJ = C472530IYe.LIZJ(str);
        chainLIZJ.runOnMain();
        chainLIZJ.onLifecycle(this.LIZJ);
        chainLIZJ.certain(new ICertainCall() { // from class: X.0J4a
            @Override // com.bytedance.bdp.appbase.chain.ICertainCall
            public final Object call(Object obj, Throwable th, Flow flow) {
                C0J4L c0j4l = this.LIZ;
                Dialog dialog2 = loadingDialog;
                C492590JDi c492590JDi2 = c492590JDi;
                MetaInfo metaInfo = (MetaInfo) obj;
                c0j4l.getClass();
                if (metaInfo != null) {
                    if (dialog2 != null) {
                        dialog2.dismiss();
                    }
                    c0j4l.LIZ(metaInfo, true, c492590JDi2);
                    return null;
                }
                String string = th.toString();
                if (c492590JDi2 != null) {
                    if (TextUtils.isEmpty(string)) {
                        string = "empty meta";
                    }
                    c492590JDi2.LIZ(1, string, c0j4l.LIZLLL);
                }
                if (dialog2 == null) {
                    return null;
                }
                dialog2.dismiss();
                return null;
            }
        }).start();
    }

    public final void LIZ(MetaInfo metaInfo, boolean z, C492590JDi c492590JDi) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jump2Game: [");
        sb.append(metaInfo.appId);
        sb.append(" / ");
        sb.append(metaInfo.appName);
        sb.append("]");
        AppBrandLogger.d("_MG_D.Helper", StringBuilderCache.release(sb));
        if (metaInfo.isWhite) {
            LIZJ(metaInfo, c492590JDi);
            BdpAppContext bdpAppContext = this.LIZJ;
            String str = metaInfo.appId;
            int i2 = C482310Ip0.LIZIZ;
            C0J9U.LJFF(new RunnableC482400Ip9(bdpAppContext, str, true, true, z), ThreadPools.backGround(), true);
            AppBrandLogger.d("_MG_D.Helper", "jump2Game: whitelist");
            return;
        }
        AppBrandLogger.d("_MG_D.Helper", "jump2Game: show confirm dialog");
        boolean z2 = metaInfo.isGame;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(String.format(C496360JRv.LJIIJJI(R.string.__res_0x7f1159cd), metaInfo.appName));
        if (z2) {
            i = R.string.__res_0x7f115a26;
        } else {
            i = R.string.__res_0x7f115a25;
        }
        sb2.append(C496360JRv.LJIIJJI(i));
        String strRelease = StringBuilderCache.release(sb2);
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.setParams(null);
        builder.setTitle("");
        builder.setContent(strRelease);
        builder.showCancel(true);
        builder.setCancelText(C496360JRv.LJIIJJI(R.string.__res_0x7f115a1c));
        builder.setCancelColor("");
        builder.setConfirmText(C496360JRv.LJIIJJI(R.string.__res_0x7f115958));
        builder.setConfirmColor("");
        ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).showModal(((MoreGameManager) this.LIZJ.getService(MoreGameManager.class)).getGameActivity(), builder.build(), new C0J4U(this, metaInfo, z, c492590JDi));
    }

    public final String LIZLLL(FragmentActivity fragmentActivity, boolean z, C492590JDi c492590JDi) {
        String str;
        MGListDialog mGListDialog;
        AppBrandLogger.d("_MG_D.Helper", "showListDialog.");
        C0J4H setting = ((MGDataManager) this.LIZJ.getService(MGDataManager.class)).getSetting();
        List<C0J18> configAppIdModels = ((MGDataManager) this.LIZJ.getService(MGDataManager.class)).getConfigAppIdModels();
        if (configAppIdModels.size() >= setting.LJJI && configAppIdModels.size() <= setting.LJJIFFI + setting.LJIJI.size()) {
            WeakReference<MGListDialog> weakReference = this.LIZ;
            if (weakReference != null && (mGListDialog = weakReference.get()) != null && mGListDialog.isShowing()) {
                AppBrandLogger.d("_MG_D.Helper", "showListDialog：already shown.");
                return MGUtil.mkMsg(false, "dialog was shown");
            }
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            if (!fragmentActivity.isFinishing() && supportFragmentManager != null && !supportFragmentManager.isStateSaved()) {
                if (z) {
                    str = "createMoreGamesButton";
                } else {
                    str = "showMoreGamesModal";
                }
                try {
                    MGListDialog mGListDialogNewInst = MGListDialog.newInst(this.LIZJ, this.LIZJ.getAppInfo().isLandScape(), str);
                    mGListDialogNewInst.setCallback(c492590JDi);
                    mGListDialogNewInst.show(fragmentActivity.getSupportFragmentManager(), "");
                    this.LIZ = new WeakReference<>(mGListDialogNewInst);
                    return MGUtil.mkMsg(true, "show dialog");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.mor.v1.mgd2", "slidi", "java/lang/Throwable", ProfileManager.VERSION);
                    AppBrandLogger.eWithThrowable("_MG_D.Helper", "showListDialog: exp", th);
                    return MGUtil.mkMsg(false, "show dialog exception");
                }
            }
            return MGUtil.mkMsg(false, "activity destroyed");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showListDialog: legal games not allowed: ");
        sb.append(configAppIdModels.size());
        AppBrandLogger.d("_MG_D.Helper", StringBuilderCache.release(sb));
        LIZIZ(fragmentActivity, c492590JDi);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("legal gameId just ");
        sb2.append(configAppIdModels.size());
        return MGUtil.mkMsg(false, StringBuilderCache.release(sb2));
    }
}
