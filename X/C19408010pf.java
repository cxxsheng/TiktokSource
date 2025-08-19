package X;

import android.animation.AnimatorSet;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntriesScrollBar;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntriesScrollView;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.DiamondCardEntryUtils;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.ProfileCardEntryServiceManger;
import com.ss.android.ugc.aweme.profile.cardentry.api.CardEntryAutoSortCountApi;
import com.ss.android.ugc.aweme.profile.cardentry.service.ICardEntryAutoSortCountService;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotOptExp;
import com.ss.android.ugc.aweme.profile.experiment.CardEntryLeakFix;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt;
import com.ss.android.ugc.aweme.profile.panda.root.PandaBaseRoot;
import com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.10pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19408010pf extends C10TV implements Observer<PandaEventViewModel.PageVisibleChangedEvent>, ByteXGenericLifecycleObserver {
    public User e;
    public CardEntriesScrollView f;
    public LinearLayout g;
    public CardEntryManager h;
    public C19409210pr i;
    public CardEntriesScrollBar j;
    public boolean k;
    public AnimatorSet l;

    /* renamed from: m, reason: collision with root package name */
    public C856600XcF f3955m;
    public boolean n;
    public View o;
    public PandaEventViewModel.PageVisibleChangedEvent p;
    public boolean q;
    public final String d = "PandaCardEntriesService";
    public final RunnableC19403810oz r = new Runnable() { // from class: X.10oz
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            boolean zCanScrollHorizontally;
            CardEntriesScrollView cardEntriesScrollView;
            C19408010pf c19408010pf = this.a;
            CardEntriesScrollView cardEntriesScrollView2 = c19408010pf.f;
            if (cardEntriesScrollView2 != null) {
                zCanScrollHorizontally = cardEntriesScrollView2.canScrollHorizontally(-1);
            } else {
                zCanScrollHorizontally = false;
            }
            if (zCanScrollHorizontally || ((cardEntriesScrollView = c19408010pf.f) != null && cardEntriesScrollView.canScrollHorizontally(1))) {
                C10U2 c10u2LIZJ = this.a.LJJJJIZL().LIZJ();
                if (!c10u2LIZJ.LJI && !c10u2LIZJ.LJIIIIZZ) {
                    DiamondCardEntryUtils.LIZ.getClass();
                    if (!DiamondCardEntryUtils.LIZJ()) {
                        AnimatorSet animatorSet = this.a.l;
                        if (animatorSet != null) {
                            animatorSet.start();
                        }
                        this.a.f3955m = null;
                        DiamondCardEntryUtils.LJ();
                        return;
                    }
                }
            }
            C856600XcF c856600XcF = this.a.f3955m;
            if (c856600XcF != null) {
                c856600XcF.LIZJ();
            }
        }
    };

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0777  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x081e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ef  */
    /* JADX WARN: Type inference failed for: r1v49, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r2v28, types: [T, X.10pq] */
    @Override // X.C10TV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJZ(com.ss.android.ugc.aweme.profile.model.User r29) {
        /*
            Method dump skipped, instructions count: 2214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19408010pf.LJJJZ(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LJJIIZI();
        CardEntryManager cardEntryManager = this.h;
        if (cardEntryManager != null) {
            ProfileDotManager profileDotManager = ProfileDotManager.a;
            InterfaceC854850XYq interfaceC854850XYq = (InterfaceC854850XYq) cardEntryManager.f11793t.getValue();
            profileDotManager.getClass();
            ProfileDotManager.LLIIIZ("card_entry", interfaceC854850XYq);
            EventBusWrapper.unregister(cardEntryManager);
        }
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        AnimatorSet animatorSet = this.l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.l = null;
        CardEntriesScrollView cardEntriesScrollView = this.f;
        if (cardEntriesScrollView != null) {
            TimonTransmit.android_view_View_removeCallbacks(cardEntriesScrollView, this.r);
        }
        CardEntriesScrollView cardEntriesScrollView2 = this.f;
        if (cardEntriesScrollView2 != null) {
            C19412510qO c19412510qO = cardEntriesScrollView2.c;
            ((HashSet) c19412510qO.LIZIZ.LIZJ).clear();
            C19407810pd c19407810pd = c19412510qO.LIZIZ;
            c19407810pd.LIZ = -1;
            c19407810pd.LIZIZ = -1;
        }
        CardEntryManager cardEntryManager = this.h;
        if (cardEntryManager != null) {
            cardEntryManager.LIZ();
        }
        LinearLayout linearLayout = this.g;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        this.e = null;
    }

    public final CardEntryManager LJJLJ(IProfileCardEntryView.CardAppearance cardAppearance) {
        CardEntryManager cardEntryManager = new CardEntryManager(cardAppearance);
        if (ProfileDotOptExp.LIZ()) {
            ProfileDotManager.a.LJZL("card_entry", (InterfaceC854850XYq) cardEntryManager.f11793t.getValue());
            EventBusWrapper.register(cardEntryManager);
        }
        PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = this.p;
        if (pageVisibleChangedEvent != null && pageVisibleChangedEvent.isVisible()) {
            this.q = true;
        }
        cardEntryManager.b = LJJJJIZL();
        CardEntriesScrollView cardEntriesScrollView = this.f;
        if (cardEntriesScrollView != null) {
            cardEntriesScrollView.setOnScrollChangeListener(new InterfaceC19415410qr() { // from class: X.10pc
                @Override // X.InterfaceC19415410qr
                public final void LIZ(C19407810pd cardEntryScrollViewStatus) {
                    String string;
                    AbstractC19412610qP abstractC19412610qP;
                    String uid;
                    Intrinsics.checkNotNullParameter(cardEntryScrollViewStatus, "cardEntryScrollViewStatus");
                    CardEntryManager cardEntryManager2 = this.LIZ.h;
                    if (cardEntryManager2 != null) {
                        int i = cardEntryScrollViewStatus.LIZ;
                        int i2 = cardEntryScrollViewStatus.LIZIZ;
                        int size = ((ArrayList) cardEntryManager2.d).size();
                        int i3 = 0;
                        while (true) {
                            boolean z = true;
                            if (i3 >= size) {
                                break;
                            }
                            int iLJ = cardEntryManager2.LJ(i3);
                            if (i > i3 || i3 > i2) {
                                z = false;
                            }
                            cardEntryManager2.LJII(iLJ, z);
                            i3++;
                        }
                        if (cardEntryManager2.i) {
                            StringBuilder sb = new StringBuilder();
                            ArrayList arrayList = new ArrayList();
                            if (i <= i2) {
                                while (true) {
                                    int iLJ2 = cardEntryManager2.LJ(i);
                                    if (!((ArrayList) cardEntryManager2.u).contains(Integer.valueOf(i))) {
                                        sb.append(iLJ2);
                                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                    }
                                    arrayList.add(Integer.valueOf(i));
                                    if (i == i2) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                            cardEntryManager2.u = arrayList;
                            if (sb.length() > 0 && (uid = AccountProxyService.userService().getCurUser().getUid()) != null) {
                                ICardEntryAutoSortCountService iCardEntryAutoSortCountService = CardEntryAutoSortCountApi.LIZ;
                                sb.deleteCharAt(sb.length() - 1);
                                String string2 = sb.toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                CardEntryAutoSortCountApi.LIZIZ(uid, string2);
                            }
                        }
                    }
                    CardEntryManager cardEntryManager3 = this.LIZ.h;
                    if (cardEntryManager3 != null) {
                        Set<Integer> positions = cardEntryScrollViewStatus.LIZJ;
                        Intrinsics.checkNotNullParameter(positions, "positions");
                        HashSet hashSet = (HashSet) positions;
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            if (iIntValue >= ((ArrayList) cardEntryManager3.d).size()) {
                                try {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("positions = ");
                                    sb2.append(CollectionsKt___CollectionsKt.joinToString$default(hashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                                    sb2.append(", cardEntries = ");
                                    List<CardEntry> list = cardEntryManager3.d;
                                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                    Iterator it2 = ((ArrayList) list).iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(Integer.valueOf(((CardEntry) it2.next()).type));
                                    }
                                    sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                                    string = sb2.toString();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.car31", "gindouofboui", "java/lang/Exception", ProfileManager.VERSION);
                                    string = "";
                                }
                                EnsureManager.ensureNotReachHere(new RuntimeException(string), "CardEntryManager error");
                            } else {
                                CardEntry cardEntry = (CardEntry) ((ArrayList) cardEntryManager3.d).get(iIntValue);
                                IProfileCardEntryView iProfileCardEntryView = cardEntryManager3.c.get(cardEntry.type);
                                Boolean bool = cardEntryManager3.q.get(cardEntry);
                                Boolean bool2 = Boolean.TRUE;
                                if (!Intrinsics.areEqual(bool, bool2) && cardEntry.type == ProfileCardEntryServiceManger.CardType.EXPLORE_STORES.getType()) {
                                    cardEntryManager3.q.put(cardEntry, bool2);
                                    C415210G9s c415210G9s = new C415210G9s("profile_card_entry");
                                    Map<String, Object> map = c415210G9s.LIZJ;
                                    InterfaceC19408910po interfaceC19408910po = cardEntryManager3.o.get(iProfileCardEntryView);
                                    Object objLIZLLL = null;
                                    if (interfaceC19408910po != null) {
                                        C19408410pj c19408410pj = cardEntryManager3.p.get(iProfileCardEntryView);
                                        if ((iProfileCardEntryView instanceof AbstractC19412610qP) && (abstractC19412610qP = (AbstractC19412610qP) iProfileCardEntryView) != null) {
                                            abstractC19412610qP.getCardEntryViewImplA();
                                        }
                                        objLIZLLL = interfaceC19408910po.LIZLLL(c19408410pj, CardReportEvent.SHOW);
                                    }
                                    map.put("favoured_red_dot_show", objLIZLLL);
                                    PandaNetworkKt.LIZ(c415210G9s, PandaNetApi.RecordEnterProfile, AFLambdaS362S0000000_9.get$arr$(BuildConfig.VERSION_CODE));
                                }
                            }
                        }
                    }
                }
            });
        }
        return cardEntryManager;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Boolean boolValueOf;
        CardEntriesScrollView cardEntriesScrollView;
        C19408410pj c19408410pjLIZIZ;
        Map<String, Object> map;
        C19409210pr c19409210pr;
        C19408410pj c19408410pjLIZIZ2;
        Map<String, Object> map2;
        CardEntryManager cardEntryManager;
        Map<String, Object> map3;
        PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = (PandaEventViewModel.PageVisibleChangedEvent) obj;
        this.p = pageVisibleChangedEvent;
        if (pageVisibleChangedEvent != null) {
            boolean zIsVisible = pageVisibleChangedEvent.isVisible();
            int i = pageVisibleChangedEvent.pageChangeBySwipOrPage;
            if (zIsVisible && i == 0 && (cardEntryManager = this.h) != null) {
                Map<? extends String, ? extends Object> params = MapsKt__MapsKt.mapOf(TuplesKt.to("PARAM_AWEME", LJJIL().LJIIL), TuplesKt.to("PARAM_AWEME_ID", LJJIL().LJIILIIL));
                Intrinsics.checkNotNullParameter(params, "params");
                C19408410pj c19408410pjLIZIZ3 = cardEntryManager.LIZIZ(1);
                if (c19408410pjLIZIZ3 != null && (map3 = c19408410pjLIZIZ3.LJ) != null) {
                    map3.putAll(params);
                }
            }
            if (zIsVisible) {
                C19290610Sf c19290610SfLJJIL = LJJIL();
                ProfileSchemaKey profileSchemaKey = ProfileSchemaKey.BDP_COMMON_PARAM;
                if (c19290610SfLJJIL.LIZJ(profileSchemaKey) == 0) {
                    Map<? extends String, ? extends Object> params2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("common_param_for_microapp", LJJIL().LIZLLL(profileSchemaKey)));
                    int type = ProfileCardEntryServiceManger.CardType.MINI_APP.getType();
                    Intrinsics.checkNotNullParameter(params2, "params");
                    CardEntryManager cardEntryManager2 = this.h;
                    if (cardEntryManager2 != null && (c19408410pjLIZIZ2 = cardEntryManager2.LIZIZ(type)) != null && (map2 = c19408410pjLIZIZ2.LJ) != null) {
                        map2.putAll(params2);
                    }
                }
            } else {
                LJJIL().LIZ(ProfileSchemaKey.BDP_COMMON_PARAM);
                int type2 = ProfileCardEntryServiceManger.CardType.MINI_APP.getType();
                Map<? extends String, ? extends Object> params3 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("common_param_for_microapp", ""));
                Intrinsics.checkNotNullParameter(params3, "params");
                CardEntryManager cardEntryManager3 = this.h;
                if (cardEntryManager3 != null && (c19408410pjLIZIZ = cardEntryManager3.LIZIZ(type2)) != null && (map = c19408410pjLIZIZ.LJ) != null) {
                    map.putAll(params3);
                }
            }
            C10U2 c10u2LIZJ = LJJJJIZL().LIZJ();
            c10u2LIZJ.LJIIIZ = zIsVisible;
            if (zIsVisible && i == 0) {
                c10u2LIZJ.LJIIJ = SystemClock.elapsedRealtime();
            }
            CardEntryManager cardEntryManager4 = this.h;
            if (cardEntryManager4 != null) {
                cardEntryManager4.LJIIIIZZ(i, zIsVisible);
            }
            if (zIsVisible && (c19409210pr = this.i) != null) {
                c19409210pr.LIZ();
            }
            boolValueOf = Boolean.valueOf(pageVisibleChangedEvent.isVisible());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf) && (cardEntriesScrollView = this.f) != null) {
            cardEntriesScrollView.LIZ();
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        C10UV c10uvLJJZ;
        View view;
        C10UV c10uvLJJZ2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup == null) {
            return null;
        }
        this.o = viewGroup;
        this.f = (CardEntriesScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.s0r);
        this.j = (CardEntriesScrollBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.c4r);
        if (LJJJLIIL()) {
            PandaBaseRoot pandaBaseRoot = (PandaBaseRoot) LJJIJ(PandaMyRoot.class);
            if (pandaBaseRoot != null && (c10uvLJJZ2 = pandaBaseRoot.LJJZ()) != null) {
                c10uvLJJZ2.settCardEntriesScrollView(this.f);
            }
        } else {
            PandaBaseRoot pandaBaseRoot2 = (PandaBaseRoot) LJJIJ(C10VI.class);
            if (pandaBaseRoot2 != null && (c10uvLJJZ = pandaBaseRoot2.LJJZ()) != null) {
                c10uvLJJZ.settCardEntriesScrollView(this.f);
            }
        }
        LinearLayout linearLayout = new LinearLayout(activity);
        this.g = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        CardEntriesScrollView cardEntriesScrollView = this.f;
        if (cardEntriesScrollView != null) {
            cardEntriesScrollView.addView(linearLayout, layoutParams);
        }
        LJJLIIJ(this);
        LJJLIIIJILLIZJL(this);
        CardEntriesScrollView cardEntriesScrollView2 = this.f;
        if (cardEntriesScrollView2 != null) {
            cardEntriesScrollView2.setOnScrollChangeListener(new InterfaceC19416310r0() { // from class: X.10q4
                @Override // X.InterfaceC19416310r0
                public final void onScroll(int i) {
                    IProfileCardEntryView.CardAppearance cardAppearance;
                    C19408010pf c19408010pf = this.LIZ;
                    if (!c19408010pf.k) {
                        DiamondCardEntryUtils.LIZ.getClass();
                        c19408010pf.k = DiamondCardEntryUtils.LIZJ();
                    }
                    if (i != 0) {
                        DiamondCardEntryUtils diamondCardEntryUtils = DiamondCardEntryUtils.LIZ;
                        CardEntryManager cardEntryManager = this.LIZ.h;
                        if (cardEntryManager != null) {
                            cardAppearance = cardEntryManager.a;
                        } else {
                            cardAppearance = null;
                        }
                        diamondCardEntryUtils.getClass();
                        if (DiamondCardEntryUtils.LIZLLL(cardAppearance) && !this.LIZ.k) {
                            DiamondCardEntryUtils.LJ();
                        }
                    }
                }
            });
        }
        if (((Number) CardEntryLeakFix.LIZ.getValue()).intValue() == 1 && (view = this.o) != null) {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.10p3
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    CardEntryManager cardEntryManager = this.a.h;
                    if (cardEntryManager != null && ProfileDotOptExp.LIZ()) {
                        ProfileDotManager.a.LJZL("card_entry", (InterfaceC854850XYq) cardEntryManager.f11793t.getValue());
                        EventBusWrapper.register(cardEntryManager);
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    CardEntryManager cardEntryManager = this.a.h;
                    if (cardEntryManager != null) {
                        ProfileDotManager profileDotManager = ProfileDotManager.a;
                        InterfaceC854850XYq interfaceC854850XYq = (InterfaceC854850XYq) cardEntryManager.f11793t.getValue();
                        profileDotManager.getClass();
                        ProfileDotManager.LLIIIZ("card_entry", interfaceC854850XYq);
                        EventBusWrapper.unregister(cardEntryManager);
                    }
                }
            });
        }
        View view2 = this.o;
        if (view2 != null) {
            LayoutParamExtensionsKt.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view2);
        }
        View view3 = this.o;
        if (view3 != null) {
            LayoutParamExtensionsKt.setLayoutMarginBottom(view3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        return this.f;
    }
}
