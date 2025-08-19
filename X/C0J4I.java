package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0J4I, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J4I {
    public C0J4X LIZ;
    public C490180J4b LIZIZ;
    public final BdpAppContext LIZJ;
    public volatile boolean LIZLLL;
    public boolean LJ = true;

    public C0J4I(BdpAppContext bdpAppContext) {
        this.LIZJ = bdpAppContext;
    }

    public final void LIZ(ImageView imageView) throws Resources.NotFoundException {
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (imageView != null && !Boolean.TRUE.equals(imageView.getTag(R.layout.__res_0x7f0d257c))) {
            if (!((MiniGameLiveCastService) this.LIZJ.getService(MiniGameLiveCastService.class)).isLiveAnchor() && !((MiniAppStatusService) this.LIZJ.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
                C0J4H setting = ((MGDataManager) this.LIZJ.getService(MGDataManager.class)).getSetting();
                BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
                AbsBdpTitleBar absGameTitleBar = ((BdpTitleBarService) this.LIZJ.getService(BdpTitleBarService.class)).getAbsGameTitleBar();
                if (absGameTitleBar != null) {
                    z = !absGameTitleBar.isLightBackground();
                } else {
                    z = false;
                }
                if (bdpAwemeService != null && bdpAwemeService.useMiniGameNewIcon()) {
                    if (z) {
                        str4 = setting.LJIIL;
                    } else {
                        str4 = setting.LJIIJJI;
                    }
                    setting.LJIIIZ = str4;
                    if (z) {
                        str5 = setting.LJ;
                    } else {
                        str5 = setting.LIZLLL;
                    }
                    setting.LJFF = str5;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("useMiniGameNewIcon game_center_url is: ");
                    sb.append(setting.LJIIIZ);
                    BdpLogger.d("_MG_B.Helper", StringBuilderCache.release(sb));
                } else {
                    if (z) {
                        str = setting.LJIIJ;
                    } else {
                        str = setting.LJIIIZ;
                    }
                    setting.LJIIIZ = str;
                    if (z) {
                        str2 = setting.LJ;
                    } else {
                        str2 = setting.LIZLLL;
                    }
                    setting.LJFF = str2;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("trySetupFixedView-entity.defButtonImg: ");
                sb2.append(setting.LJFF);
                BdpLogger.d("_MG_B.Helper", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("trySetupFixedView-entity.boxIcon: ");
                sb3.append(setting.LJIIIZ);
                BdpLogger.d("_MG_B.Helper", StringBuilderCache.release(sb3));
                if (TextUtils.isEmpty(setting.LJIIIZ)) {
                    str3 = setting.LJFF;
                } else {
                    str3 = setting.LJIIIZ;
                }
                if (TextUtils.isEmpty(str3)) {
                    BdpLogger.e("_MG_B.Helper", "settings.boxIcon is empty！！！please check bdp_more_game_center in settings");
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("url: ");
                sb4.append(str3);
                BdpLogger.d("_MG_B.Helper", StringBuilderCache.release(sb4));
                LIZIZ(str3, imageView, new C0J4F(this, imageView, setting));
                return;
            }
            imageView.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0J4F] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback] */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.0J4J] */
    public final void LIZIZ(final String str, final ImageView imageView, C0J4F c0j4f) throws Resources.NotFoundException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadImage2View, url : ");
        sb.append(str);
        BdpLogger.d("_MG_B.Helper", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (imageView == null) {
            imageView = new ImageView(this.LIZJ.getService(MoreGameManager.class).getAppContext().getApplicationContext());
        }
        if (c0j4f == 0) {
            c0j4f = new BdpBitmapLoadCallback() { // from class: X.0J4J
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onSuccess() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preload image: ");
                    sb2.append(str);
                    sb2.append(" succeed.");
                    sb2.append(imageView.hashCode());
                    AppBrandLogger.i("_MG_B.Helper", StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onFail(Exception exc) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preload image: ");
                    sb2.append(str);
                    sb2.append(" failed.");
                    sb2.append(imageView.hashCode());
                    AppBrandLogger.w("_MG_B.Helper", StringBuilderCache.release(sb2));
                }
            };
        }
        int dimensionPixelSize = imageView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070780);
        ?? r2 = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
        Context context = imageView.getContext();
        ?? bdpLoadImageOptions = new BdpLoadImageOptions(str);
        bdpLoadImageOptions.resize(dimensionPixelSize, dimensionPixelSize);
        bdpLoadImageOptions.bitmapLoadCallback(c0j4f);
        bdpLoadImageOptions.into(imageView);
        r2.loadImage(context, bdpLoadImageOptions);
    }
}
