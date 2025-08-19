package X;

import X.C1B19;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.playlet.cinema.component.SkyViewComponent$initSkyView$3;
import com.ss.android.ugc.aweme.playlet.exp.PlayletCinemaFirstAppearOptExperiment;
import com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService;
import com.ss.android.ugc.aweme.playlet.tab.skywindow.PlayletXTabSkyLightView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.1B1F, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B1F extends C1B1I {
    public View b;
    public FrameLayout c;
    public PlayletXTabSkyLightView d;
    public boolean e;
    public boolean f;
    public int g;
    public boolean h;
    public final C1B18 i;
    public final C1B1G j;

    @Override // X.C1B1I
    public final void onStop() {
        PlayletXTabSkyLightView playletXTabSkyLightView = this.d;
        if (playletXTabSkyLightView != null) {
            playletXTabSkyLightView.LJ(LJII(), null, null, Boolean.FALSE);
        }
    }

    @Override // X.C1B1I
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        EventCenter.unregisterJsEventSubscriber("updatePlayletSkyView", this.j);
        AccountProxyService.get().removeLoginOrLogoutListener(this.i);
    }

    public final HashMap<String, String> LJII() {
        HashMap<String, String> map = new HashMap<>();
        if (TextUtils.equals(this.a.getPageName(), "homepage_playlet_cinema")) {
            map.putAll(MapsKt__MapsKt.toMutableMap(C2045207t1.LIZ));
            map.put("enter_from", "homepage_playlet_cinema");
            return map;
        }
        map.put("previous_page", this.a.getPreviousPage());
        map.putAll(C1299050jng.LIZ);
        map.put("enter_from", "playlet_center_page_cinema");
        return map;
    }

    public final void LJIIIIZZ() {
        if (this.h) {
            C2045207t1.LIZIZ = false;
            this.h = false;
            return;
        }
        if (!C3119012s.LIZ) {
            if (!C2045207t1.LIZIZ) {
                return;
            }
            IPlayletCinemaService.LIZ.getClass();
            if (!C1700620uFN.LIZ().LJ() || !this.f) {
                return;
            }
        }
        C1B1A c1b1aLIZIZ = LIZIZ();
        c1b1aLIZIZ.getClass();
        c1b1aLIZIZ.wM(new C2202171B0q(false));
        C2045207t1.LIZIZ = false;
    }

    @Override // X.C1B1I
    public final void onResume() {
        if (TextUtils.equals(this.a.getPageName(), "homepage_playlet_cinema")) {
            LJIIIIZZ();
        } else if (this.h) {
            Map<String, String> map = C1299050jng.LIZ;
            this.h = false;
        } else {
            C1B1A c1b1aLIZIZ = LIZIZ();
            c1b1aLIZIZ.getClass();
            c1b1aLIZIZ.wM(new C2202171B0q(false));
            Map<String, String> map2 = C1299050jng.LIZ;
        }
        PlayletXTabSkyLightView playletXTabSkyLightView = this.d;
        if (playletXTabSkyLightView != null) {
            playletXTabSkyLightView.LJ(LJII(), null, null, Boolean.TRUE);
        }
    }

    public final void LJIIIZ() {
        AppBarLayout appBarLayout;
        if (!this.f) {
            this.f = true;
            View view = this.b;
            final DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = null;
            if (view != null) {
                doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73);
            }
            View view2 = this.b;
            if (view2 != null && (appBarLayout = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.a06)) != null) {
                appBarLayout.setTag("open");
                appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.1B1J
                    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                    public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                        boolean z;
                        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = doubleBallSwipeRefreshLayout;
                        if (doubleBallSwipeRefreshLayout2 != null) {
                            if (i == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            doubleBallSwipeRefreshLayout2.setEnabled(z);
                        }
                        this.g = i;
                    }
                });
            }
            C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(this.a.getPageName());
            if (!c1297660jlRLIZIZ.LJIIZILJ) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c1297660jlRLIZIZ.LJIIIZ == 0) {
                    c1297660jlRLIZIZ.LJIIIZ = jCurrentTimeMillis;
                }
                c1297660jlRLIZIZ.LIZ();
                if (PlayletCinemaFirstAppearOptExperiment.LIZ().LIZLLL()) {
                    EventBusWrapper.postUseMainThread(new C1233810i6S(this.a.getPageName()));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1B18] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1B1G] */
    public C1B1F(C1B1H context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = true;
        this.i = new IAccountService.ILoginOrLogoutListener() { // from class: X.1B18
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "SkyViewComponent";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                C1B1A c1b1aLIZIZ = this.a.LIZIZ();
                c1b1aLIZIZ.getClass();
                c1b1aLIZIZ.wM(new C2202171B0q(false));
            }
        };
        this.j = new JsEventSubscriber() { // from class: X.1B1G
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    params.getInt("skyViewHeight");
                    C1B1F c1b1f = this.a;
                    c1b1f.e = true;
                    c1b1f.LJIIIZ();
                }
            }
        };
    }

    @Override // X.C1B1I
    public final void LJ(Bundle bundle) {
        EventBusWrapper.register(this);
        EventCenter.registerJsEventSubscriber("updatePlayletSkyView", this.j);
        AccountProxyService.get().addLoginOrLogoutListener(this.i);
    }

    @Override // X.C1B1I
    public final void LJFF(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = view;
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yim);
        this.c = frameLayout;
        if (frameLayout != null) {
            ViewExtensionsKt.makeGone(frameLayout);
        }
        C2202041B0d c2202041B0d = C2202031B0c.LIZ;
        if (c2202041B0d != null && c2202041B0d.LIZ()) {
            return;
        }
        HashMap<String, String> mapLJII = LJII();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.d = new PlayletXTabSkyLightView(context, this.a.getPageName(), this.a.getPreviousPage(), this.a.getFragment(), LIZIZ().f, mapLJII, true, LIZIZ().e, new ALambdaS930S0100000_46(this, OpenOptimizeTakePhotoMaxW.OPTION_W), null, 512);
        C374230Ef4.LIZ(LIZIZ(), LIZ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.playlet.cinema.component.SkyViewComponent$initSkyView$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1B19) obj).LIZLLL;
            }
        }, new SkyViewComponent$initSkyView$3(this, null));
        LIZIZ().e.observe(LIZ(), new C03FI(new ALambdaS930S0100000_46(this, 721)));
        if (TextUtils.equals(this.a.getPageName(), "homepage_playlet_cinema")) {
            C2045207t1.LIZJ.observe(LIZ(), new C03FI(new ALambdaS930S0100000_46(this, 719)));
            C2045207t1.LIZLLL.observe(LIZ(), new C03FI(new ALambdaS885S0100000_1(this, 236)));
        }
        FrameLayout frameLayout2 = this.c;
        if (frameLayout2 == null) {
            return;
        }
        frameLayout2.addView(this.d);
    }
}
