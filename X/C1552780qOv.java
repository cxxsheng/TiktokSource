package X;

import Y.ARunnableS163S0200000_31;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.IDisableSwipeHandler;
import com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback;
import com.bytedance.ies.android.rifle.loader.IRifleContainerFragmentHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.openadsdk.playable.PlayablePlugin;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.playable.BasePlayableRifle;
import com.ss.android.ugc.aweme.playable.PlayablePreRenderManager;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.xiaomi.push.BuildConfig;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;

/* renamed from: X.0qOv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552780qOv extends BasePlayableRifle implements InterfaceC1566460qkz, IDisableSwipeHandler, OnContainerCloseCallback {
    public static final /* synthetic */ int LJIL = 0;
    public final Activity LJIIL;
    public boolean LJIILIIL;
    public final C1552750qOs LJIILJJIL;
    public IRifleContainerViewHandler LJIILL;
    public Runnable LJIILLIIL;
    public Runnable LJIIZILJ;
    public InterfaceC1552830qP0 LJIJ;
    public boolean LJIJI;
    public final C1552820qOz LJIJJ;
    public final RunnableC1552800qOx LJIJJLI;

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IDisableSwipeHandler
    public final void disableSwipe() {
        Runnable runnable = this.LJIILLIIL;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback
    public final void onClosed() {
        Runnable runnable = this.LJIIZILJ;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // X.InterfaceC1566460qkz
    public final void release() throws JSONException {
        LJIIJJI();
        this.LJII = null;
    }

    @Override // X.InterfaceC1566460qkz
    public final void onHide() throws JSONException {
        this.LJIILIIL = false;
        LJIIIIZZ();
        if (!TiktokSkinHelper.isNightMode()) {
            StatusBarUtil.LJ(this.LJIIL, false);
        }
    }

    public final void LJIIJJI() throws JSONException {
        String aid;
        this.LJIILIIL = false;
        IRifleContainerViewHandler iRifleContainerViewHandler = this.LJIILL;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.release();
        }
        this.LJIILL = null;
        Lazy lazy = PlayablePreRenderManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release:  ");
        Aweme aweme = PlayablePreRenderManager.LIZJ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        PlayablePreRenderManager.LIZIZ = null;
        PlayablePreRenderManager.LIZJ = null;
        C1552820qOz monitorModel = this.LJIJJ;
        Intrinsics.checkNotNullParameter(monitorModel, "monitorModel");
        monitorModel.getClass();
        monitorModel.LIZJ = BuildConfig.BUILD_TYPE;
        C1552790qOw.LIZIZ(monitorModel);
        EventBus.getDefault().unregister(this);
        PlayablePlugin playablePlugin = this.LIZLLL;
        playablePlugin.onDestroy();
        playablePlugin.setIsMute(true);
    }

    @Override // X.InterfaceC1566460qkz
    public final void onShow() throws JSONException {
        boolean z;
        this.LJIILIIL = true;
        LJI(false);
        PlayablePlugin playablePlugin = this.LIZLLL;
        playablePlugin.setViewable(true);
        playablePlugin.setIsMute(this.LJ);
        if (!TiktokSkinHelper.isNightMode()) {
            StatusBarUtil.LJ(this.LJIIL, true);
        }
        C1552820qOz monitorModel = this.LJIJJ;
        Intrinsics.checkNotNullParameter(monitorModel, "monitorModel");
        if (!monitorModel.LJ) {
            monitorModel.LJ = true;
            Pair[] pairArr = new Pair[5];
            if (monitorModel.LIZLLL > 0) {
                z = true;
            } else {
                z = false;
            }
            pairArr[0] = TuplesKt.to("load_success", Boolean.valueOf(z));
            pairArr[1] = TuplesKt.to("url", monitorModel.LIZ);
            pairArr[2] = TuplesKt.to("enable_prerender", Boolean.valueOf(monitorModel.LJI));
            pairArr[3] = TuplesKt.to("prerender_before_ad", Boolean.FALSE);
            pairArr[4] = TuplesKt.to("delay_time", Long.valueOf(PageSessionHandleDelay.DEFAULT));
            C1552790qOw.LIZ("playable_show", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
    }

    @Override // com.ss.android.ugc.aweme.playable.BasePlayableRifle
    public final void LJIIJ(Uri uri) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1552820qOz monitorModel = this.LJIJJ;
        Intrinsics.checkNotNullParameter(monitorModel, "monitorModel");
        monitorModel.LIZLLL = System.currentTimeMillis();
        monitorModel.LIZJ = "success";
        C1552790qOw.LIZIZ(monitorModel);
    }

    @Override // X.InterfaceC1566460qkz
    public final void LJI(boolean z) {
        if (!z) {
            QmiHandler.removeCallbacks2((Handler) PlayablePreRenderManager.LIZ.getValue(), this.LJIJJLI);
            this.LJIJJLI.run();
        } else {
            Lazy lazy = PlayablePreRenderManager.LIZ;
            QmiHandler.removeCallbacks2((Handler) lazy.getValue(), this.LJIJJLI);
            ((Handler) lazy.getValue()).postDelayed(this.LJIJJLI, PageSessionHandleDelay.DEFAULT);
        }
    }

    @Override // com.ss.android.ugc.aweme.playable.BasePlayableRifle
    public final void LJIIIZ(Uri uri, Throwable e) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        C1552820qOz monitorModel = this.LJIJJ;
        Intrinsics.checkNotNullParameter(monitorModel, "monitorModel");
        monitorModel.getClass();
        monitorModel.LIZJ = "fail";
        C1552790qOw.LIZIZ(monitorModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0qOs] */
    public C1552780qOv(C1552700qOn config, Activity activity) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LJIIL = activity;
        this.LJIILJJIL = new C1541660q6z() { // from class: X.0qOs
            @Override // X.C1541660q6z
            public final void LIZJ() throws JSONException {
                this.LIZ.LJIIJJI();
            }

            @Override // X.C1541660q6z
            public final void LIZIZ() {
                C1552780qOv c1552780qOv = this.LIZ;
                c1552780qOv.getClass();
                EventBus.getDefault().register(c1552780qOv);
            }

            @Override // X.C1541660q6z
            public final void LJ() throws JSONException {
                C1552780qOv c1552780qOv = this.LIZ;
                if (!c1552780qOv.LJIILIIL) {
                    return;
                }
                c1552780qOv.LJIIIIZZ();
            }

            @Override // X.C1541660q6z
            public final void LJFF() throws JSONException {
                C1552780qOv c1552780qOv = this.LIZ;
                if (!c1552780qOv.LJIILIIL) {
                    return;
                }
                PlayablePlugin playablePlugin = c1552780qOv.LIZLLL;
                playablePlugin.setViewable(true);
                playablePlugin.setIsMute(c1552780qOv.LJ);
            }
        };
        this.LJIJJ = new C1552820qOz();
        this.LJIJJLI = new RunnableC1552800qOx(this);
    }

    @Override // X.InterfaceC1566460qkz
    public final void LIZIZ(String str, Bundle bundle, boolean z, InterfaceC1552830qP0 interfaceC1552830qP0, ARunnableS163S0200000_31 aRunnableS163S0200000_31, RunnableC1569800qqN runnableC1569800qqN) throws Resources.NotFoundException {
        String str2;
        String string;
        Bundle bundle2;
        String string2;
        C1552820qOz c1552820qOz = this.LJIJJ;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        c1552820qOz.getClass();
        c1552820qOz.LIZ = str2;
        this.LJIJJ.LJI = z;
        this.LJIJ = interfaceC1552830qP0;
        this.LJIILLIIL = aRunnableS163S0200000_31;
        this.LJIIZILJ = runnableC1569800qqN;
        if (str == null) {
            return;
        }
        this.LIZLLL.setUrl(str);
        IRifleContainerHandler iRifleContainerHandler = null;
        if (bundle != null) {
            string = bundle.getString("bundle_web_title");
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string) && bundle != null) {
            Resources resources = this.LJIIL.getResources();
            if (resources != null) {
                string2 = resources.getString(R.string.__res_0x7f118579);
            } else {
                string2 = null;
            }
            bundle.putString("bundle_web_title", string2);
        }
        RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(str, new ContainerFragmentStrategy() { // from class: X.0qOy
            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy
            public final boolean needLoadAfterActivityCreated() {
                return false;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
            public final Context getContext() {
                return this.LIZ.LJIIL;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy
            public final C1541660q6z getFragmentDelegate() {
                return this.LIZ.LJIILJJIL;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
            public final Activity getContext() {
                return this.LIZ.LJIIL;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy
            public final void replaceFragment(AbsFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                InterfaceC1552830qP0 interfaceC1552830qP02 = this.LIZ.LJIJ;
                if (interfaceC1552830qP02 != null) {
                    interfaceC1552830qP02.LIZ(fragment);
                }
            }
        });
        rifleLoaderBuilderWith.bridgeMethodProvider(new C1515490pQm(this));
        rifleLoaderBuilderWith.LJIIL = new C1515500pQn(this);
        rifleLoaderBuilderWith.LJIL = this;
        rifleLoaderBuilderWith.LJIILL = this;
        rifleLoaderBuilderWith.uriLoadDelegate(this.LJIIIZ);
        rifleLoaderBuilderWith.LJJIIJZLJL = "playable";
        rifleLoaderBuilderWith.lynxClientDelegate(this.LJIIJ);
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = new Bundle(bundle);
            bundle2.putBoolean("media_playback_requires_user_gesture", false);
            bundle2.putBoolean("enable_long_click", false);
        }
        C1545640qDP.LIZ(bundle2, rifleLoaderBuilderWith, LJII(bundle), this.LJIIIIZZ);
        IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
        if (iAdHybridServiceLIZ != null) {
            iAdHybridServiceLIZ.LJI(rifleLoaderBuilderWith);
        }
        C1545470qD8.LIZ(bundle, rifleLoaderBuilderWith, new ALambdaS915S0100000_31(this, 188));
        IRifleContainerHandler iRifleContainerHandlerLoad = rifleLoaderBuilderWith.load();
        if (iRifleContainerHandlerLoad instanceof IRifleContainerFragmentHandler) {
            iRifleContainerHandler = iRifleContainerHandlerLoad;
        }
        this.LJII = iRifleContainerHandler;
    }
}
