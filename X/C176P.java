package X;

import Y.AActionS602S0100000_43;
import Y.ACListenerS265S0000000_43;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS345S0200000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import Y.ARunnableS379S0100000_43;
import Y.ATListenerS648S0100000_43;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.constants.RandomMatchCheckSource;
import com.bytedance.android.live.revlink.impl.pk.randompkcheck.RandomPKCheckFragment;
import com.bytedance.android.live.revlink.impl.pk.ui.PKRankRandomMatchView;
import com.bytedance.android.live.revlink.impl.pk.ui.PKRankUnlockView;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerView;
import com.bytedance.android.live.revlink.impl.pk.ui.PkRandomView;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTopTipView;
import com.bytedance.android.live.revlink.impl.pk.utils.FixedForAppBarLayoutManager;
import com.bytedance.android.live.ui.PkInviteUserListRefreshLayout;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IGroupRivals;
import com.bytedance.android.livesdk.link.model.IPkSubTab;
import com.bytedance.android.livesdk.link.model.IPkSubTabKey;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.link.model.IRivalPopInfo;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.link.model.IRivalsExtra;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.176P, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C176P extends C04YA implements ViewPager.OnPageChangeListener, TabLayout.OnTabSelectedListener, PkInviteUserListRefreshLayout.OnRefreshListener, InterfaceC20876616fx, InterfaceC1635460sYH, InterfaceC210188176x, AnonymousClass1784, C177Y, AnonymousClass1789 {
    public static final /* synthetic */ int E = 0;
    public boolean B;
    public long C;
    public C17MJ D;
    public C849740XEz e;
    public float f;
    public float g;
    public C17MI k;
    public InterfaceC210136174x l;
    public AnonymousClass1792 n;
    public DataCenter o;
    public C177S p;
    public InterfaceC210194177d q;
    public AnonymousClass1776 s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4380t;
    public View u;
    public TextView v;
    public ARunnableS379S0100000_43 w;
    public Map<Integer, View> c = new LinkedHashMap();
    public String d = "";
    public boolean h = true;
    public boolean j = true;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f4379m = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 113));
    public final CompositeDisposable r = new CompositeDisposable();
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01wq
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "RevLinkAnchorListFragment_mainHandler_delegate$lambda$1");
            return transmitHandler;
        }
    });
    public String y = "";
    public String z = "";
    public String A = "";

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/dialog/fragment/RevLinkAnchorListFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RevLinkAnchorListFragment";
    }

    @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
    public final void onFinish() {
        this.h = true;
    }

    @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
    public final void onLoose() {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab tab) {
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(TabLayout.Tab tab) {
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab tab) {
    }

    @Override // X.AnonymousClass1789
    public final boolean DC() {
        return vV().rl1();
    }

    public final C176O vV() {
        return (C176O) this.f4379m.getValue();
    }

    @Override // X.InterfaceC1635460sYH
    public final void onConfirm() {
        PkTopTipView pkTopTipView = (PkTopTipView) _$_findCachedViewById(R.id._01g_res_0x7f0aafcc);
        if (pkTopTipView != null) {
            pkTopTipView.D1(R.id.wi6).setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
    public final void onNormal() {
        if (this.h) {
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id.tf4);
            if (liveDoubleColorBallAnimationView != null) {
                liveDoubleColorBallAnimationView.setVisibility(0);
            }
            this.h = false;
        }
    }

    @Override // X.InterfaceC20876616fx
    public final void mT() {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        if (vV().rl1()) {
            C21198317qk.LIZ(R.string.__res_0x7f11aa9d, 0);
            C20924616nh c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL();
            if (c20924616nhLJIILLIIL != null) {
                c20924616nhLJIILLIIL.LJIIIZ("random_click");
                return;
            }
            return;
        }
        C210030170v.d.getClass();
        if (!C210031170w.LIZIZ()) {
            Context context = getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                C176G c176g = RandomPKCheckFragment.Companion;
                RandomMatchCheckSource randomMatchCheckSource = RandomMatchCheckSource.PKUserListFragment;
                Boolean bool = Boolean.FALSE;
                c176g.getClass();
                C176G.LIZ(randomMatchCheckSource, null, bool, "").show(supportFragmentManager, "random_pk_check_fragment");
                return;
            }
        }
        vV().nl1("pk_banner");
    }

    @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        String str;
        int iOrdinal;
        C176S c176s;
        AnonymousClass1776 anonymousClass1776 = this.s;
        Fragment fragment = null;
        if (anonymousClass1776 != null) {
            fragment = anonymousClass1776.getFragment(((ViewPager) _$_findCachedViewById(R.id.zef)).getCurrentItem());
        }
        if (!(fragment instanceof C176S) || (c176s = (C176S) fragment) == null || (str = c176s.e) == null) {
            str = "0";
        }
        if (this.f4380t) {
            C176O.ol1(vV(), str, "refresh", IRivalRankRecommendResponse.LoadType.All.ordinal());
        } else {
            C176O c176oVV = vV();
            IRivalRankRecommendResponse.LoadType loadType = IRivalRankRecommendResponse.LoadType.All;
            if (C20951316s0.LIZ(loadType.ordinal(), str)) {
                iOrdinal = IRivalRankRecommendResponse.LoadType.OnlyCommonPanel.ordinal();
            } else {
                iOrdinal = loadType.ordinal();
            }
            C176R.al1(c176oVV, iOrdinal, "refresh", str, 8);
        }
        C20955616sh c20955616shLJJJLIIL = C20901916k2.LJJJLIIL();
        if (c20955616shLJJJLIIL != null) {
            c20955616shLJJJLIIL.LIZLLL++;
        }
    }

    public final void AV() throws JSONException {
        IRivalRankRecommendResponse iRivalRankRecommendResponse;
        C210175176k second;
        C176O c176oVV = vV();
        c176oVV.getClass();
        c176oVV.r = System.currentTimeMillis();
        c176oVV.f4377m = true;
        C176Q c176qHl1 = c176oVV.hl1();
        if (c176qHl1 != null) {
            Pair<String, C210175176k> value = c176oVV.f4375X.getValue();
            if (value != null && (second = value.getSecond()) != null) {
                iRivalRankRecommendResponse = second.LIZJ;
            } else {
                iRivalRankRecommendResponse = null;
            }
            c176qHl1.LIZ(iRivalRankRecommendResponse, true, c176oVV.pl1(), c176oVV.h, c176oVV.i, c176oVV.ql1(), c176oVV.j, c176oVV.D);
        }
        IRivalPopInfo value2 = vV().T.getValue();
        if (value2 != null) {
            String key = value2.getKey();
            String lynxData = value2.getLynxData();
            if (this.f4380t && key != null && !StringsKt__StringsKt.isBlank(key) && lynxData != null && !StringsKt__StringsKt.isBlank(lynxData)) {
                Preference preference = AnonymousClass1768.LJ;
                KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
                if (!Intrinsics.areEqual(preference.getValue(null, kPropertyArr[3]), key)) {
                    Context context = getContext();
                    if (context != null) {
                        C21000716zy c21000716zy = C21000716zy.LIZ;
                        c21000716zy.getClass();
                        String str = (String) C21000716zy.LJIJJ.getValue(c21000716zy, C21000716zy.LIZIZ[18]);
                        if (!TextUtils.isEmpty(str)) {
                            C21142817hn c21142817hnW7 = ((InterfaceC210086172z) C1486800ogV.LIZ(C17AI.class)).W7(context, new C1641610siC(str).LIZJ(), null);
                            this.D = c21142817hnW7;
                            if (c21142817hnW7 != null) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("type", "main_pop_info");
                                jSONObject.put("data", lynxData);
                                C17NE<?> c17neM8 = c21142817hnW7.m8();
                                if (c17neM8 != null) {
                                    c17neM8.sendJsEvent("H5_webcastNotification", jSONObject);
                                }
                            }
                            C17MJ c17mj = this.D;
                            if (c17mj != null) {
                                c17mj.CQ(new AObjectS521S0100000_43(this, 117));
                            }
                        }
                    }
                    Intrinsics.checkNotNullParameter(key, "<set-?>");
                    preference.setValue(null, kPropertyArr[3], key);
                }
            }
        }
    }

    @Override // X.AnonymousClass1784
    public final void le() {
        String str;
        String strLJIIZILJ;
        String str2;
        C176O c176oVV = vV();
        c176oVV.a = !c176oVV.a;
        IGroupRivals iGroupRivals = c176oVV.M;
        if (iGroupRivals != null) {
            c176oVV.Al1(iGroupRivals, c176oVV.l);
        }
        if (c176oVV.hl1() != null) {
            boolean z = c176oVV.a;
            if (c176oVV.D) {
                str = "season_rank";
            } else {
                str = "pk";
            }
            HashMap map = new HashMap();
            map.put("source", str);
            map.put("anchor_connect_status", "0");
            C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
            if (c20900016jjLJJJJZI != null) {
                strLJIIZILJ = c20900016jjLJJJJZI.LJIIZILJ();
            } else {
                strLJIIZILJ = "";
            }
            map.put("room_status", strLJIIZILJ);
            if (z) {
                str2 = "more";
            } else {
                str2 = "close";
            }
            map.put("click_type", str2);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_more_mutual_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C210174176j value;
        C210174176j value2;
        InterfaceC1702506eq interfaceC1702506eq;
        AnonymousClass1788 anonymousClass1788;
        super.onDestroyView();
        InterfaceC20885016hJ.LIZ.getClass();
        C20885116hK.d.getClass();
        C20885116hK c20885116hKLIZ = C20885316hM.LIZ(null);
        if (c20885116hKLIZ != null && (interfaceC1702506eq = (InterfaceC1702506eq) c20885116hKLIZ.c.LIZ(c20885116hKLIZ, C20885116hK.e[1])) != null && (anonymousClass1788 = (AnonymousClass1788) interfaceC1702506eq.getValue()) != null) {
            anonymousClass1788.hb();
        }
        this.r.dispose();
        C17MJ c17mj = this.D;
        if (c17mj != null) {
            c17mj.dispose();
        }
        C17MI c17mi = this.k;
        if (c17mi != null) {
            c17mi.dispose();
        }
        C210166176b.s.getClass();
        C210166176b c210166176bLIZIZ = C20877716g8.LIZIZ();
        if (c210166176bLIZIZ != null) {
            c210166176bLIZIZ.Zk1(getContext());
            InterfaceC1702406ep<C210174176j> interfaceC1702406epBl1 = c210166176bLIZIZ.bl1();
            if (interfaceC1702406epBl1 != null && (value2 = interfaceC1702406epBl1.getValue()) != null) {
                value2.LIZJ("close");
            }
            InterfaceC1702406ep<C210174176j> interfaceC1702406epBl12 = c210166176bLIZIZ.bl1();
            if (interfaceC1702406epBl12 != null && (value = interfaceC1702406epBl12.getValue()) != null) {
                value.LJIIJJI("live");
            }
        }
        C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
        if (c20926216nxLJIIJJI != null) {
            c20926216nxLJIIJJI.LIZJ = "live_pk_icon";
        }
        if (this.w != null) {
            Handler handler = (Handler) this.x.getValue();
            ARunnableS379S0100000_43 aRunnableS379S0100000_43 = this.w;
            Intrinsics.checkNotNull(aRunnableS379S0100000_43);
            QmiHandler.removeCallbacks2(handler, aRunnableS379S0100000_43);
        }
        ((LinkedHashMap) this.c).clear();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // X.InterfaceC210194177d
    public final void Wt(boolean z) {
        InterfaceC210194177d interfaceC210194177d = this.q;
        if (interfaceC210194177d != null) {
            interfaceC210194177d.Wt(z);
        }
    }

    @Override // X.InterfaceC210188176x
    public final void onCancel(IRoom iRoom) {
        vV().onCancel(iRoom);
    }

    @Override // X.InterfaceC210194177d
    public final void onUpdate(int i) {
        InterfaceC210194177d interfaceC210194177d = this.q;
        if (interfaceC210194177d != null) {
            interfaceC210194177d.onUpdate(i);
        }
    }

    @Override // X.InterfaceC210188176x
    public final boolean isRequesting(IRoom iRoom) {
        return vV().isRequesting(iRoom);
    }

    public final boolean xV(boolean z) {
        return uV(vV().x, z);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        IPkSubTabKey key;
        IPkSubTab iPkSubTab;
        C176O c176oVV = vV();
        List<? extends IPkSubTab> list = c176oVV.H;
        if (list != null && (iPkSubTab = (IPkSubTab) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
            key = iPkSubTab.getKey();
        } else {
            key = null;
        }
        c176oVV.yl1(key);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void BV(boolean z) {
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout;
        if (this.w != null) {
            Handler handler = (Handler) this.x.getValue();
            ARunnableS379S0100000_43 aRunnableS379S0100000_43 = this.w;
            Intrinsics.checkNotNull(aRunnableS379S0100000_43);
            QmiHandler.removeCallbacks2(handler, aRunnableS379S0100000_43);
        }
        if (z) {
            ARunnableS379S0100000_43 aRunnableS379S0100000_432 = new ARunnableS379S0100000_43(this, 21);
            ((Handler) this.x.getValue()).postDelayed(aRunnableS379S0100000_432, 700L);
            this.w = aRunnableS379S0100000_432;
            return;
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id.tf4);
        if (liveDoubleColorBallAnimationView != null) {
            liveDoubleColorBallAnimationView.setVisibility(4);
        }
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout2 = (PkInviteUserListRefreshLayout) _$_findCachedViewById(R.id.zl0);
        if (pkInviteUserListRefreshLayout2 == null || !pkInviteUserListRefreshLayout2.isRefreshing() || (pkInviteUserListRefreshLayout = (PkInviteUserListRefreshLayout) _$_findCachedViewById(R.id.zl0)) == null) {
            return;
        }
        pkInviteUserListRefreshLayout.stopRefresh();
    }

    @Override // X.C177Y
    public final C176S Ze(IPkSubTab tab) {
        String activityId;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(tab, "tab");
        int iLIZ = AnonymousClass1775.LIZ(tab.getKey());
        String name = tab.getName();
        if (name == null) {
            name = "";
        }
        IPkSubTabKey key = tab.getKey();
        if (key == null || (activityId = key.getActivityId()) == null) {
            activityId = "0";
        }
        boolean z = this.f4380t;
        IPkSubTabKey key2 = tab.getKey();
        if (key2 != null) {
            numValueOf = Integer.valueOf(key2.getInviteType());
        } else {
            numValueOf = null;
        }
        AnonymousClass1792 anonymousClass1792 = this.n;
        DataCenter dataCenter = this.o;
        C176O inviteListener = vV();
        Intrinsics.checkNotNullParameter(inviteListener, "inviteListener");
        C176S c176s = new C176S(inviteListener);
        c176s.n = anonymousClass1792;
        c176s.o = dataCenter;
        c176s.f = iLIZ;
        c176s.h = numValueOf;
        c176s.e = activityId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadType-");
        sb.append(iLIZ);
        sb.append("-actId-");
        sb.append(activityId);
        sb.append('-');
        sb.append(name);
        sb.append('-');
        sb.append(z);
        c176s.g = StringBuilderCache.release(sb);
        c176s.p = this;
        c176s.s = z;
        return c176s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        if (r3 != false) goto L9;
     */
    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setUserVisibleHint(boolean r3) {
        /*
            r2 = this;
            super.setUserVisibleHint(r3)
            boolean r0 = r2.j
            if (r0 == 0) goto L36
            if (r3 == 0) goto L39
            X.1792 r0 = r2.n
            if (r0 == 0) goto L10
            r0.LIZJ()
        L10:
            r0 = 0
            r2.j = r0
        L13:
            X.16nx r1 = X.C20901916k2.LJIIJJI()
            if (r1 == 0) goto L1d
            java.lang.String r0 = "pk_banner"
            r1.LIZIZ = r0
        L1d:
            X.16g8 r0 = X.C210166176b.s
            r0.getClass()
            X.176b r0 = X.C20877716g8.LIZIZ()
            if (r0 == 0) goto L35
            kotlin.Lazy r0 = r0.i
            java.lang.Object r0 = r0.getValue()
            X.175z r0 = (X.C210164175z) r0
            if (r0 == 0) goto L35
            r0.LJ()
        L35:
            return
        L36:
            if (r3 == 0) goto L39
            goto L13
        L39:
            X.16g8 r0 = X.C210166176b.s
            r0.getClass()
            X.176b r0 = X.C20877716g8.LIZIZ()
            if (r0 == 0) goto L35
            kotlin.Lazy r0 = r0.i
            java.lang.Object r0 = r0.getValue()
            X.175z r0 = (X.C210164175z) r0
            if (r0 == 0) goto L35
            r0.LIZJ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C176P.setUserVisibleHint(boolean):void");
    }

    public final View zV(String str) {
        TextView textView = new TextView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, UtilityKotlinExtentionsKt.LJIIJ(28)));
        textView.setGravity(17);
        if (vV().sl1()) {
            textView.setTextSize(1, 13.0f);
            textView.setTextColor(ResourcesCompat.getColorStateList(textView.getContext().getResources(), R.color.__res_0x7f062188, null));
            textView.setPadding(UtilityKotlinExtentionsKt.LJIIJ(0), 0, UtilityKotlinExtentionsKt.LJIIJ(0), 0);
        } else {
            textView.setTextAppearance(textView.getContext(), R.style.__res_0x7f1204fd);
            textView.setBackgroundResource(R.drawable.__res_0x7f08713a);
            textView.setPadding(UtilityKotlinExtentionsKt.LJIIJ(12), 0, UtilityKotlinExtentionsKt.LJIIJ(12), 0);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView, new ATListenerS648S0100000_43(this, 2));
        textView.setText(str);
        return textView;
    }

    public final boolean uV(IRivalsExtra iRivalsExtra, boolean z) {
        if (iRivalsExtra == null || !iRivalsExtra.isHitPunish()) {
            return true;
        }
        IRoom iRoomBl1 = vV().bl1();
        if ((iRoomBl1 == null || !iRoomBl1.isLiveTypeAudio()) && z) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - this.C >= 2000) {
                this.C = jElapsedRealtime;
                C21198317qk.LIZIZ(iRivalsExtra.getPunishTip(), 0);
            }
        }
        return false;
    }

    public final boolean CV(String str, String str2) {
        PluginProperty pluginProperty = new PluginProperty(str, Boolean.FALSE);
        T tLIZ = pluginProperty.LIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(tLIZ, bool)) {
            return false;
        }
        View view = this.u;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.u;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS265S0000000_43(1));
        }
        TextView textView = this.v;
        if (textView != null) {
            textView.setText(str2);
        }
        Observable<Long> observableTimer = Observable.timer(3L, TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.r.add(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 191), 387)));
        C289910BHu.LJ(pluginProperty, bool);
        return true;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        IPerformanceManager iPerformanceManager;
        Pair<String, C210175176k> pairLIZ;
        Pair<String, C210175176k> pairLIZ2;
        Pair<String, C210175176k> pairLIZ3;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1702506eq interfaceC1702506eq;
        AnonymousClass1788 anonymousClass1788;
        Integer numValueOf;
        InterfaceC20941316qO linkUserCenter;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C20955616sh c20955616shLJJJLIIL = C20901916k2.LJJJLIIL();
        if (c20955616shLJJJLIIL != null) {
            c20955616shLJJJLIIL.LIZIZ = System.currentTimeMillis();
            c20955616shLJJJLIIL.LIZLLL = 0;
        }
        C177S c177s = this.p;
        if (c177s != null) {
            c177s.LIZJ();
        }
        ((LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id.tf4)).setVisibility(4);
        ((LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id.uf3)).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.tfu), new ACListenerS80S0100000_43(this, 84));
        ((PkInviteUserListRefreshLayout) _$_findCachedViewById(R.id.zl0)).setCallBack(new PkInviteUserListRefreshLayout.CallBack() { // from class: X.176i
            /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
            @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.CallBack
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean canChildScrollUp(android.view.MotionEvent r9) {
                /*
                    r8 = this;
                    X.176P r4 = r8.LIZ
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
                    r3 = 2131404235(0x7f0aa5cb, float:1.842943E38)
                    android.view.View r0 = r4._$_findCachedViewById(r3)
                    androidx.viewpager.widget.ViewPager r0 = (androidx.viewpager.widget.ViewPager) r0
                    androidx.viewpager.widget.PagerAdapter r2 = r0.getAdapter()
                    boolean r0 = r2 instanceof X.AnonymousClass1776
                    r1 = 0
                    if (r0 == 0) goto Lab
                    X.1776 r2 = (X.AnonymousClass1776) r2
                    if (r2 == 0) goto Lab
                    android.view.View r0 = r4._$_findCachedViewById(r3)
                    androidx.viewpager.widget.ViewPager r0 = (androidx.viewpager.widget.ViewPager) r0
                    int r0 = r0.getCurrentItem()
                    androidx.fragment.app.Fragment r7 = r2.getFragment(r0)
                L29:
                    boolean r0 = r7 instanceof X.C176S
                    if (r0 == 0) goto La9
                    X.176S r7 = (X.C176S) r7
                L2f:
                    r3 = 0
                    r6 = 1
                    r5 = 0
                    if (r7 == 0) goto L6c
                    java.lang.String r0 = "motionEvent"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    r2 = 2131391789(0x7f0a752d, float:1.8404187E38)
                    android.view.View r0 = r7._$_findCachedViewById(r2)
                    androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
                    if (r0 == 0) goto L48
                    androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r0.getLayoutManager()
                L48:
                    boolean r0 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
                    if (r0 == 0) goto L56
                    androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
                    if (r1 == 0) goto L56
                    int r0 = r1.findFirstVisibleItemPosition()
                    if (r0 > 0) goto La8
                L56:
                    android.view.View r0 = r7._$_findCachedViewById(r2)
                    android.view.ViewGroup r0 = (android.view.ViewGroup) r0
                    if (r0 == 0) goto L6c
                    android.view.View r0 = r0.getChildAt(r5)
                    if (r0 == 0) goto L6c
                    float r0 = r0.getY()
                    int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                    if (r0 != 0) goto La8
                L6c:
                    r0 = 2131364565(0x7f0a0ad5, float:1.834897E38)
                    android.view.View r0 = r4._$_findCachedViewById(r0)
                    float r0 = r0.getY()
                    int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                    if (r0 < 0) goto La8
                    if (r9 == 0) goto Lae
                    float r2 = r9.getX()
                    float r3 = r9.getY()
                    int r0 = r9.getAction()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    if (r0 == 0) goto Laf
                    int r1 = r0.intValue()
                    r0 = 2
                    if (r1 != r0) goto Laf
                    float r0 = r4.f
                    float r2 = r2 - r0
                    float r0 = r4.g
                    float r3 = r3 - r0
                    float r1 = java.lang.Math.abs(r2)
                    float r0 = java.lang.Math.abs(r3)
                    int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                    if (r0 <= 0) goto Lb3
                La8:
                    return r6
                La9:
                    r7 = r1
                    goto L2f
                Lab:
                    r7 = r1
                    goto L29
                Lae:
                    r2 = 0
                Laf:
                    r4.f = r2
                    r4.g = r3
                Lb3:
                    r6 = 0
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C210173176i.canChildScrollUp(android.view.MotionEvent):boolean");
            }
        });
        ((PkInviteUserListRefreshLayout) _$_findCachedViewById(R.id.zl0)).setFirstView(_$_findCachedViewById(R.id.a06));
        ((PkInviteUserListRefreshLayout) _$_findCachedViewById(R.id.zl0)).setOnRefreshListener(this);
        ((TabLayout) _$_findCachedViewById(R.id._0tf_res_0x7f0aae86)).addOnTabSelectedListener(this);
        ((ViewPager) _$_findCachedViewById(R.id.zef)).addOnPageChangeListener(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.zef), new ATListenerS648S0100000_43(this, 0));
        ((PkRandomView) _$_findCachedViewById(R.id.tfq)).setListener(this);
        vV().f4373J.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 77));
        vV().P.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 79));
        vV().I.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 81));
        vV().f4374O.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 83));
        vV().f4375X.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 85));
        vV().R.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 86));
        vV().S.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 9));
        vV().Q.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 87));
        vV().f4376Y.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 67));
        ((RecyclerView) _$_findCachedViewById(R.id._0ya_res_0x7f0aaf4c)).setLayoutManager(new FixedForAppBarLayoutManager(getContext()));
        ((PkItemExposeRecyclerView) _$_findCachedViewById(R.id._0ya_res_0x7f0aaf4c)).setInviteIconPanelType("PK");
        C849740XEz c849740XEz = new C849740XEz();
        c849740XEz.LLLLJI(AnonymousClass1779.class, new C0XF0<AnonymousClass1779, C177K>() { // from class: X.176n
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d21, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C177K(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, AnonymousClass1779 anonymousClass1779) {
                String string;
                C177K holder = (C177K) viewHolder;
                AnonymousClass1779 item = anonymousClass1779;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                CharSequence charSequence = item.LIZ;
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    string = "";
                }
                holder.b = string;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.title).setVisibility(0);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.title)).setText(item.LIZ);
            }
        });
        c849740XEz.LLLLJI(C178J.class, new C210185176u());
        AnonymousClass1792 anonymousClass1792 = this.n;
        DataCenter dataCenter = this.o;
        Intrinsics.checkNotNull(dataCenter);
        c849740XEz.LLLLJI(C210148175j.class, new C176X(anonymousClass1792, this, dataCenter, this.f4380t, 16));
        c849740XEz.LLLLJI(C177W.class, new C0XF0<C177W, AnonymousClass1777>(this) { // from class: X.176h
            public final AnonymousClass1784 b;

            {
                Intrinsics.checkNotNullParameter(this, "listener");
                this.b = this;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new AnonymousClass1777(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cbe, parent, false), this.b);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C177W c177w) {
                AnonymousClass1777 holder = (AnonymousClass1777) viewHolder;
                C177W item = c177w;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                boolean z = item.LIZIZ;
                String strLJJIII = item.LIZ;
                if (z) {
                    TextView textView = holder.a;
                    if (TextUtils.isEmpty(strLJJIII)) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a52c);
                    }
                    textView.setText(strLJJIII);
                    holder.b.setRotationX(180.0f);
                } else {
                    TextView textView2 = holder.a;
                    if (TextUtils.isEmpty(strLJJIII)) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a52d);
                    }
                    textView2.setText(strLJJIII);
                    holder.b.setRotationX(0.0f);
                }
                holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id._0ya_res_0x7f0aaf4c)).setAdapter(c849740XEz);
        this.e = c849740XEz;
        vV().U.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 68));
        vV().V.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 69));
        vV().N.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 70));
        vV().W.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 71));
        RxUtilKt.LIZIZ(vV().K.subscribe(new AActionS602S0100000_43(this, 27)), this.r);
        C176O c176oVV = vV();
        DataCenter dataCenter2 = this.o;
        String posStr = this.d;
        String guideType = this.y;
        String toUserGroup = this.z;
        String source = this.A;
        boolean z = this.f4380t;
        c176oVV.getClass();
        Intrinsics.checkNotNullParameter(posStr, "posStr");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(toUserGroup, "toUserGroup");
        Intrinsics.checkNotNullParameter(source, "source");
        c176oVV.r = System.currentTimeMillis();
        c176oVV.n = dataCenter2;
        c176oVV.h = guideType;
        c176oVV.i = toUserGroup;
        c176oVV.j = source;
        C210166176b c210166176bDl1 = C176R.dl1();
        if (c210166176bDl1 != null) {
            c210166176bDl1.q = new C176Q(dataCenter2);
        }
        InterfaceC210069172i interfaceC210069172iLJJIZ = C20901916k2.LJJIZ();
        if (interfaceC210069172iLJJIZ != null && (linkUserCenter = interfaceC210069172iLJJIZ.getLinkUserCenter()) != null) {
            linkUserCenter.LJIJ((C20868316ec) c176oVV.s.getValue());
        }
        Pair pairLIZ4 = C183P.LIZ(new AObjectS46S0000000_43(279));
        C210030170v c210030170v = (C210030170v) pairLIZ4.getFirst();
        Disposable disposable = (Disposable) pairLIZ4.getSecond();
        c210030170v.Zk1().setValue(Boolean.valueOf(AnonymousClass1768.LIZJ()));
        C183Q.LIZ("random_check_data_context", c210030170v);
        c176oVV.c.add(disposable);
        c176oVV.c.add(c210030170v.al1().onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c176oVV, 263), 517)));
        c176oVV.D = z;
        if (z) {
            C176O.ol1(c176oVV, "0", "init", IRivalRankRecommendResponse.LoadType.All.ordinal());
        } else {
            C210166176b.s.getClass();
            C210166176b c210166176bLIZIZ = C20877716g8.LIZIZ();
            if (c210166176bLIZIZ != null) {
                Disposable disposableSubscribe2 = c210166176bLIZIZ.al1().onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c176oVV, 264), 518));
                if (disposableSubscribe2 != null) {
                    c176oVV.c.add(disposableSubscribe2);
                }
                InterfaceC1616790s4A interfaceC1616790s4A = (InterfaceC1616790s4A) c210166176bLIZIZ.n.LIZ(c210166176bLIZIZ, C210166176b.f4389t[4]);
                if (interfaceC1616790s4A != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c176oVV, 265), 519))) != null) {
                    c176oVV.c.add(disposableSubscribe);
                }
            }
            if (StringsKt__StringsKt.isBlank(posStr)) {
                C210174176j c210174176jFl1 = C176R.fl1();
                if (c210174176jFl1 != null && (pairLIZ3 = c210174176jFl1.LIZ(IRivalRankRecommendResponse.LoadType.Other.ordinal(), "0")) != null) {
                    c176oVV.A = true;
                    c176oVV.il1(IRivalRankRecommendResponse.LoadType.Other.ordinal(), new AObjectS345S0200000_43(c176oVV, pairLIZ3, 27));
                } else {
                    C210174176j c210174176jFl12 = C176R.fl1();
                    if (c210174176jFl12 == null || !c210174176jFl12.LJI(IRivalRankRecommendResponse.LoadType.Other.ordinal(), "0")) {
                        C176R.al1(c176oVV, IRivalRankRecommendResponse.LoadType.Other.ordinal(), "init", null, 12);
                    }
                }
            } else {
                C176R.al1(c176oVV, IRivalRankRecommendResponse.LoadType.Other.ordinal(), "init", posStr, 8);
            }
            C210174176j c210174176jFl13 = C176R.fl1();
            if (c210174176jFl13 != null && (pairLIZ2 = c210174176jFl13.LIZ(IRivalRankRecommendResponse.LoadType.OnlyFollowRivals.ordinal(), "0")) != null) {
                c176oVV.z = true;
                c176oVV.il1(IRivalRankRecommendResponse.LoadType.OnlyFollowRivals.ordinal(), new AObjectS345S0200000_43(c176oVV, pairLIZ2, 26));
            } else {
                C210174176j c210174176jFl14 = C176R.fl1();
                if (c210174176jFl14 == null || !c210174176jFl14.LJI(IRivalRankRecommendResponse.LoadType.OnlyFollowRivals.ordinal(), "0")) {
                    C176R.al1(c176oVV, IRivalRankRecommendResponse.LoadType.OnlyFollowRivals.ordinal(), "init", null, 12);
                }
            }
            C210174176j c210174176jFl15 = C176R.fl1();
            if (c210174176jFl15 != null && (pairLIZ = c210174176jFl15.LIZ(IRivalRankRecommendResponse.LoadType.OnlyRecommendRivals.ordinal(), "0")) != null) {
                c176oVV.y = true;
                c176oVV.wl1(pairLIZ);
            } else {
                C210174176j c210174176jFl16 = C176R.fl1();
                if (c210174176jFl16 == null || !c210174176jFl16.LJI(IRivalRankRecommendResponse.LoadType.OnlyRecommendRivals.ordinal(), "0")) {
                    C176R.al1(c176oVV, IRivalRankRecommendResponse.LoadType.OnlyRecommendRivals.ordinal(), "init", null, 12);
                }
            }
            C21000716zy c21000716zy = C21000716zy.LIZ;
            c21000716zy.getClass();
            if (((Boolean) C21000716zy.LJJIII.getValue(c21000716zy, C21000716zy.LIZIZ[25])).booleanValue() && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                iPerformanceManager.monitorPerformance("revlink_main_panel_open");
                iPerformanceManager.onModuleStart("revlink_main_panel", null);
            }
        }
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.history_tips_container);
        this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_b_res_0x7f0a0c4b);
        Context context = getContext();
        if (context != null) {
            IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
            if (currentUser != null) {
                numValueOf = Integer.valueOf(currentUser.getSecret());
            } else {
                numValueOf = null;
            }
            if (numValueOf != null && numValueOf.intValue() == 1) {
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.upc);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setVisibility(0);
                }
                String strLIZ = C20887816hl.LIZ.LIZ();
                if (!TextUtils.isEmpty(strLIZ)) {
                    TextView textView = (TextView) _$_findCachedViewById(R.id.upc);
                    String str = String.format(strLIZ, Arrays.copyOf(new Object[]{context.getString(R.string.__res_0x7f118dc9)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView.setText(str);
                }
            } else {
                _$_findCachedViewById(R.id.upc).setVisibility(8);
            }
        }
        InterfaceC20885016hJ.LIZ.getClass();
        C20885116hK.d.getClass();
        C20885116hK c20885116hKLIZ = C20885316hM.LIZ(null);
        if (c20885116hKLIZ != null && (interfaceC1702506eq = (InterfaceC1702506eq) c20885116hKLIZ.c.LIZ(c20885116hKLIZ, C20885116hK.e[1])) != null && (anonymousClass1788 = (AnonymousClass1788) interfaceC1702506eq.getValue()) != null) {
            anonymousClass1788.kf();
        }
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        anonymousClass1701.getClass();
        if (!((Boolean) AnonymousClass1701.LJIILJJIL.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[12])).booleanValue() || !CV("pk_history_has_show", "可在这里查看PK记录并发表评价")) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jb1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086325));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setRotation(180.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = C1621630sBy.LIZJ(12.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = C1621630sBy.LIZJ(6.0f);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = C1621630sBy.LIZJ(40.0f);
            }
            TextView textView2 = this.v;
            if (textView2 != null) {
                textView2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086328));
            }
            TextView textView3 = this.v;
            if (textView3 != null) {
                textView3.setTextColor(C1621630sBy.LJ(R.color.white));
            }
            if (anonymousClass1701.LIZJ()) {
                CV("pk_reserve_has_show", "可在这里查看PK邀约记录");
            }
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.amu);
        if (view_$_findCachedViewById2 != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(view_$_findCachedViewById2, true);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.ana);
        if (view_$_findCachedViewById3 != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(view_$_findCachedViewById3, false);
        }
        PKRankUnlockView pKRankUnlockView = (PKRankUnlockView) _$_findCachedViewById(R.id.ana);
        if (pKRankUnlockView != null) {
            pKRankUnlockView.setOnRandomMatchBtnClick(new AObjectS521S0100000_43(this, 110));
        }
        PKRankRandomMatchView pKRankRandomMatchView = (PKRankRandomMatchView) _$_findCachedViewById(R.id.tfr);
        if (pKRankRandomMatchView != null) {
            pKRankRandomMatchView.setOnRandomMatchBtnClick(new AObjectS521S0100000_43(this, 111));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3be3, viewGroup, false);
    }

    public final void wV(String guideType, String toUserGroup, String source) {
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(toUserGroup, "toUserGroup");
        Intrinsics.checkNotNullParameter(source, "source");
        this.y = guideType;
        this.z = toUserGroup;
        this.A = source;
    }

    @Override // X.InterfaceC210188176x
    public final void onInvite(IRoom iRoom, int i, IRivalExtraInfo iRivalExtraInfo, int i2, IBattleRival iBattleRival, List list, int i3, int i4, String str, HashMap logMap, Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        vV().vl1(iRoom, i, iRivalExtraInfo, i2, iBattleRival, list, i3, i4, str, logMap, zBooleanValue);
        C20951316s0.LIZIZ("live_link_last_invite_source", "pk_banner");
    }
}
