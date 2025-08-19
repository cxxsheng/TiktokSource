package X;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomDrawableConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.secrecy.ui.SecrecyUIHelper;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0JF1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JF1 {
    public final SecrecyUIHelper LIZ;
    public Animation LIZJ;
    public Animation LIZLLL;
    public Animation LJ;
    public final List<WeakReference<ImageView>> LIZIZ = new LinkedList();
    public C0JF5 LJFF = new C0JF5(this);
    public C0JF4 LJI = new C0JF4(this);

    public final Drawable LIZ(int i) {
        Drawable appMoreMenuDrawable;
        Drawable drawable;
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        if (MiniGamePermissions.RECORD_AUDIO.getPermissionId() == i) {
            return ResUtils.getDrawable(hostApplication, R.drawable.__res_0x7f084861);
        }
        Application hostApplication2 = HostAppInfoUtil.getHostApplication();
        if (MiniGamePermissions.LOCATION.getPermissionId() == i && (drawable = ResUtils.getDrawable(hostApplication2, R.drawable.__res_0x7f084860)) != null) {
            return drawable;
        }
        BdpCustomUiConfig hostCustomUiConfig = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getHostCustomUiConfig();
        if (hostCustomUiConfig != null) {
            boolean zIsGame = this.LIZ.getAppContext().getAppInfo().isGame();
            BdpCustomDrawableConfig bdpCustomDrawableConfig = hostCustomUiConfig.getBdpCustomDrawableConfig();
            if (zIsGame) {
                appMoreMenuDrawable = bdpCustomDrawableConfig.getGameMoreMenuDrawable();
            } else {
                appMoreMenuDrawable = bdpCustomDrawableConfig.getAppMoreMenuDrawable();
            }
            if (appMoreMenuDrawable != null) {
                return appMoreMenuDrawable;
            }
        }
        return ResUtils.getDrawable(hostApplication, R.drawable.__res_0x7f084874);
    }

    public final void LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateState: ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        int i2 = 0;
        AppBrandLogger.d("MenuBtnHelper", strRelease);
        while (i2 < ((LinkedList) this.LIZIZ).size()) {
            ImageView imageView = (ImageView) ((Reference) ((LinkedList) this.LIZIZ).get(i2)).get();
            if (imageView == null) {
                ((LinkedList) this.LIZIZ).remove(i2);
            } else {
                LIZJ(imageView, i);
                i2++;
            }
        }
    }

    public C0JF1(SecrecyUIHelper secrecyUIHelper) {
        this.LIZ = secrecyUIHelper;
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.4f);
        this.LIZJ = alphaAnimation;
        alphaAnimation.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
        this.LIZJ.setDuration(800L);
        this.LIZJ.setRepeatMode(2);
        this.LIZJ.setRepeatCount(1);
        this.LIZJ.setAnimationListener(this.LJFF);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.LIZLLL = alphaAnimation2;
        alphaAnimation2.setInterpolator(PathInterpolatorCompat.create(0.8f, 0.4f, 1.0f, 0.6f));
        this.LIZLLL.setDuration(800L);
        this.LIZLLL.setFillAfter(true);
        this.LIZLLL.setAnimationListener(this.LJI);
        AlphaAnimation alphaAnimation3 = new AlphaAnimation(0.0f, 1.0f);
        this.LJ = alphaAnimation3;
        alphaAnimation3.setInterpolator(PathInterpolatorCompat.create(0.2f, 0.6f, 0.0f, 0.4f));
        this.LJ.setDuration(800L);
        this.LJ.setFillAfter(true);
        this.LJ.setAnimationListener(this.LJFF);
    }

    public final void LIZJ(ImageView imageView, int i) {
        C0JF8 shownEntity = this.LIZ.getShownEntity();
        this.LIZJ.setAnimationListener(null);
        this.LIZLLL.setAnimationListener(null);
        this.LJ.setAnimationListener(null);
        imageView.clearAnimation();
        this.LIZJ.setAnimationListener(this.LJFF);
        this.LJ.setAnimationListener(this.LJFF);
        this.LIZLLL.setAnimationListener(this.LJI);
        if (shownEntity == null) {
            imageView.setImageDrawable(LIZ(-1));
            return;
        }
        imageView.setImageDrawable(LIZ(shownEntity.LIZ));
        if (2 == i) {
            imageView.startAnimation(this.LJ);
            return;
        }
        if (1 == i) {
            imageView.startAnimation(this.LIZJ);
            return;
        }
        SecrecyUIHelper secrecyUIHelper = this.LIZ;
        if (((LinkedList) secrecyUIHelper.c).size() == 1 && !(true ^ Objects.equals(secrecyUIHelper.d, ((LinkedList) secrecyUIHelper.c).get(0)))) {
            imageView.startAnimation(this.LIZJ);
        } else {
            imageView.startAnimation(this.LIZLLL);
        }
    }
}
