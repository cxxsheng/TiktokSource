package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.explore.ILiveExploreLynxFragmentCreator;
import com.bytedance.android.livesdkapi.explore.LiveExploreLynxCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.lynx.tasm.LynxView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oh8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487190oh8 implements ILiveExploreLynxFragmentCreator {
    public final boolean LIZ;
    public final LiveExploreLynxCallback LIZIZ;
    public HybridFragment LIZJ;

    @Override // com.bytedance.android.livesdkapi.explore.ILiveExploreLynxFragmentCreator
    public final Fragment createLiveWebFragment() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.livesdkapi.explore.ILiveExploreLynxFragmentCreator
    public final void callPauseLiveBridge() {
        HybridFragment hybridFragment = this.LIZJ;
        if (hybridFragment != null) {
            hybridFragment.sendJsEvent("webcast.discover.pause", new Object());
        }
    }

    @Override // com.bytedance.android.livesdkapi.explore.ILiveExploreLynxFragmentCreator
    public final void callPlayLiveBridge() {
        HybridFragment hybridFragment = this.LIZJ;
        if (hybridFragment != null) {
            hybridFragment.sendJsEvent("webcast.discover.play", new Object());
        }
    }

    @Override // com.bytedance.android.livesdkapi.explore.ILiveExploreLynxFragmentCreator
    public final void release() {
        HybridFragment hybridFragment = this.LIZJ;
        if (hybridFragment != null) {
            hybridFragment.release();
        }
        this.LIZJ = null;
    }

    @Override // com.bytedance.android.livesdkapi.explore.ILiveExploreLynxFragmentCreator
    public final boolean isTop() {
        HybridFragment hybridFragment = this.LIZJ;
        if (hybridFragment != null) {
            View hybridView = hybridFragment.getHybridView();
            if (hybridView instanceof LynxView) {
                if (((LynxView) hybridView).findViewByName("page-list") instanceof RecyclerView) {
                    return !r1.canScrollVertically(-1);
                }
            }
            if (hybridView == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(hybridView) != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.explore.ILiveExploreLynxFragmentCreator
    public final Fragment createLiveLynxFragment(Context context) {
        String str;
        String string;
        HybridFragment hybridFragment;
        if (this.LIZJ == null) {
            C1487220ohB c1487220ohB = new SSettingKey<C1487210ohA>() { // from class: X.0ohB
                {
                    new C1487210ohA();
                    new C1487210ohA();
                }
            };
            String strLIZIZ = c1487220ohB.getValue().LIZIZ();
            if (strLIZIZ.length() != 0) {
                Uri.Builder builderBuildUpon = Uri.parse(strLIZIZ).buildUpon();
                String str2 = "dark";
                if (this.LIZ) {
                    str = "dark";
                } else {
                    str = "dawn";
                }
                builderBuildUpon.appendQueryParameter("model", str);
                String string2 = builderBuildUpon.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                Uri.Builder builderBuildUpon2 = AnnieHelper.createLynxSchemeByUrl(string2).buildUpon();
                String strLIZ = c1487220ohB.getValue().LIZ();
                if (strLIZ.length() == 0) {
                    string = "";
                } else {
                    Uri.Builder builderBuildUpon3 = Uri.parse(strLIZ).buildUpon();
                    if (!this.LIZ) {
                        str2 = "dawn";
                    }
                    builderBuildUpon3.appendQueryParameter("model", str2);
                    string = builderBuildUpon3.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                Uri uriBuild = builderBuildUpon2.appendQueryParameter("fallback_url", string).appendQueryParameter("hide_nav_bar", ProfileManager.VERSION).build();
                if (uriBuild != null && context != null && (hybridFragment = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).getHybridFragment(context, uriBuild, new CommonLifecycle() { // from class: X.0oh9
                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadSuccess(View view) {
                        super.onLoadSuccess(view);
                        this.LIZ.LIZIZ.onRuntimeReady();
                    }
                })) != null) {
                    this.LIZJ = hybridFragment;
                }
            }
        }
        return this.LIZJ;
    }

    public C1487190oh8(boolean z, LiveExploreLynxCallback mLiveExploreLyncCallback) {
        Intrinsics.checkNotNullParameter(mLiveExploreLyncCallback, "mLiveExploreLyncCallback");
        this.LIZ = z;
        this.LIZIZ = mLiveExploreLyncCallback;
    }
}
