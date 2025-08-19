package com.bytedance.android.livesdk.feed;

import X.C04YA;
import X.C05D5;
import X.C08Y2;
import X.C0B36;
import X.C0B3A;
import X.C0B3I;
import X.C0B3J;
import X.C0B4J;
import X.C0B9X;
import X.C0BIY;
import X.C1438100nPx;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1ELM;
import X.C1EMA;
import X.C1EMB;
import X.C1EMC;
import X.C212604181v;
import X.C2283981ELh;
import X.C2284001ELj;
import X.C2284011ELk;
import X.C2284081ELr;
import X.C2284211EMe;
import X.C2284231EMg;
import X.C2284731EOe;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C274900AjF;
import X.C275840Akl;
import X.C286110B3e;
import X.C286220B3p;
import X.C289490BGe;
import X.C289910BHu;
import X.C292330BRc;
import X.C773800UGx;
import X.C805840VcZ;
import X.InterfaceC1214290hay;
import X.InterfaceC20609615dz;
import X.InterfaceC2283991ELi;
import X.InterfaceC2284041ELn;
import X.InterfaceC2322331Foa;
import X.InterfaceC918970Zue;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.uikit.viewpager.SSViewPager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment;
import com.bytedance.android.livesdk.feed.LiveDrawerFeedPageFragment;
import com.bytedance.android.livesdk.feed.services.AppointmentService;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabDataSource;
import com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabRepository;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.drawer.ILiveDrawerCommonFragment;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LiveDrawerFeedPageFragment extends C04YA implements InterfaceC2284041ELn, C1ELM {
    public static boolean G;
    public final Keva A;
    public ImageView B;
    public ImageView C;
    public ImageView D;
    public C1438100nPx E;
    public final String F;
    public SSViewPager c;
    public LiveDrawerPagerSlidingTabStrip d;
    public LiveDrawerTabScrollShadow e;
    public C0B9X f;
    public DouyinLoadingLayout g;
    public View h;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f6436m;
    public ViewGroup n;
    public TextView o;
    public ImageView p;
    public long q;
    public C2284731EOe r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6437t;
    public C2284011ELk u;
    public int v;
    public int w;
    public InterfaceC2283991ELi x;
    public boolean y;
    public final CompositeDisposable s = new CompositeDisposable();
    public final String z = "yellow_keva";

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/feed/LiveDrawerFeedPageFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveDrawerFeedPageFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a207";
    }

    @Override // X.InterfaceC2284041ELn
    public final void NS() {
        ImageView imageView = this.p;
        if (imageView != null) {
            UtilityKotlinExtentionsKt.LJIJI(imageView);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        LJJLIIIJL();
    }

    @Override // X.C1ELM
    public final void dismissPopView() {
        C1438100nPx c1438100nPx = this.E;
        if (c1438100nPx != null && c1438100nPx.LJII()) {
            c1438100nPx.LIZLLL();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.s.clear();
        InterfaceC2283991ELi interfaceC2283991ELi = this.x;
        if (interfaceC2283991ELi != null) {
            interfaceC2283991ELi.LJII(null);
        }
    }

    public LiveDrawerFeedPageFragment() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("draw_history", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        this.A = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        this.F = "pop_guide";
        boolean z = C289490BGe.LIZLLL;
        C0B4J.LIZ();
    }

    @Override // X.InterfaceC2284041ELn
    public final void EN() {
        if (G) {
            ImageView imageView = this.p;
            if (imageView != null) {
                UtilityKotlinExtentionsKt.LJIL(imageView);
            }
            TextView textView = this.o;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView);
                return;
            }
            return;
        }
        ImageView imageView2 = this.p;
        if (imageView2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(imageView2);
        }
        TextView textView2 = this.o;
        if (textView2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(textView2);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        int currentItem;
        int size;
        C2284211EMe c2284211EMe;
        List<C2284211EMe> listZk1;
        List<C2284211EMe> listZk12;
        super.onResume();
        IService service = ServiceManager.getService(ILiveService.class);
        Intrinsics.checkNotNull(service);
        ((ILiveService) service).unMuteLivePlayer();
        SSViewPager sSViewPager = this.c;
        int iLJIILIIL = 0;
        if (sSViewPager != null) {
            currentItem = sSViewPager.getCurrentItem();
        } else {
            currentItem = 0;
        }
        C2284731EOe c2284731EOe = this.r;
        if (c2284731EOe != null && (listZk12 = c2284731EOe.Zk1()) != null) {
            size = listZk12.size();
        } else {
            size = 0;
        }
        if (currentItem < size) {
            C2284731EOe c2284731EOe2 = this.r;
            if (c2284731EOe2 != null && (listZk1 = c2284731EOe2.Zk1()) != null) {
                c2284211EMe = listZk1.get(currentItem);
            } else {
                c2284211EMe = null;
            }
            InterfaceC2283991ELi interfaceC2283991ELi = this.x;
            if (interfaceC2283991ELi != null) {
                if (c2284211EMe != null) {
                    iLJIILIIL = c2284211EMe.LJIILIIL();
                }
                interfaceC2283991ELi.LJ(iLJIILIIL);
            }
        }
        EN();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJL() {
        /*
            r10 = this;
            X.1ELk r6 = r10.u
            if (r6 == 0) goto L84
            X.1ELj r5 = new X.1ELj
            r5.<init>()
            X.1EOe r0 = r10.r
            r3 = -1
            r9 = 0
            r1 = 0
            if (r0 == 0) goto L8d
            java.util.List r7 = r0.Zk1()
            if (r7 == 0) goto L8d
            int r2 = r7.size()
            int r0 = r10.v
            if (r2 <= r0) goto L8b
            r0 = 1
        L20:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L8d
            int r0 = r10.v
            java.lang.Object r0 = r7.get(r0)
            X.1EMe r0 = (X.C2284211EMe) r0
            long r7 = r0.LJFF()
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            long r7 = r0.longValue()
        L3e:
            r5.LIZ = r7
            X.0B9X r2 = r10.f
            if (r2 == 0) goto L89
            int r0 = r10.v
            androidx.fragment.app.Fragment r2 = r2.getItem(r0)
        L4a:
            boolean r0 = r2 instanceof com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment
            if (r0 == 0) goto L87
            com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment r2 = (com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment) r2
            if (r2 == 0) goto L87
            int r0 = r2.C
        L54:
            r5.LIZIZ = r0
            X.0B9X r2 = r10.f
            if (r2 == 0) goto L85
            int r0 = r10.v
            androidx.fragment.app.Fragment r2 = r2.getItem(r0)
        L60:
            boolean r0 = r2 instanceof com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment
            if (r0 == 0) goto L6a
            com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment r2 = (com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment) r2
            if (r2 == 0) goto L6a
            int r9 = r2.B
        L6a:
            r5.LIZJ = r9
            X.0B9X r2 = r10.f
            if (r2 == 0) goto L76
            int r0 = r10.v
            androidx.fragment.app.Fragment r1 = r2.getItem(r0)
        L76:
            boolean r0 = r1 instanceof com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment
            if (r0 == 0) goto L80
            com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment r1 = (com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment) r1
            if (r1 == 0) goto L80
            long r3 = r1.D
        L80:
            r5.LIZLLL = r3
            r6.b = r5
        L84:
            return
        L85:
            r2 = r1
            goto L60
        L87:
            r0 = 0
            goto L54
        L89:
            r2 = r1
            goto L4a
        L8b:
            r0 = 0
            goto L20
        L8d:
            r7 = -1
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.LiveDrawerFeedPageFragment.LJJLIIIJL():void");
    }

    @Override // X.C1ELM
    public final void rl() {
        Context context;
        C0B3I c0b3i;
        C0B3J value;
        TextView textView;
        View view = this.l;
        if (view != null && (context = getContext()) != null && !C0BIY.LIZ.getValue().LIZJ() && (c0b3i = C0B3I.LIZ) != null && (value = c0b3i.getValue()) != null && value.LIZ()) {
            Keva keva = this.A;
            if (keva != null && keva.getBoolean(this.F, false)) {
                return;
            }
            this.A.storeBoolean(this.F, true);
            String strLIZIZ = null;
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3f1a, (ViewGroup) null);
            if (viewInflate != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text)) != null) {
                C0B3J value2 = c0b3i.getValue();
                if (value2 != null) {
                    strLIZIZ = value2.LIZIZ();
                }
                if (!TextUtils.isEmpty(strLIZIZ)) {
                    textView.setText(c0b3i.getValue().LIZIZ());
                }
            }
            C1438100nPx c1438100nPx = new C1438100nPx(context);
            int iDip2Px = (int) UIUtils.dip2Px(context, 141.0f);
            int iDip2Px2 = (int) UIUtils.dip2Px(context, 49.0f);
            c1438100nPx.d = viewInflate;
            c1438100nPx.e = 0;
            c1438100nPx.h = iDip2Px;
            c1438100nPx.i = iDip2Px2;
            c1438100nPx.f6901m = 50L;
            c1438100nPx.l = true;
            c1438100nPx.g = false;
            c1438100nPx.LIZ();
            this.E = c1438100nPx;
            c1438100nPx.LJIIIIZZ(view, 2, 4, 0, 0);
        }
    }

    public final void uV() {
        if (System.currentTimeMillis() - this.q <= PageSessionHandleDelay.DEFAULT) {
            return;
        }
        C2359291HGy.LIZLLL().sendFeedClickLog(1);
        this.q = System.currentTimeMillis();
        if (!C1606010rmm.LIZIZ.user().isLogin()) {
            C1606010rmm.LIZIZ.user().login(getActivity(), new InterfaceC20609615dz() { // from class: X.1ELf
                @Override // X.InterfaceC20609615dz
                public final void LIZ(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC20609615dz
                public final void LIZIZ(User user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                    IHostUser iHostUserUser = C1606010rmm.LIZIZ.user();
                    final LiveDrawerFeedPageFragment liveDrawerFeedPageFragment = this.LIZ;
                    iHostUserUser.requestLivePermission(new InterfaceC2322331Foa() { // from class: X.1ELg
                        @Override // X.InterfaceC2322331Foa
                        public final void onFailed(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_FEED_TO_START_LIVE;
                            Boolean bool = Boolean.FALSE;
                            pluginProperty.getClass();
                            C289910BHu.LJ(pluginProperty, bool);
                            liveDrawerFeedPageFragment.EN();
                        }

                        @Override // X.InterfaceC2322331Foa
                        public final void onSuccess(boolean z) {
                            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_FEED_TO_START_LIVE;
                            Boolean boolValueOf = Boolean.valueOf(z);
                            pluginProperty.getClass();
                            C289910BHu.LJ(pluginProperty, boolValueOf);
                            liveDrawerFeedPageFragment.EN();
                        }
                    });
                }
            }, "", "", 0, "", "", "");
            return;
        }
        try {
            if (getContext() != null) {
                IService service = ServiceManager.getService(ILiveService.class);
                Intrinsics.checkNotNull(service);
                ((ILiveService) service).muteLivePlayer();
                ILiveActionHandler iLiveActionHandler = (ILiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
                if (iLiveActionHandler != null) {
                    iLiveActionHandler.handle(getContext(), "sslocal://webcast_open_live");
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.liv499", "gotlivrecpag", "java/lang/Exception", ProfileManager.VERSION);
            IService service2 = ServiceManager.getService(ILiveService.class);
            Intrinsics.checkNotNull(service2);
            ((ILiveService) service2).unMuteLivePlayer();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC2284041ELn
    public final void LJJIIJZLJL(boolean z) {
        InterfaceC2283991ELi interfaceC2283991ELi = this.x;
        if (interfaceC2283991ELi != null) {
            interfaceC2283991ELi.LJJIIJZLJL(z);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            LJJLIIIJL();
        }
    }

    public final void showLoading(boolean z) {
        if (z) {
            DouyinLoadingLayout douyinLoadingLayout = this.g;
            if (douyinLoadingLayout != null) {
                douyinLoadingLayout.setVisibility(0);
            }
            DouyinLoadingLayout douyinLoadingLayout2 = this.g;
            if (douyinLoadingLayout2 != null) {
                douyinLoadingLayout2.LIZIZ();
                return;
            }
            return;
        }
        DouyinLoadingLayout douyinLoadingLayout3 = this.g;
        if (douyinLoadingLayout3 != null) {
            douyinLoadingLayout3.setVisibility(8);
        }
        DouyinLoadingLayout douyinLoadingLayout4 = this.g;
        if (douyinLoadingLayout4 == null) {
            return;
        }
        douyinLoadingLayout4.LIZJ();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        C2284011ELk c2284011ELk;
        super.onCreate(bundle);
        Disposable disposableLIZ = ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1EMA.class).compose(RxUtil.LIZJ(this)).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 113), 53));
        Disposable disposableLIZ2 = ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C286220B3p.class).compose(RxUtil.LIZJ(this)).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 114), 53));
        this.s.add(disposableLIZ);
        this.s.add(disposableLIZ2);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C2284081ELr c2284081ELr = C2284081ELr.a;
            if (activity.hashCode() == C2284081ELr.f) {
                c2284011ELk = C2284081ELr.c;
            } else {
                c2284011ELk = null;
            }
            this.u = c2284011ELk;
            if (c2284011ELk == null) {
                this.u = (C2284011ELk) ViewModelProviders.of(activity).get(C2284011ELk.class);
            }
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            C2284231EMg.LJIIL = arguments.getLong("drawer_enter_time");
            String string = arguments.getString("pull_type");
            if (string == null) {
                string = "";
            }
            C2283981ELh.LIZ(string);
            this.y = arguments.getBoolean("live_drawer_support_search", false);
        }
    }

    @Override // X.InterfaceC2284041ELn
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.f6437t) {
            RxBus.LIZJ().LIZ(new C286220B3p(0L));
            this.f6437t = false;
        }
        if (G && i == 0 && (imageView = this.p) != null) {
            imageView.setVisibility(0);
        }
    }

    public final void adapterParams(View view, int i, int i2) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (i == -1) {
                i = layoutParams.width;
            }
            layoutParams.width = i;
            if (i2 == -1) {
                i2 = layoutParams.height;
            }
            layoutParams.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String str;
        String str2;
        ArrayList arrayList;
        boolean z;
        long j;
        long j2;
        int i;
        int i2;
        boolean z2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        C2284211EMe c2284211EMe;
        String enterFromMerge;
        int iLJIILIIL;
        C0B36 liveOntologyRecord;
        C2284001ELj c2284001ELj;
        List<C2284211EMe> listZk1;
        InterfaceC2283991ELi interfaceC2283991ELi;
        int i3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b4f, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.c = (SSViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.znt);
        this.e = (LiveDrawerTabScrollShadow) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.szq);
        this.n = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0u4_res_0x7f0aaec7);
        this.d = (LiveDrawerPagerSlidingTabStrip) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.szr);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.an__res_0x7f0a08d2);
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.history_container);
        this.f6436m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._5e6_res_0x7f0acbc8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s0f);
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            if (this.y) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i3);
        }
        final SSViewPager sSViewPager = this.c;
        if (sSViewPager != null && (interfaceC2283991ELi = this.x) != null) {
            final View view = this.h;
            interfaceC2283991ELi.LJII(new InterfaceC1214290hay(view, sSViewPager, this) { // from class: X.0BE2
                public final View LIZ;
                public final ViewPager LIZIZ;
                public float LIZJ;
                public float LIZLLL;
                public final int LJ;

                @Override // X.InterfaceC1214290hay
                public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                    float rawX;
                    float rawY;
                    int action;
                    if (motionEvent == null) {
                        return false;
                    }
                    try {
                        rawX = motionEvent.getRawX();
                        rawY = motionEvent.getRawY();
                        action = motionEvent.getAction();
                    } catch (IllegalArgumentException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.f.liv656", "ointtoe", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (action != 0) {
                        if (action == 2) {
                            View view2 = this.LIZ;
                            int i4 = (int) rawX;
                            int i5 = (int) rawY;
                            if (view2 != null) {
                                int[] iArr = new int[2];
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
                                int i6 = iArr[0];
                                int i7 = iArr[1];
                                int measuredWidth = view2.getMeasuredWidth() + i6;
                                int measuredHeight = view2.getMeasuredHeight() + i7;
                                if (i7 <= i5 && i5 <= measuredHeight && i4 >= i6 && i4 <= measuredWidth) {
                                    float f = this.LIZJ;
                                    if (rawX < f) {
                                        return true;
                                    }
                                    float fAbs = Math.abs(rawX - f);
                                    float fAbs2 = Math.abs(rawY - this.LIZLLL);
                                    float f2 = (fAbs * fAbs) + (fAbs2 * fAbs2);
                                    int i8 = this.LJ;
                                    if (f2 > i8 * i8 && this.LIZIZ.getCurrentItem() == 0) {
                                        return false;
                                    }
                                    return true;
                                }
                            }
                            return false;
                        }
                        return true;
                    }
                    this.LIZJ = rawX;
                    this.LIZLLL = rawY;
                    return true;
                }

                {
                    Intrinsics.checkNotNullParameter(sSViewPager, "viewPage");
                    Intrinsics.checkNotNullParameter(this, "baseFragment");
                    this.LIZ = view;
                    this.LIZIZ = sSViewPager;
                    this.LJ = ViewConfiguration.get(C442650HHg.LIZ()).getScaledTouchSlop();
                }
            });
        }
        this.B = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ln8);
        this.C = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.loo);
        this.D = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.history_icon);
        this.g = (DouyinLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.loading_view);
        if (Intrinsics.areEqual(C212604181v.LIZ.getValue(), Boolean.TRUE) && !C0BIY.LIZ.getValue().LIZJ()) {
            View view2 = this.l;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            if (this.A.getBoolean(this.z, false)) {
                View view3 = this.f6436m;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                InterfaceC2283991ELi interfaceC2283991ELi2 = this.x;
                if (interfaceC2283991ELi2 != null) {
                    interfaceC2283991ELi2.LJFF(0);
                }
            } else {
                View view4 = this.f6436m;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                InterfaceC2283991ELi interfaceC2283991ELi3 = this.x;
                if (interfaceC2283991ELi3 != null) {
                    interfaceC2283991ELi3.LJFF(1);
                }
            }
        } else {
            View view5 = this.l;
            if (view5 != null) {
                view5.setVisibility(8);
            }
            View view6 = this.f6436m;
            if (view6 != null) {
                view6.setVisibility(8);
            }
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        this.f = new C0B9X(childFragmentManager, this.x, this.u, this, this);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            boolean z3 = C289490BGe.LIZLLL;
            NewTabRepository newTabRepositoryLIZ = C0B4J.LIZ();
            C805840VcZ c805840VcZ = new C805840VcZ();
            C773800UGx.LIZ.getClass();
            this.r = (C2284731EOe) ViewModelProviders.of(activity, new C1EMB(newTabRepositoryLIZ, c805840VcZ, C773800UGx.LIZIZ())).get(C1EMC.class);
            ((C275840Akl) ViewModelProviders.of(activity).get(C275840Akl.class)).r.observe(this, new Observer() { // from class: X.0AuI
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                        RxBus.LIZJ().LIZ(new C1EMA(0));
                    }
                }
            });
        }
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str3 = "";
        if (!filter.getMap().containsKey("enter_from_merge") || (str = filter.getMap().get("enter_from_merge")) == null) {
            str = "";
        }
        if (!filter.getMap().containsKey("enter_method") || (str2 = filter.getMap().get("enter_method")) == null) {
            str2 = "";
        }
        C2284731EOe c2284731EOe = this.r;
        if (c2284731EOe != null && (listZk1 = c2284731EOe.Zk1()) != null) {
            arrayList = new ArrayList();
            for (Object obj : listZk1) {
                C2284211EMe c2284211EMe2 = (C2284211EMe) obj;
                List<String> listLIZIZ = c2284211EMe2.LIZIZ();
                if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                    List<String> listLIZIZ2 = c2284211EMe2.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(listLIZIZ2, "getDisableEnableSource(...)");
                    if (!C274900AjF.LIZIZ(str, str2, listLIZIZ2)) {
                    }
                }
                List<String> listLIZLLL = c2284211EMe2.LIZLLL();
                if (listLIZLLL != null && !listLIZLLL.isEmpty()) {
                    List<String> listLIZLLL2 = c2284211EMe2.LIZLLL();
                    Intrinsics.checkNotNullExpressionValue(listLIZLLL2, "getEnableSource(...)");
                    if (C274900AjF.LIZIZ(str, str2, listLIZLLL2)) {
                    }
                }
                arrayList.add(obj);
            }
            C0B9X c0b9x = this.f;
            if (c0b9x != null) {
                ((ArrayList) c0b9x.e).clear();
                ((ArrayList) c0b9x.e).addAll(arrayList);
            }
        } else {
            arrayList = null;
        }
        SSViewPager sSViewPager2 = this.c;
        if (sSViewPager2 != null) {
            sSViewPager2.setAdapter(this.f);
        }
        LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip = this.d;
        if (liveDrawerPagerSlidingTabStrip != null) {
            liveDrawerPagerSlidingTabStrip.setShadeView(this.e);
        }
        LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip2 = this.d;
        if (liveDrawerPagerSlidingTabStrip2 != null) {
            liveDrawerPagerSlidingTabStrip2.setViewPager(this.c);
        }
        Bundle arguments = getArguments();
        long j3 = -1;
        if (arguments != null) {
            z = arguments.getBoolean("switch_follow", false);
            j2 = arguments.getLong("default_tab_type", -1L);
            j = arguments.getLong("tag_id", -1L);
        } else {
            z = false;
            j = -1;
            j2 = -1;
        }
        if (!C0B3A.LIZIZ(str) && !z) {
            if (C0B3A.LIZ(str)) {
                i = 3;
            } else if (!TextUtils.isEmpty(str) && CollectionsKt___CollectionsKt.contains(C0B3A.LIZJ, str)) {
                i = 4;
            } else {
                i = 1;
            }
        } else {
            i = 2;
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            int i4 = 0;
            i2 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (((C2284211EMe) next).LJIILIIL() == i) {
                    i2 = i4;
                }
                i4 = i5;
            }
            Iterator it2 = arrayList.iterator();
            int i6 = 0;
            while (it2.hasNext()) {
                Object next2 = it2.next();
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C2284211EMe c2284211EMe3 = (C2284211EMe) next2;
                C2284011ELk c2284011ELk = this.u;
                if (c2284011ELk != null && (c2284001ELj = c2284011ELk.b) != null && c2284211EMe3.LJFF() == c2284001ELj.LIZ) {
                    i2 = i6;
                }
                i6 = i7;
                j3 = -1;
            }
        } else {
            i2 = 0;
        }
        if (j2 != j3 && !z && arrayList != null) {
            Iterator it3 = arrayList.iterator();
            int i8 = 0;
            while (it3.hasNext()) {
                Object next3 = it3.next();
                int i9 = i8 + 1;
                if (i8 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (((C2284211EMe) next3).LJIILIIL() == ((int) j2)) {
                    i2 = i8;
                }
                i8 = i9;
            }
        }
        if (i2 >= 0 && arrayList != null && i2 < arrayList.size()) {
            if (arrayList != null) {
                c2284211EMe = (C2284211EMe) arrayList.get(i2);
            } else {
                c2284211EMe = null;
            }
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService == null || (liveOntologyRecord = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) == null) {
                enterFromMerge = "drawer_null";
            }
            if (c2284211EMe != null) {
                String strLJIIIZ = c2284211EMe.LJIIIZ();
                if (strLJIIIZ != null) {
                    str3 = strLJIIIZ;
                }
                iLJIILIIL = c2284211EMe.LJIILIIL();
            } else {
                iLJIILIIL = 0;
            }
            C292330BRc.LIZ(iLJIILIIL, enterFromMerge, str3, "default");
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.putLong("tag_type", j2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            arguments3.putLong("tag_id", j);
        }
        SSViewPager sSViewPager3 = this.c;
        if (sSViewPager3 != null) {
            sSViewPager3.setCurrentItem(i2);
        }
        this.v = i2;
        this.w = i2;
        LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip3 = this.d;
        if (liveDrawerPagerSlidingTabStrip3 != null) {
            liveDrawerPagerSlidingTabStrip3.setOnTabClickListener(new C08Y2() { // from class: X.0B9Y
                @Override // X.C08Y2
                public final void LIZ(int i10) {
                    LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment;
                    ILiveDrawerCommonFragment iLiveDrawerCommonFragment;
                    C0B9X c0b9x2 = this.LIZ.f;
                    Fragment item = null;
                    if (c0b9x2 != null && i10 >= 0 && i10 < ((ArrayList) c0b9x2.e).size()) {
                        C2284211EMe c2284211EMe4 = (C2284211EMe) ((ArrayList) c0b9x2.e).get(i10);
                        if ((c2284211EMe4.LJIILL() || NewTabDataSource.LIZJ) && c0b9x2.g.containsKey(Integer.valueOf(c2284211EMe4.LJIILIIL())) && (iLiveDrawerCommonFragment = c0b9x2.g.get(Integer.valueOf(c2284211EMe4.LJIILIIL()))) != null) {
                            iLiveDrawerCommonFragment.tabOnClick();
                        }
                    }
                    LiveDrawerFeedPageFragment liveDrawerFeedPageFragment = this.LIZ;
                    if (liveDrawerFeedPageFragment.v == i10) {
                        C0B9X c0b9x3 = liveDrawerFeedPageFragment.f;
                        if (c0b9x3 != null) {
                            item = c0b9x3.getItem(i10);
                        }
                        if ((item instanceof LiveDrawerFeedCategoryFragment) && (liveDrawerFeedCategoryFragment = (LiveDrawerFeedCategoryFragment) item) != null) {
                            liveDrawerFeedCategoryFragment.refresh();
                        }
                        this.LIZ.EN();
                        return;
                    }
                    liveDrawerFeedPageFragment.v = i10;
                }
            });
        }
        LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip4 = this.d;
        if (liveDrawerPagerSlidingTabStrip4 != null) {
            liveDrawerPagerSlidingTabStrip4.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.1ELd
                public boolean a;

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i10, float f, int i11) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i10) {
                    if (i10 != 0) {
                        if (i10 == 1) {
                            this.a = true;
                            return;
                        }
                        return;
                    }
                    this.a = false;
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i10) {
                    List<C2284211EMe> listZk12;
                    String strLJIIIIZZ;
                    C0B36 liveOntologyRecord2;
                    String enterFromMerge2;
                    AbstractC2284191EMc abstractC2284191EMc;
                    C1EN1 c1en1;
                    MutableLiveData<Boolean> mutableLiveData;
                    Boolean value;
                    Fragment item;
                    boolean zGV;
                    LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment;
                    C0B36 liveOntologyRecord3;
                    String enterFromMerge3;
                    Fragment item2;
                    LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment2;
                    C2284731EOe c2284731EOe2 = this.b.r;
                    Fragment item3 = null;
                    if (c2284731EOe2 != null && (listZk12 = c2284731EOe2.Zk1()) != null && listZk12.size() > i10) {
                        C2284211EMe c2284211EMe4 = listZk12.get(i10);
                        C2284211EMe c2284211EMe5 = (C2284211EMe) CollectionsKt___CollectionsKt.getOrNull(listZk12, this.b.w);
                        if (c2284211EMe5 != null) {
                            strLJIIIIZZ = c2284211EMe5.LJIIIIZZ();
                        } else {
                            strLJIIIIZZ = null;
                        }
                        String str4 = "";
                        if (strLJIIIIZZ == null) {
                            strLJIIIIZZ = "";
                        }
                        String strLJIIIIZZ2 = c2284211EMe4.LJIIIIZZ();
                        if (strLJIIIIZZ2 != null) {
                            str4 = strLJIIIIZZ2;
                        }
                        C1141304Rs.LIZIZ(strLJIIIIZZ, str4);
                        InterfaceC2283991ELi interfaceC2283991ELi4 = this.b.x;
                        if (interfaceC2283991ELi4 != null) {
                            interfaceC2283991ELi4.LJ(c2284211EMe4.LJIILIIL());
                        }
                        if (c2284211EMe4.LJIILIIL() == 5) {
                            C0B9X c0b9x2 = this.b.f;
                            if (c0b9x2 != null) {
                                item2 = c0b9x2.getItem(i10);
                            } else {
                                item2 = null;
                            }
                            if ((item2 instanceof LiveDrawerFeedCategoryFragment) && (liveDrawerFeedCategoryFragment2 = (LiveDrawerFeedCategoryFragment) item2) != null) {
                                liveDrawerFeedCategoryFragment2.refresh();
                            }
                            new AppointmentService().logAppointmentPageShow(null, "drawer_chosen_tab");
                        }
                        String str5 = "drawer_null";
                        if (this.a) {
                            ILiveService liveService2 = TTLiveService.getLiveService();
                            if (liveService2 != null && (liveOntologyRecord3 = liveService2.getLiveOntologyRecord()) != null && (enterFromMerge3 = liveOntologyRecord3.getEnterFromMerge()) != null) {
                                str5 = enterFromMerge3;
                            }
                            String strLJIIIZ2 = c2284211EMe4.LJIIIZ();
                            Intrinsics.checkNotNullExpressionValue(strLJIIIZ2, "getReplaceEvent(...)");
                            C292330BRc.LIZ(c2284211EMe4.LJIILIIL(), str5, strLJIIIZ2, "draw");
                            C2284231EMg.LJIIJJI = 6;
                            C2284231EMg.LJIILL = SystemClock.elapsedRealtime();
                        } else {
                            ILiveService liveService3 = TTLiveService.getLiveService();
                            if (liveService3 != null && (liveOntologyRecord2 = liveService3.getLiveOntologyRecord()) != null && (enterFromMerge2 = liveOntologyRecord2.getEnterFromMerge()) != null) {
                                str5 = enterFromMerge2;
                            }
                            String strLJIIIZ3 = c2284211EMe4.LJIIIZ();
                            Intrinsics.checkNotNullExpressionValue(strLJIIIZ3, "getReplaceEvent(...)");
                            C292330BRc.LIZ(c2284211EMe4.LJIILIIL(), str5, strLJIIIZ3, "click");
                            C2284231EMg.LJIIJJI = 5;
                            C2284231EMg.LJIILL = SystemClock.elapsedRealtime();
                        }
                        LiveDrawerFeedPageFragment liveDrawerFeedPageFragment = this.b;
                        liveDrawerFeedPageFragment.v = i10;
                        liveDrawerFeedPageFragment.w = i10;
                        InterfaceC2283991ELi interfaceC2283991ELi5 = liveDrawerFeedPageFragment.x;
                        if (interfaceC2283991ELi5 != null) {
                            C0B9X c0b9x3 = liveDrawerFeedPageFragment.f;
                            if (c0b9x3 != null) {
                                item = c0b9x3.getItem(i10);
                            } else {
                                item = null;
                            }
                            if ((item instanceof LiveDrawerFeedCategoryFragment) && (liveDrawerFeedCategoryFragment = (LiveDrawerFeedCategoryFragment) item) != null) {
                                zGV = liveDrawerFeedCategoryFragment.GV();
                            } else {
                                zGV = true;
                            }
                            interfaceC2283991ELi5.LJJIIJZLJL(zGV);
                        }
                        C0B9X c0b9x4 = this.b.f;
                        if (c0b9x4 != null) {
                            item3 = c0b9x4.getItem(i10);
                        }
                        if ((item3 instanceof LiveDrawerFeedCategoryFragment) && (abstractC2284191EMc = (AbstractC2284191EMc) item3) != null && (c1en1 = abstractC2284191EMc.c) != null && (mutableLiveData = c1en1.g) != null && (value = mutableLiveData.getValue()) != null) {
                            value.booleanValue();
                            this.b.EN();
                            this.b.dismissPopView();
                        }
                    }
                }
            });
        }
        View view7 = this.j;
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new ACListenerS40S0100000_2(this, 683));
        }
        View view8 = this.k;
        if (view8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view8, new ACListenerS40S0100000_2(this, 684));
        }
        View view9 = this.l;
        if (view9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view9, new ACListenerS40S0100000_2(this, 685));
        }
        if (!C1606010rmm.LIZIZ.user().isLogin()) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_FEED_TO_START_LIVE;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            C2359291HGy.LIZLLL().sendFeedClickLog(0);
        } else {
            Integer value = LiveFeedSettings.LIVE_DRAWER_START_LIVE_BTN.getValue();
            if ((value == null || value.intValue() != 0) && C1606010rmm.LIZIZ.user().isLogin()) {
                C1606010rmm.LIZIZ.user().requestLivePermission(new InterfaceC2322331Foa() { // from class: X.1ELe
                    @Override // X.InterfaceC2322331Foa
                    public final void onFailed(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_FEED_TO_START_LIVE;
                        Boolean bool2 = Boolean.FALSE;
                        pluginProperty2.getClass();
                        C289910BHu.LJ(pluginProperty2, bool2);
                    }

                    @Override // X.InterfaceC2322331Foa
                    public final void onSuccess(boolean z4) {
                        PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_FEED_TO_START_LIVE;
                        Boolean boolValueOf = Boolean.valueOf(z4);
                        pluginProperty2.getClass();
                        C289910BHu.LJ(pluginProperty2, boolValueOf);
                        this.LIZ.EN();
                        if (z4) {
                            C2359291HGy.LIZLLL().sendFeedClickLog(0);
                        }
                    }
                });
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cc7);
        this.o = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 686));
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cc8);
        this.p = imageView;
        if (imageView != null) {
            UtilityKotlinExtentionsKt.LJIJI(imageView);
        }
        ImageView imageView2 = this.p;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 690));
        }
        Integer value2 = LiveFeedSettings.LIVE_DRAWER_OPEN_LIVE.getValue();
        if (value2 == null || value2.intValue() != 0) {
            Map<String, Long> mapLIZ = LivePluginProperties.LJJ.LIZ();
            if (mapLIZ.get("show_times") == null) {
                C05D5.LIZ(1L);
            } else {
                Long l = mapLIZ.get("show_times");
                Intrinsics.checkNotNull(l);
                if (l.longValue() < 3) {
                    C05D5.LIZ(l.longValue() + 1);
                } else {
                    Long l2 = mapLIZ.get("last_show_time");
                    if (l2 == null) {
                        l2 = 0L;
                    }
                    if (System.currentTimeMillis() - l2.longValue() > 604800000) {
                        C05D5.LIZ(1L);
                    }
                    z2 = false;
                }
            }
            z2 = true;
        } else {
            z2 = false;
        }
        G = z2;
        if (z2) {
            layoutParams = null;
            C2359291HGy.LIZLLL().sendLog("livesdk_drawer_page_inspire_live_button_show", null, Room.class, C274780Aj3.class);
        } else {
            layoutParams = null;
        }
        EN();
        InterfaceC2283991ELi interfaceC2283991ELi4 = this.x;
        if (interfaceC2283991ELi4 != null) {
            interfaceC2283991ELi4.LJJLIIIIJ();
        }
        LiveAccessibilityHelper.LIZIZ(this.k, C1621630sBy.LJJIII(R.string.__res_0x7f11a372), true);
        LiveAccessibilityHelper.LIZIZ(this.l, C1621630sBy.LJJIII(R.string.__res_0x7f11a1a2), true);
        if (C286110B3e.LIZIZ() && OrientationUtils.LJIIL()) {
            int iLIZJ = C1621630sBy.LIZJ(40.0f);
            int iLIZJ2 = C1621630sBy.LIZJ(40.0f);
            int iLIZJ3 = C1621630sBy.LIZJ(20.0f);
            int iLIZJ4 = C1621630sBy.LIZJ(20.0f);
            adapterParams(this.n, -1, iLIZJ2);
            adapterParams(this.j, iLIZJ, iLIZJ2);
            adapterParams(this.B, iLIZJ3, iLIZJ4);
            adapterParams(this.k, -2, iLIZJ2);
            adapterParams(this.C, iLIZJ3, iLIZJ4);
            adapterParams(this.l, -1, iLIZJ2);
            adapterParams(this.D, iLIZJ3, iLIZJ4);
            LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip5 = this.d;
            if (liveDrawerPagerSlidingTabStrip5 != null) {
                liveDrawerPagerSlidingTabStrip5.setTextSize(C1621630sBy.LIZJ(14.0f));
            }
            LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip6 = this.d;
            if (liveDrawerPagerSlidingTabStrip6 != null) {
                liveDrawerPagerSlidingTabStrip6.setTabTextSelectSize(C1621630sBy.LIZJ(14.0f));
            }
            View view10 = this.l;
            if (view10 != null) {
                layoutParams2 = view10.getLayoutParams();
            } else {
                layoutParams2 = layoutParams;
            }
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
            layoutParams3.leftMargin = C1621630sBy.LIZJ(8.0f);
            layoutParams3.rightMargin = C1621630sBy.LIZJ(4.0f);
            View view11 = this.l;
            if (view11 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view11, layoutParams3);
            }
            View view12 = this.k;
            if (view12 != null) {
                layoutParams = view12.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams4.leftMargin = C1621630sBy.LIZJ(8.0f);
            View view13 = this.k;
            if (view13 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view13, layoutParams4);
            }
            ImageView imageView3 = this.D;
            if (imageView3 != null) {
                imageView3.setImageResource(R.drawable.__res_0x7f086b6f);
            }
            ImageView imageView4 = this.C;
            if (imageView4 != null) {
                imageView4.setImageResource(R.drawable.__res_0x7f0867b2);
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
