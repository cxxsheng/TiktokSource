package X;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.annie.api.container.FragmentCustomMonitorKey;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.config.MultiTabConfig;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.TabLogHelper;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabSlardarMonitor;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabTeaMonitor;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabTraceMonitor;
import com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.07Kh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1886407Kh extends LiveFragmentStatePagerAdapter {
    public final Context d;
    public final List<? extends C1886207Kf> e;
    public final DataCenter f;
    public final String g;
    public final Map<Fragment, Pair<Integer, C1886207Kf>> h;
    public final LinkedHashMap<Long, Fragment> i;
    public final LinkedHashMap<Long, Fragment> j;
    public CompositeDisposable k;
    public final Map<Long, C1886207Kf> l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayDeque<C1886307Kg> f1249m;
    public final Map<Long, Boolean> n;
    public boolean o;
    public Function0<Unit> p;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.e.size();
    }

    public final void LJJII() {
        if (this.f1249m.isEmpty()) {
            return;
        }
        C1886307Kg c1886307KgPop = this.f1249m.pop();
        if (c1886307KgPop.LJ) {
            String str = this.g;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pre loadNextAnnie ");
            sb.append(c1886307KgPop.LIZJ);
            sb.append(" skip");
            ALogger.d(str, StringBuilderCache.release(sb));
            LJJII();
            return;
        }
        LJJIFFI(c1886307KgPop.LIZIZ);
    }

    @Override // com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        super.finishUpdate(container);
        Function0<Unit> function0 = this.p;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter
    public final String LJJ(int i) {
        if (i < this.e.size() && i >= 0) {
            return String.valueOf(this.e.get(i).LIZIZ);
        }
        return String.valueOf(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        if (this.e.size() > i) {
            return this.e.get(i).LIZJ;
        }
        return "";
    }

    public final C1886207Kf LJJI(long j) {
        Object next;
        if (((LinkedHashMap) this.l).get(Long.valueOf(j)) != null) {
            return (C1886207Kf) ((LinkedHashMap) this.l).get(Long.valueOf(j));
        }
        Iterator<T> it = this.e.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1886207Kf) next).LIZIZ == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1886207Kf c1886207Kf = (C1886207Kf) next;
        this.l.put(Long.valueOf(j), c1886207Kf);
        return c1886207Kf;
    }

    public final void LJJIII(Long l) {
        String str = this.g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeFragment tagid = ");
        sb.append(l);
        ALogger.i(str, StringBuilderCache.release(sb));
        if (l != null) {
            for (Map.Entry<Long, Fragment> entry : this.j.entrySet()) {
                if (entry.getKey().longValue() != l.longValue()) {
                    Fragment value = entry.getValue();
                    if (value instanceof C1886607Kj) {
                        String str2 = this.g;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("removeFragment withid tagid = ");
                        sb2.append(entry.getKey().longValue());
                        ALogger.i(str2, StringBuilderCache.release(sb2));
                        ((C1886607Kj) value).removeFragment();
                        this.i.remove(entry.getKey());
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object item) {
        Pair pair;
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.h.containsKey(item)) {
            pair = (Pair) ((LinkedHashMap) this.h).get(item);
        } else {
            pair = null;
        }
        if (pair == null) {
            return -1;
        }
        C1886207Kf c1886207Kf = (C1886207Kf) pair.getSecond();
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int i = -2;
        int i2 = 0;
        for (Object obj : this.e) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (c1886207Kf.LIZIZ == ((C1886207Kf) obj).LIZIZ) {
                i = i2;
            }
            i2 = i3;
        }
        if (iIntValue == i) {
            return -1;
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter
    public final Fragment getItem(int i) {
        RecyclableWidgetManager value;
        InterfaceC1162704Zy<RecyclableWidgetManager> interfaceC1162704ZyLJJJJIZL;
        if (i >= 0 && i < this.e.size()) {
            C1886207Kf c1886207Kf = this.e.get(i);
            if (c1886207Kf instanceof C1886107Ke) {
                String str = this.g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getItem WidgetPageTab[");
                sb.append(c1886207Kf.LIZJ);
                sb.append("] for position: ");
                sb.append(i);
                ALogger.i(str, StringBuilderCache.release(sb));
                RecyclableWidgetManager recyclableWidgetManagerLIZIZ = null;
                C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.f, null);
                if (c07jvLJIJI == null || (interfaceC1162704ZyLJJJJIZL = c07jvLJIJI.LJJJJIZL()) == null || (value = interfaceC1162704ZyLJJJJIZL.getValue()) == null) {
                    InterfaceC1609406Bt interfaceC1609406Bt = (InterfaceC1609406Bt) VSScopeUtil.INSTANCE.provideService(InterfaceC1609406Bt.class);
                    if (interfaceC1609406Bt != null) {
                        recyclableWidgetManagerLIZIZ = interfaceC1609406Bt.LIZIZ(this.f);
                    }
                    if ((recyclableWidgetManagerLIZIZ instanceof RecyclableWidgetManager) && recyclableWidgetManagerLIZIZ != null) {
                        value = recyclableWidgetManagerLIZIZ;
                    } else {
                        return new C1886607Kj();
                    }
                }
                Class<? extends Widget> widgetClass = ((C1886107Ke) c1886207Kf).LIZLLL;
                Intrinsics.checkNotNullParameter(widgetClass, "widgetClass");
                return new C1766606pB(value, widgetClass);
            }
            if (c1886207Kf instanceof C1886307Kg) {
                String str2 = this.g;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getItem AnniePageTab[");
                sb2.append(c1886207Kf.LIZJ);
                sb2.append("] for position: ");
                sb2.append(i);
                ALogger.i(str2, StringBuilderCache.release(sb2));
                C1886607Kj c1886607Kj = new C1886607Kj();
                this.j.put(Long.valueOf(c1886207Kf.LIZIZ), c1886607Kj);
                LongSparseArray<ArrayList<C1887007Kn>> longSparseArray = C1886807Kl.LIZ;
                long roomId = DataCenterExtensionsKt.LJ(this.f).getRoomId();
                TabTraceMonitor.MultitabLinkEvent multitabLinkEvent = TabTraceMonitor.MultitabLinkEvent.MultitabContainerInit;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("tabId=");
                sb3.append(c1886207Kf.LIZIZ);
                C1886807Kl.LIZ(roomId, multitabLinkEvent, StringBuilderCache.release(sb3));
                this.f1249m.add(c1886207Kf);
                return c1886607Kj;
            }
            return new C1886607Kj();
        }
        return new C1886607Kj();
    }

    public final void LJJIFFI(long j) {
        String str;
        Fragment fragment;
        Fragment fragment2;
        C1886207Kf c1886207KfLJJI = LJJI(j);
        String str2 = this.g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadAnnieFragment for tabId#");
        sb.append(j);
        sb.append(", title is [");
        if (c1886207KfLJJI == null || (str = c1886207KfLJJI.LIZJ) == null) {
            str = "";
        }
        sb.append(str);
        sb.append(']');
        ALogger.i(str2, StringBuilderCache.release(sb));
        if (this.i.get(Long.valueOf(j)) == null && this.j.get(Long.valueOf(j)) != null) {
            C1886207Kf c1886207KfLJJI2 = LJJI(j);
            String str3 = null;
            if (c1886207KfLJJI2 != null && (c1886207KfLJJI2 instanceof C1886307Kg)) {
                Fragment fragment3 = this.j.get(Long.valueOf(c1886207KfLJJI2.LIZIZ));
                if (this.i.get(Long.valueOf(c1886207KfLJJI2.LIZIZ)) != null && fragment3 != null && (fragment3 instanceof C1886607Kj) && (fragment = this.i.get(Long.valueOf(c1886207KfLJJI2.LIZIZ))) != null && fragment.isAdded() && (fragment2 = this.i.get(Long.valueOf(c1886207KfLJJI2.LIZIZ))) != null && fragment2.getTag() != null) {
                    LongSparseArray<ArrayList<C1887007Kn>> longSparseArray = C1886807Kl.LIZ;
                    long roomId = DataCenterExtensionsKt.LJ(this.f).getRoomId();
                    TabTraceMonitor.MultitabLinkEvent multitabLinkEvent = TabTraceMonitor.MultitabLinkEvent.MultitabContainerAddHybridAlreadyExist;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("tabId=");
                    sb2.append(Long.valueOf(c1886207KfLJJI2.LIZIZ));
                    C1886807Kl.LIZ(roomId, multitabLinkEvent, StringBuilderCache.release(sb2));
                } else {
                    final C1886307Kg c1886307Kg = (C1886307Kg) c1886207KfLJJI2;
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    HybridFragment hybridFragment = C1706406fT.LIZ().getHybridFragment(this.d, c1886307Kg.LIZLLL, new CommonLifecycle() { // from class: X.07Ki
                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final void onLoadSuccess(View view) {
                            super.onLoadSuccess(view);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("annie onLoadSuccess tabId#");
                            sb3.append(c1886307Kg.LIZIZ);
                            sb3.append(", title is ");
                            sb3.append(c1886307Kg.LIZJ);
                            String statusMsg = StringBuilderCache.release(sb3);
                            Object obj = ((LinkedHashMap) this.n).get(Long.valueOf(c1886307Kg.LIZIZ));
                            Boolean bool = Boolean.TRUE;
                            if (!Intrinsics.areEqual(obj, bool) && !this.o) {
                                ALogger.d("livesdk_live_tab_load_status success id", String.valueOf(c1886307Kg.LIZIZ));
                                TabLogHelper.LIZ(TabLogHelper.LoadStatus.SUCCESS, this.f, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("load_duration", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis))));
                                this.n.put(Long.valueOf(c1886307Kg.LIZIZ), bool);
                            } else {
                                String str4 = this.g;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(statusMsg);
                                sb4.append("more than twice error");
                                ALogger.i(str4, StringBuilderCache.release(sb4));
                            }
                            ALogger.i(this.g, statusMsg);
                            Lazy<MultiTabConfig> lazy = MultiTabConfig.LJI;
                            if (!C07OO.LIZJ()) {
                                return;
                            }
                            this.LJJII();
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            C1886307Kg anniePageTab = c1886307Kg;
                            Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
                            Intrinsics.checkNotNullParameter(anniePageTab, "anniePageTab");
                            long jLIZ = C1887307Kq.LIZ(Long.valueOf(jCurrentTimeMillis2));
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("tab_id", String.valueOf(Long.valueOf(anniePageTab.LIZIZ)));
                            linkedHashMap.put("result", ProfileManager.VERSION);
                            C07KY c07ky = new C07KY(0, statusMsg, jLIZ, linkedHashMap);
                            TabSlardarMonitor.Event event = TabSlardarMonitor.Event.HybridTabLynxViewLoad;
                            c07ky.LIZIZ(event);
                            c07ky.LIZ(event);
                            c07ky.LIZJ(TabTeaMonitor.Event.HybridTabLynxViewLoad);
                            LongSparseArray<ArrayList<C1887007Kn>> longSparseArray2 = C1886807Kl.LIZ;
                            long roomId2 = DataCenterExtensionsKt.LJ(this.f).getRoomId();
                            TabTraceMonitor.MultitabLinkEvent multitabLinkEvent2 = TabTraceMonitor.MultitabLinkEvent.MultitabWebtabLoad;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("tabId=");
                            sb5.append(c1886307Kg.LIZIZ);
                            sb5.append("+success");
                            C1886807Kl.LIZ(roomId2, multitabLinkEvent2, StringBuilderCache.release(sb5));
                        }

                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final void onLoadFail(View view, String str4, String str5) {
                            super.onLoadFail(view, str4, str5);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("annie onLoadFail tabId#");
                            sb3.append(c1886307Kg.LIZIZ);
                            sb3.append(", title is ");
                            sb3.append(c1886307Kg.LIZJ);
                            String strRelease = StringBuilderCache.release(sb3);
                            ALogger.i(this.g, strRelease);
                            TabLogHelper.LoadStatus loadStatus = TabLogHelper.LoadStatus.FAILED;
                            DataCenter dataCenter = this.f;
                            Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
                            TabLogHelper.LIZ(loadStatus, dataCenter, null);
                            Lazy<MultiTabConfig> lazy = MultiTabConfig.LJI;
                            if (!C07OO.LIZJ()) {
                                return;
                            }
                            this.LJJII();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(strRelease);
                            sb4.append(" url: ");
                            sb4.append(str4);
                            sb4.append(", reason: ");
                            sb4.append(str5);
                            String statusMsg = StringBuilderCache.release(sb4);
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            C1886307Kg anniePageTab = c1886307Kg;
                            Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
                            Intrinsics.checkNotNullParameter(anniePageTab, "anniePageTab");
                            long jLIZ = C1887307Kq.LIZ(Long.valueOf(jCurrentTimeMillis2));
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("tab_id", String.valueOf(Long.valueOf(anniePageTab.LIZIZ)));
                            linkedHashMap.put("result", "0");
                            C07KY c07ky = new C07KY(1, statusMsg, jLIZ, linkedHashMap);
                            TabSlardarMonitor.Event event = TabSlardarMonitor.Event.HybridTabLynxViewLoad;
                            c07ky.LIZIZ(event);
                            c07ky.LIZ(event);
                            c07ky.LIZJ(TabTeaMonitor.Event.HybridTabLynxViewLoad);
                            LongSparseArray<ArrayList<C1887007Kn>> longSparseArray2 = C1886807Kl.LIZ;
                            long roomId2 = DataCenterExtensionsKt.LJ(this.f).getRoomId();
                            TabTraceMonitor.MultitabLinkEvent multitabLinkEvent2 = TabTraceMonitor.MultitabLinkEvent.MultitabWebtabLoad;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("tabId=");
                            sb5.append(c1886307Kg.LIZIZ);
                            sb5.append("+false");
                            C1886807Kl.LIZ(roomId2, multitabLinkEvent2, StringBuilderCache.release(sb5));
                        }
                    });
                    if (hybridFragment != null) {
                        this.i.put(Long.valueOf(c1886307Kg.LIZIZ), hybridFragment);
                    }
                    LongSparseArray<ArrayList<C1887007Kn>> longSparseArray2 = C1886807Kl.LIZ;
                    C1886807Kl.LIZ(DataCenterExtensionsKt.LJ(this.f).getRoomId(), TabTraceMonitor.MultitabLinkEvent.MultitabHybridfragmentInit, null);
                    if (hybridFragment != null && (fragment3 instanceof C1886607Kj)) {
                        this.i.put(Long.valueOf(c1886207KfLJJI2.LIZIZ), hybridFragment);
                        ((C1886607Kj) fragment3).uV(hybridFragment);
                        String str4 = this.g;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("add AnnieFragment to container for tabId#");
                        sb3.append(j);
                        sb3.append(", title is [");
                        sb3.append(c1886207KfLJJI2.LIZJ);
                        sb3.append(']');
                        ALogger.i(str4, StringBuilderCache.release(sb3));
                        long roomId2 = DataCenterExtensionsKt.LJ(this.f).getRoomId();
                        TabTraceMonitor.MultitabLinkEvent multitabLinkEvent2 = TabTraceMonitor.MultitabLinkEvent.MultitabContainerAddHybrid;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("tabId=");
                        sb4.append(Long.valueOf(c1886307Kg.LIZIZ));
                        C1886807Kl.LIZ(roomId2, multitabLinkEvent2, StringBuilderCache.release(sb4));
                        ALogger.d("livesdk_live_tab_load_status start id", String.valueOf(c1886207KfLJJI2.LIZIZ));
                        TabLogHelper.LoadStatus loadStatus = TabLogHelper.LoadStatus.START;
                        DataCenter dataCenter = this.f;
                        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
                        TabLogHelper.LIZ(loadStatus, dataCenter, null);
                        this.n.put(Long.valueOf(c1886207KfLJJI2.LIZIZ), Boolean.FALSE);
                    }
                }
            }
            if (CollectionsKt___CollectionsKt.contains(this.f1249m, c1886207KfLJJI)) {
                TypeIntrinsics.asMutableCollection(this.f1249m).remove(c1886207KfLJJI);
                String str5 = this.g;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("remove pageTab#[");
                if (c1886207KfLJJI != null) {
                    str3 = c1886207KfLJJI.LIZJ;
                }
                sb5.append(str3);
                sb5.append("] from queue");
                ALogger.i(str5, StringBuilderCache.release(sb5));
            }
        }
        Fragment fragment4 = this.i.get(Long.valueOf(j));
        if (fragment4 != null && (fragment4 instanceof HybridFragment)) {
            List<? extends C1886207Kf> list = this.e;
            if (list.get(C1886007Kd.LIZ(j, list)) instanceof C1886307Kg) {
                Lazy<MultiTabConfig> lazy = MultiTabConfig.LJI;
                if (C07OO.LIZJ()) {
                    ((HybridFragment) fragment4).setCustomMonitorKey(FragmentCustomMonitorKey.IsPrerender, ProfileManager.VERSION);
                    ALogger.i(this.g, "load annie = FragmentCustomMonitorKey.IsPrerender");
                } else {
                    ((HybridFragment) fragment4).setCustomMonitorKey(FragmentCustomMonitorKey.IsContainerPreload, ProfileManager.VERSION);
                    ALogger.i(this.g, "load annie = FragmentCustomMonitorKey.IsContainerPreload");
                }
            }
            String str6 = this.g;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("load annie = FragmentCustomMonitorKey.IsUserOpen + FragmentCustomMonitorKey.RealOpenTime : ");
            sb6.append(System.currentTimeMillis());
            ALogger.i(str6, StringBuilderCache.release(sb6));
            HybridFragment hybridFragment2 = (HybridFragment) fragment4;
            hybridFragment2.setCustomMonitorKey(FragmentCustomMonitorKey.IsUserOpen, ProfileManager.VERSION);
            hybridFragment2.setCustomMonitorKey(FragmentCustomMonitorKey.RealOpenTime, Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i);
        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "instantiateItem(...)");
        if ((objInstantiateItem instanceof Fragment) && i < this.e.size() && i >= 0) {
            C1886207Kf c1886207Kf = this.e.get(i);
            this.h.put(objInstantiateItem, new Pair(Integer.valueOf(i), c1886207Kf));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("instantiateItem ");
            sb.append(objInstantiateItem);
            sb.append(" in position: ");
            sb.append(i);
            sb.append(" and the itemPage is ");
            sb.append(c1886207Kf);
            StringBuilderCache.release(sb);
        }
        return objInstantiateItem;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveFragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object fragment) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment instanceof Fragment) {
            this.h.remove(fragment);
        }
        super.destroyItem(container, i, fragment);
    }

    public final void LJJIIJ(Long l, String eventName, JSONObject jsonData) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsonData, "jsonData");
        if (l != null) {
            l.longValue();
            Fragment fragment = this.i.get(l);
            if (fragment instanceof HybridFragment) {
                ((HybridFragment) fragment).sendJsEvent(eventName, jsonData);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1886407Kh(FragmentManager fm, Context context, List<? extends C1886207Kf> data, DataCenter dataCenter) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.d = context;
        this.e = data;
        this.f = dataCenter;
        this.g = "LiveMultiTab";
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap<>();
        this.j = new LinkedHashMap<>();
        this.k = new CompositeDisposable();
        this.l = new LinkedHashMap();
        this.f1249m = new ArrayDeque<>();
        this.n = new LinkedHashMap();
    }
}
