package X;

import Y.ACListenerS43S0100000_6;
import Y.AObjectS146S0100000_6;
import Y.AObjectS167S0100000_30;
import Y.ASListenerS9S0200000_29;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.opengame.utils.KtExtensionKt;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.adapter.OpenFeatureTabPageAdapter;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.LiveOpenFeaturePanelViewModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.widget.LivePagerSlidingTabStrip;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS1015S0100000_30;
import kotlin.jvm.internal.ALambdaS204S0101000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS606S0200000_30;
import kotlin.jvm.internal.ALambdaS80S0201000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o4X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463260o4X extends AbstractC1462600o3T {
    public static final /* synthetic */ int p = 0;
    public Map<Integer, View> c = new LinkedHashMap();
    public int d;
    public OpenFeatureTabPageAdapter e;
    public ViewPager f;
    public LivePagerSlidingTabStrip g;
    public C849740XEz h;
    public RecyclerView j;
    public boolean k;
    public final C1463340o4f l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<Integer, C1463340o4f> f3375m;
    public int n;
    public AbsOpenFeaturePanelViewModel o;

    @Override // X.AbstractC1462600o3T, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcastgame/openplatform/feature_panel/view/in_live/LiveOpenFeatureChooseListFragment";
    }

    @Override // X.AbstractC1462600o3T, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveOpenFeatureChooseListFragment";
    }

    @Override // X.AbstractC1462600o3T
    public final void onPanelShow() {
        this.k = true;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final void wV() {
        C849740XEz c849740XEz = this.h;
        if (c849740XEz != null) {
            c849740XEz.a = new ArrayList();
        }
        C849740XEz c849740XEz2 = this.h;
        if (c849740XEz2 != null) {
            c849740XEz2.notifyDataSetChanged();
        }
    }

    public C1463260o4X() {
        Intrinsics.checkNotNullExpressionValue(SharedPrefHelper.LIZIZ(C1621630sBy.LJI()), "from(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel_mount_miniapp_did_key:");
        sb.append(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getServerDeviceId());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("miniapp_auto_open_memory_uid_key:");
        sb2.append(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("miniapp_close_memory_did_key:");
        sb3.append(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getServerDeviceId());
        StringBuilderCache.release(sb3);
        this.k = true;
        this.l = new C1463340o4f(-1, -1);
        this.f3375m = new HashMap<>();
        this.n = -1;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.o = C1463100o4H.LIZ(this);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.updateSwitchSceneSource("interaction_button");
        }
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

    public final void xV(boolean z) {
        AppBarLayout.LayoutParams layoutParams;
        if (_$_findCachedViewById(R.id.a1t).getParent() instanceof AppBarLayout) {
            ViewGroup.LayoutParams layoutParams2 = _$_findCachedViewById(R.id.a1t).getLayoutParams();
            if (layoutParams2 instanceof AppBarLayout.LayoutParams) {
                layoutParams = (AppBarLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (z) {
                if (layoutParams != null) {
                    layoutParams.setScrollFlags(1);
                }
            } else {
                if (layoutParams == null) {
                    return;
                }
                layoutParams.setScrollFlags(0);
            }
        }
    }

    public final void zV(boolean z) {
        int i;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.py2);
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view_$_findCachedViewById.setVisibility(i);
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id.pw5);
        if (!z) {
            i2 = 8;
        }
        liveDoubleColorBallAnimationView.setVisibility(i2);
    }

    public final void CV(int i, View view) {
        LinearLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 instanceof LinearLayout.LayoutParams) {
            layoutParams = (LinearLayout.LayoutParams) layoutParams2;
            if (layoutParams != null) {
                layoutParams.width = (int) UtilityKotlinExtentionsKt.LJIIIZ(180);
            }
        } else {
            layoutParams = null;
        }
        if (i != 0) {
            if (layoutParams != null) {
                layoutParams.height = (int) UtilityKotlinExtentionsKt.LJIIIZ(i);
            } else {
                return;
            }
        } else if (layoutParams == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public final void vV(int i, LinearLayoutManager linearLayoutManager) {
        C1463340o4f c1463340o4f;
        ViewPager viewPager;
        if (this.f3375m.size() != 0 && i < this.f3375m.size() && i >= 0 && (c1463340o4f = this.f3375m.get(Integer.valueOf(i))) != null && (viewPager = this.f) != null && viewPager.getCurrentItem() == i) {
            uV(linearLayoutManager, c1463340o4f, new ALambdaS80S0201000_30(c1463340o4f, this, i, 0), new ALambdaS204S0101000_30(this, i, 0));
            this.n = i;
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        final InterfaceC1463240o4V interfaceC1463240o4VYk1;
        InterfaceC1463240o4V interfaceC1463240o4VYk12;
        InterfaceC1463120o4J interfaceC1463120o4JBl1;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<C1463150o4M> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        NextLiveData<List<Object>> nextLiveData5;
        NextLiveData<Boolean> nextLiveData6;
        NextLiveData<Boolean> nextLiveData7;
        final InterfaceC1463240o4V interfaceC1463240o4VYk13;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.n = -1;
        this.k = true;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.i6p);
        if (view_$_findCachedViewById != null) {
            UtilityKotlinExtentionsKt.LJIJJLI(view_$_findCachedViewById, false);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.search_btn);
        if (view_$_findCachedViewById2 != null) {
            UtilityKotlinExtentionsKt.LJIJJLI(view_$_findCachedViewById2, true);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.search_btn);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS43S0100000_6(this, 93));
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.txt_title);
        if (textView != null) {
            textView.setText(R.string.__res_0x7f11a8ac);
        }
        UtilityKotlinExtentionsKt.LJIJJLI(_$_findCachedViewById(R.id.s0l), false);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icb);
        this.j = recyclerView;
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
        }
        SSGridLayoutManager sSGridLayoutManager = new SSGridLayoutManager(getContext(), 5);
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(sSGridLayoutManager);
        }
        sSGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0o4B
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                Object obj;
                NextLiveData<List<Object>> nextLiveData8;
                List<Object> value;
                AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel = this.LIZ.o;
                if (absOpenFeaturePanelViewModel != null && (nextLiveData8 = absOpenFeaturePanelViewModel.k) != null && (value = nextLiveData8.getValue()) != null) {
                    obj = value.get(i);
                } else {
                    obj = null;
                }
                if ((obj instanceof C1460360nzr) || (obj instanceof C1463030o4A)) {
                    return 5;
                }
                return 1;
            }
        });
        C849740XEz c849740XEz = new C849740XEz();
        this.h = c849740XEz;
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel = this.o;
        InterfaceC1463240o4V interfaceC1463240o4V = null;
        if (absOpenFeaturePanelViewModel != null) {
            interfaceC1463240o4VYk1 = absOpenFeaturePanelViewModel.Yk1();
        } else {
            interfaceC1463240o4VYk1 = null;
        }
        if (!(interfaceC1463240o4VYk1 instanceof InterfaceC1462830o3q)) {
            interfaceC1463240o4VYk1 = null;
        }
        c849740XEz.LLLLJI(C1462500o3J.class, new C0XF0<C1462500o3J, C1462750o3i>(interfaceC1463240o4VYk1) { // from class: X.0o3v
            public final InterfaceC1462830o3q b;

            {
                this.b = interfaceC1463240o4VYk1;
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1462500o3J c1462500o3J) {
                C1462750o3i holder = (C1462750o3i) viewHolder;
                C1462500o3J item = c1462500o3J;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.h2(item);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                InterfaceC1162204Zt<Room> room;
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Room value = null;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                    value = room.getValue();
                }
                if (value == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fe0, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fdf, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                return new C1462750o3i(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            }
        });
        C849740XEz c849740XEz2 = this.h;
        if (c849740XEz2 != null) {
            AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel2 = this.o;
            if (absOpenFeaturePanelViewModel2 != null) {
                interfaceC1463240o4VYk13 = absOpenFeaturePanelViewModel2.Yk1();
            } else {
                interfaceC1463240o4VYk13 = null;
            }
            if (!(interfaceC1463240o4VYk13 instanceof InterfaceC1462830o3q)) {
                interfaceC1463240o4VYk13 = null;
            }
            c849740XEz2.LLLLJI(C1463030o4A.class, new C0XF0<C1463030o4A, C1463010o48>(interfaceC1463240o4VYk13) { // from class: X.0o47
                public final InterfaceC1462830o3q b;

                {
                    this.b = interfaceC1463240o4VYk13;
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder holder, C1463030o4A c1463030o4A) {
                    C1463030o4A recentUsedGroupList = c1463030o4A;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(recentUsedGroupList, "recentUsedGroupList");
                    List<C1462500o3J> itemList = recentUsedGroupList.LIZ;
                    holder.getClass();
                    Intrinsics.checkNotNullParameter(itemList, "itemList");
                    View view2 = holder.itemView;
                    if (view2 instanceof C1367805Gv) {
                        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.openplatform.feature_panel.view.OpenFeatureRecentUsedListRecyclerView");
                        C1367805Gv c1367805Gv = (C1367805Gv) view2;
                        c1367805Gv.getClass();
                        C1462870o3u c1462870o3u = c1367805Gv.a;
                        c1462870o3u.getClass();
                        c1462870o3u.a = itemList;
                        RecyclerView.Adapter adapter = c1367805Gv.getAdapter();
                        if (adapter != null) {
                            adapter.notifyDataSetChanged();
                        }
                    }
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    final C1367805Gv c1367805Gv = new C1367805Gv(context, new C1462870o3u(CollectionsKt__CollectionsKt.emptyList(), this.b));
                    return new RecyclerView.ViewHolder(c1367805Gv) { // from class: X.0o48
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(c1367805Gv);
                            Intrinsics.checkNotNullParameter(c1367805Gv, "itemView");
                        }
                    };
                }
            });
        }
        C849740XEz c849740XEz3 = this.h;
        if (c849740XEz3 != null) {
            c849740XEz3.LLLLJI(C1460360nzr.class, new C1460350nzq());
        }
        RecyclerView recyclerView3 = this.j;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.h);
        }
        RecyclerView recyclerView4 = this.j;
        if (recyclerView4 != null) {
            UtilityKotlinExtentionsKt.LJIJJLI(recyclerView4, true);
        }
        RecyclerView recyclerView5 = this.j;
        if (recyclerView5 != null) {
            recyclerView5.addOnScrollListener(new ASListenerS9S0200000_29(AFLambdaS328S0000000_30.get$arr$(237), new ALambdaS555S0200000_30(this, sSGridLayoutManager, 52), 0));
        }
        this.f = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ich);
        LivePagerSlidingTabStrip livePagerSlidingTabStrip = (LivePagerSlidingTabStrip) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ib__res_0x7f0a39e2);
        this.g = livePagerSlidingTabStrip;
        if (livePagerSlidingTabStrip != null) {
            livePagerSlidingTabStrip.setTextSelectedStyle(1);
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip2 = this.g;
        if (livePagerSlidingTabStrip2 != null) {
            livePagerSlidingTabStrip2.setTypeface(null, 0);
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1428230nA2[]{new C1428210nA0(), new C1428240nA3()});
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel3 = this.o;
        if (absOpenFeaturePanelViewModel3 != null) {
            interfaceC1463240o4VYk12 = absOpenFeaturePanelViewModel3.Yk1();
        } else {
            interfaceC1463240o4VYk12 = null;
        }
        if (interfaceC1463240o4VYk12 instanceof InterfaceC1462830o3q) {
            interfaceC1463240o4V = interfaceC1463240o4VYk12;
        }
        OpenFeatureTabPageAdapter openFeatureTabPageAdapter = new OpenFeatureTabPageAdapter(interfaceC1463240o4V, this.g, this.f, listListOf);
        this.e = openFeatureTabPageAdapter;
        openFeatureTabPageAdapter.i = new ACListenerS43S0100000_6(this, 92);
        ViewPager viewPager = this.f;
        if (viewPager != null) {
            viewPager.setAdapter(openFeatureTabPageAdapter);
        }
        LivePagerSlidingTabStrip livePagerSlidingTabStrip3 = this.g;
        if (livePagerSlidingTabStrip3 != null) {
            livePagerSlidingTabStrip3.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0o4a
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    int currentItem;
                    LinearLayoutManager linearLayoutManager;
                    Map<Integer, WeakReference<RecyclerView>> map;
                    RecyclerView recyclerView6;
                    if (i == 0) {
                        Set<Map.Entry<Integer, C1463340o4f>> setEntrySet = this.a.f3375m.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                        Iterator<T> it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            ((C1463340o4f) entry.getValue()).LIZ = -1;
                            ((C1463340o4f) entry.getValue()).LIZIZ = -1;
                        }
                        ViewPager viewPager2 = this.a.f;
                        if (viewPager2 != null) {
                            currentItem = viewPager2.getCurrentItem();
                        } else {
                            currentItem = 0;
                        }
                        OpenFeatureTabPageAdapter openFeatureTabPageAdapter2 = this.a.e;
                        RecyclerView.LayoutManager layoutManager = null;
                        if (openFeatureTabPageAdapter2 != null && (map = openFeatureTabPageAdapter2.g) != null) {
                            Reference reference = (Reference) ((LinkedHashMap) map).get(Integer.valueOf(currentItem));
                            if (reference != null && (recyclerView6 = (RecyclerView) reference.get()) != null) {
                                layoutManager = recyclerView6.getLayoutManager();
                            }
                        }
                        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                            this.a.vV(currentItem, linearLayoutManager);
                        }
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    int i2;
                    ArrayList<C1463200o4R> arrayList;
                    OpenFeatureTabPageAdapter openFeatureTabPageAdapter2;
                    ArrayList<C1463200o4R> arrayList2;
                    C1463200o4R c1463200o4R;
                    AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel4;
                    C1424180n3V c1424180n3V = C1424180n3V.LIZ;
                    if (c1424180n3V.getValue().LIZIZ() && (absOpenFeaturePanelViewModel4 = this.a.o) != null) {
                        absOpenFeaturePanelViewModel4.n.setValue(Integer.valueOf(i));
                    }
                    C1463260o4X c1463260o4X = this.a;
                    OpenFeatureTabPageAdapter openFeatureTabPageAdapter3 = c1463260o4X.e;
                    if (openFeatureTabPageAdapter3 != null && (arrayList = openFeatureTabPageAdapter3.f) != null && i >= 0 && i < arrayList.size()) {
                        C1462430o3C.LJ(arrayList.get(i).LIZIZ);
                        if (c1424180n3V.getValue().LIZIZ() && (openFeatureTabPageAdapter2 = c1463260o4X.e) != null && (arrayList2 = openFeatureTabPageAdapter2.f) != null && (c1463200o4R = arrayList2.get(i)) != null && c1463200o4R.LIZ == 6) {
                            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_interactive_extension_tabshow", new LinkedHashMap(), Room.class);
                        }
                    }
                    LinearLayout tabsContainer = ((LivePagerSlidingTabStrip) this.a._$_findCachedViewById(R.id.ib__res_0x7f0a39e2)).getTabsContainer();
                    int childCount = tabsContainer.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        if (i3 == i) {
                            i2 = R.color.__res_0x7f062146;
                        } else {
                            i2 = R.color.__res_0x7f062149;
                        }
                        int iLJ = C1621630sBy.LJ(i2);
                        KeyEvent.Callback childAt = tabsContainer.getChildAt(i3);
                        if (childAt instanceof InterfaceC1463250o4W) {
                            ((InterfaceC1463250o4W) childAt).setColor(iLJ);
                        }
                    }
                }
            });
        }
        OpenFeatureTabPageAdapter openFeatureTabPageAdapter2 = this.e;
        if (openFeatureTabPageAdapter2 != null) {
            openFeatureTabPageAdapter2.h = new ALambdaS1015S0100000_30(this, 8);
        }
        ((AppBarLayout) _$_findCachedViewById(R.id.a1s)).addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.0o4c
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                boolean z;
                LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel;
                LinearLayoutManager linearLayoutManager;
                LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel2;
                C1463260o4X c1463260o4X = this.a;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                c1463260o4X.getClass();
                RecyclerView.LayoutManager layoutManager = null;
                if (i < c1463260o4X.d) {
                    AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel4 = c1463260o4X.o;
                    if ((absOpenFeaturePanelViewModel4 instanceof LiveOpenFeaturePanelViewModel) && (liveOpenFeaturePanelViewModel2 = (LiveOpenFeaturePanelViewModel) absOpenFeaturePanelViewModel4) != null) {
                        liveOpenFeaturePanelViewModel2.E = true;
                    }
                } else {
                    AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel5 = c1463260o4X.o;
                    if ((absOpenFeaturePanelViewModel5 instanceof LiveOpenFeaturePanelViewModel) && (liveOpenFeaturePanelViewModel = (LiveOpenFeaturePanelViewModel) absOpenFeaturePanelViewModel5) != null) {
                        liveOpenFeaturePanelViewModel.E = true ^ z;
                    }
                }
                RecyclerView recyclerView6 = c1463260o4X.j;
                if (recyclerView6 != null) {
                    layoutManager = recyclerView6.getLayoutManager();
                }
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    C1463260o4X c1463260o4X2 = this.a;
                    if (Math.abs(i - c1463260o4X2.d) >= 70) {
                        C1463260o4X.uV(linearLayoutManager, c1463260o4X2.l, new ALambdaS914S0100000_30(c1463260o4X2, 691), new ALambdaS606S0200000_30(c1463260o4X2, linearLayoutManager, 5));
                    }
                }
                this.a.d = i;
            }
        });
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel4 = this.o;
        if (absOpenFeaturePanelViewModel4 != null && (nextLiveData7 = absOpenFeaturePanelViewModel4.o) != null) {
            nextLiveData7.observe(this, new AObjectS146S0100000_6(this, 0));
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel5 = this.o;
        if (absOpenFeaturePanelViewModel5 != null && (nextLiveData6 = absOpenFeaturePanelViewModel5.p) != null) {
            nextLiveData6.observe(this, new AObjectS146S0100000_6(this, 1));
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel6 = this.o;
        if (absOpenFeaturePanelViewModel6 != null && (nextLiveData5 = absOpenFeaturePanelViewModel6.k) != null) {
            nextLiveData5.observe(this, new AObjectS146S0100000_6(this, 2));
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel7 = this.o;
        if (absOpenFeaturePanelViewModel7 != null && (nextLiveData4 = absOpenFeaturePanelViewModel7.j) != null) {
            nextLiveData4.observe(this, new AObjectS146S0100000_6(this, 3));
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel8 = this.o;
        if (absOpenFeaturePanelViewModel8 != null && (nextLiveData3 = absOpenFeaturePanelViewModel8.l) != null) {
            nextLiveData3.observe(this, new AObjectS167S0100000_30(this, 39));
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel9 = this.o;
        if (absOpenFeaturePanelViewModel9 != null && (nextLiveData2 = absOpenFeaturePanelViewModel9.q) != null) {
            nextLiveData2.observe(this, new AObjectS146S0100000_6(this, 4));
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel10 = this.o;
        if (absOpenFeaturePanelViewModel10 != null && (nextLiveData = absOpenFeaturePanelViewModel10.r) != null) {
            nextLiveData.observe(this, new AObjectS146S0100000_6(this, 5));
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel11 = this.o;
        if (absOpenFeaturePanelViewModel11 != null && (interfaceC1463120o4JBl1 = absOpenFeaturePanelViewModel11.bl1()) != null) {
            interfaceC1463120o4JBl1.LJII();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fd9, viewGroup, false);
    }

    public static C1463340o4f AV(int i, int i2, LinearLayoutManager linearLayoutManager) {
        while (i < i2) {
            if (C0WTT.LIZ(linearLayoutManager.getOrientation(), linearLayoutManager.findViewByPosition(i))) {
                break;
            }
            i++;
        }
        while (i2 > i) {
            if (C0WTT.LIZ(linearLayoutManager.getOrientation(), linearLayoutManager.findViewByPosition(i2))) {
                break;
            }
            i2--;
        }
        return new C1463340o4f(i, i2);
    }

    public final void BV(int i, int i2, View view) {
        LinearLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 instanceof LinearLayout.LayoutParams) {
            layoutParams = (LinearLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        if (!(view.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            KtExtensionKt.LIZJ("OpenFeatureChooseListFragment中当前view不在LinearLayout中，会引起布局UI不对");
        }
        if (layoutParams != null) {
            layoutParams.topMargin = (int) UtilityKotlinExtentionsKt.LJIIIZ(i);
        }
        if (i2 > 0) {
            if (layoutParams != null) {
                layoutParams.bottomMargin = (int) UtilityKotlinExtentionsKt.LJIIIZ(i2);
            } else {
                return;
            }
        } else if (layoutParams == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public static void uV(LinearLayoutManager linearLayoutManager, C1463340o4f c1463340o4f, Function1 function1, Function2 function2) {
        Object obj;
        int iMax;
        int iMin;
        C1463340o4f c1463340o4fAV = AV(linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastVisibleItemPosition(), linearLayoutManager);
        int i = c1463340o4f.LIZ;
        if (i == -1 && c1463340o4f.LIZIZ == -1) {
            iMax = c1463340o4fAV.LIZ;
            iMin = c1463340o4fAV.LIZIZ;
        } else {
            int i2 = c1463340o4fAV.LIZ;
            int i3 = c1463340o4fAV.LIZIZ;
            int i4 = (i2 + i3) / 2;
            int i5 = c1463340o4f.LIZIZ;
            if (i4 > (i + i5) / 2) {
                obj = new AbstractC1463360o4h() { // from class: X.0o4n
                };
            } else if ((i2 + i3) / 2 < (i + i5) / 2) {
                obj = new AbstractC1463360o4h() { // from class: X.0o4l
                };
            } else {
                obj = new AbstractC1463360o4h() { // from class: X.0o4m
                };
            }
            if (Intrinsics.areEqual(obj, new AbstractC1463360o4h() { // from class: X.0o4l
            })) {
                iMax = c1463340o4fAV.LIZ;
                iMin = Math.min(c1463340o4fAV.LIZIZ, c1463340o4f.LIZ - 1);
            } else if (Intrinsics.areEqual(obj, new AbstractC1463360o4h() { // from class: X.0o4n
            })) {
                iMax = Math.max(c1463340o4f.LIZIZ + 1, c1463340o4fAV.LIZ);
                iMin = c1463340o4fAV.LIZIZ;
            } else if (Intrinsics.areEqual(obj, new AbstractC1463360o4h() { // from class: X.0o4m
            })) {
                iMax = c1463340o4fAV.LIZ;
                iMin = c1463340o4fAV.LIZIZ;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        if (iMax >= 0 && iMin >= 0 && iMax <= iMin) {
            C1463340o4f c1463340o4fAV2 = AV(iMax, iMin, linearLayoutManager);
            function2.invoke(Integer.valueOf(c1463340o4fAV2.LIZ), Integer.valueOf(c1463340o4fAV2.LIZIZ));
        }
        function1.invoke(c1463340o4fAV);
    }
}
