package X;

import Y.ACListenerS42S0100000_4;
import Y.ASListenerS9S0100000_16;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.poi.toolkit.fps.FpsKit;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageStatus;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams;
import com.ss.android.ugc.aweme.poi.photopage.model.RequestStatus;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiVideoViewHolder;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.166Y, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C166Y extends AmeBaseFragment {
    public C16H1 d;
    public FrameLayout e;
    public RecyclerView f;
    public View g;
    public View h;
    public C0WZF k;
    public GridLayoutManager l;
    public Map<Integer, View> c = new LinkedHashMap();
    public int j = 1;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/photopage/fragment/PoiVideoContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PoiVideoContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        C0WZF c0wzf = this.k;
        if (c0wzf != null) {
            Iterator it = ((LinkedHashMap) c0wzf.y).entrySet().iterator();
            while (it.hasNext()) {
                C0WZH c0wzh = (C0WZH) ((Reference) ((Map.Entry) it.next()).getValue()).get();
                if (c0wzh != null) {
                    c0wzh.h2();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C0WZF c0wzf = this.k;
        if (c0wzf != null) {
            Iterator it = ((LinkedHashMap) c0wzf.y).entrySet().iterator();
            while (it.hasNext()) {
                C0WZH c0wzh = (C0WZH) ((Reference) ((Map.Entry) it.next()).getValue()).get();
                if (c0wzh != null) {
                    c0wzh.i2();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C0WZF c0wzf = this.k;
        if (c0wzf != null) {
            Iterator it = ((LinkedHashMap) c0wzf.y).entrySet().iterator();
            while (it.hasNext()) {
                C0WZH c0wzh = (C0WZH) ((Reference) ((Map.Entry) it.next()).getValue()).get();
                if (c0wzh != null) {
                    c0wzh.j2();
                }
            }
        }
    }

    public final void uV() {
        GridLayoutManager gridLayoutManager;
        C207622166f c207622166f;
        List<Aweme> listLIZLLL;
        int size;
        C16H1 c16h1;
        C207622166f c207622166f2;
        List<Aweme> listLIZLLL2;
        Aweme aweme;
        C16H1 c16h12;
        String screenMode;
        int iLIZJ;
        String str;
        long diggCount;
        String uid;
        PoiAlbumParams poiAlbumParams;
        C207622166f c207622166f3;
        PoiAlbumParams poiAlbumParams2;
        C16H1 c16h13;
        HashMap<String, Boolean> map;
        HashMap<String, Boolean> map2;
        C16H1 c16h14;
        HashMap<String, Boolean> map3;
        if (getUserVisibleHint() && (gridLayoutManager = this.l) != null) {
            int iFindFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
            GridLayoutManager gridLayoutManager2 = this.l;
            if (gridLayoutManager2 != null) {
                int iFindLastVisibleItemPosition = gridLayoutManager2.findLastVisibleItemPosition();
                C16H1 c16h15 = this.d;
                if (c16h15 == null || (c207622166f = c16h15.p) == null || (listLIZLLL = c207622166f.LIZLLL()) == null || (size = listLIZLLL.size()) <= 0 || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                    return;
                }
                while (true) {
                    if (iFindFirstVisibleItemPosition >= 0 && iFindFirstVisibleItemPosition < size && (c16h1 = this.d) != null && (c207622166f2 = c16h1.p) != null && (listLIZLLL2 = c207622166f2.LIZLLL()) != null && (aweme = listLIZLLL2.get(iFindFirstVisibleItemPosition)) != null && ((c16h12 = this.d) == null || (map2 = c16h12.q) == null || !map2.containsKey(aweme.getAid()) || (c16h14 = this.d) == null || (map3 = c16h14.q) == null || !Intrinsics.areEqual(map3.get(aweme.getAid()), Boolean.TRUE))) {
                        String aid = aweme.getAid();
                        if (aid != null && (c16h13 = this.d) != null && (map = c16h13.q) != null) {
                            map.put(aid, Boolean.TRUE);
                        }
                        C16H1 c16h16 = this.d;
                        PoiBundle poiBundle = null;
                        if (c16h16 != null && (poiAlbumParams2 = c16h16.j) != null) {
                            screenMode = poiAlbumParams2.getScreenMode();
                        } else {
                            screenMode = null;
                        }
                        C16H1 c16h17 = this.d;
                        if (c16h17 != null && (c207622166f3 = c16h17.p) != null) {
                            iLIZJ = c207622166f3.LIZJ();
                        } else {
                            iLIZJ = 0;
                        }
                        int i = iFindFirstVisibleItemPosition + 1;
                        C16H1 c16h18 = this.d;
                        if (c16h18 != null && (poiAlbumParams = c16h18.j) != null) {
                            poiBundle = poiAlbumParams.getPoiBundle();
                        }
                        if (poiBundle != null) {
                            if (C160M.LIZJ(poiBundle.cityCode)) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "album_page");
                            eventMapBuilderNewBuilder.appendParam("previous_page", poiBundle.from);
                            eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBundle.backendType);
                            eventMapBuilderNewBuilder.appendParam("poi_id", poiBundle.poiId);
                            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str);
                            eventMapBuilderNewBuilder.appendParam("poi_enter_id", poiBundle.enterId);
                            eventMapBuilderNewBuilder.appendParam("75_full_flag", screenMode);
                            String aid2 = aweme.getAid();
                            String str2 = "";
                            if (aid2 == null) {
                                aid2 = "";
                            }
                            eventMapBuilderNewBuilder.appendParam("group_id", aid2);
                            AwemeStatistics statistics = aweme.getStatistics();
                            if (statistics != null) {
                                diggCount = statistics.getDiggCount();
                            } else {
                                diggCount = 0;
                            }
                            eventMapBuilderNewBuilder.appendParam("video_like", diggCount);
                            eventMapBuilderNewBuilder.appendParam("video_cnt", iLIZJ);
                            User author = aweme.getAuthor();
                            if (author != null && (uid = author.getUid()) != null) {
                                str2 = uid;
                            }
                            eventMapBuilderNewBuilder.appendParam("author_id", str2);
                            eventMapBuilderNewBuilder.appendParam("video_location", i);
                            eventMapBuilderNewBuilder.appendParam("top_tab_name", "视频");
                            eventMapBuilderNewBuilder.appendParam("poi_enter_page", poiBundle.from);
                            eventMapBuilderNewBuilder.appendParam("poi_enter_method", poiBundle.enterMethod);
                            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                            C1002310c54.LIZJ("show_poi_video_operation", mapBuilder);
                        }
                    }
                    if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                        iFindFirstVisibleItemPosition++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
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

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        RecyclerView recyclerView;
        super.setUserVisibleHint(z);
        C0WZF c0wzf = this.k;
        if (c0wzf != null) {
            Iterator it = ((LinkedHashMap) c0wzf.y).entrySet().iterator();
            while (it.hasNext()) {
                C0WZH c0wzh = (C0WZH) ((Reference) ((Map.Entry) it.next()).getValue()).get();
                if (c0wzh != null) {
                    c0wzh.m2(z);
                }
            }
        }
        if (z && (recyclerView = this.f) != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Qen
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.uV();
                }
            });
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Aweme aweme;
        C207622166f c207622166f;
        List<Aweme> listLIZLLL;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 21) {
            Object obj = event.LIZIZ;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
                C16H1 c16h1 = this.d;
                if (c16h1 != null) {
                    c16h1.r = aweme.getAid();
                }
                C16H1 c16h12 = this.d;
                if (c16h12 != null && (c207622166f = c16h12.p) != null && (listLIZLLL = c207622166f.LIZLLL()) != null) {
                    final int i = 0;
                    for (Object obj2 : listLIZLLL) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (TextUtils.equals(((Aweme) obj2).getAid(), aweme.getAid())) {
                            RecyclerView recyclerView = this.f;
                            if (recyclerView != null) {
                                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Qem
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        LinearLayoutManager linearLayoutManager;
                                        RecyclerView recyclerView2 = this.a.f;
                                        RecyclerView.LayoutManager layoutManager = null;
                                        if (recyclerView2 != null) {
                                            layoutManager = recyclerView2.getLayoutManager();
                                        }
                                        if ((layoutManager instanceof GridLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                                            int i3 = i;
                                            C166Y c166y = this.a;
                                            if (i3 == 0) {
                                                linearLayoutManager.scrollToPositionWithOffset(0, 0);
                                            } else if (i3 % 2 == 0) {
                                                linearLayoutManager.scrollToPositionWithOffset(i3, (int) UIUtils.dip2Px(c166y.getContext(), 250.0f));
                                            } else {
                                                linearLayoutManager.scrollToPositionWithOffset(i3, (int) UIUtils.dip2Px(c166y.getContext(), 150.0f));
                                            }
                                        }
                                    }
                                });
                            }
                            RecyclerView recyclerView2 = this.f;
                            if (recyclerView2 != null) {
                                viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(i);
                            }
                            Intrinsics.checkNotNull(viewHolderFindViewHolderForAdapterPosition, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.photopage.view.PoiVideoViewHolder");
                            vV((PoiVideoViewHolder) viewHolderFindViewHolderForAdapterPosition);
                            return;
                        }
                        i = i2;
                    }
                }
            }
        }
    }

    public final void vV(PoiVideoViewHolder poiVideoViewHolder) {
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        RecyclerView.LayoutManager layoutManager2;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        LinearLayoutManager linearLayoutManager2;
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof GridLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        int iFindLastVisibleItemPosition = 0;
        if (linearLayoutManager != null) {
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = 0;
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            layoutManager2 = recyclerView2.getLayoutManager();
        } else {
            layoutManager2 = null;
        }
        if ((layoutManager2 instanceof GridLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager2) != null) {
            iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
        }
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            RecyclerView recyclerView3 = this.f;
            if (recyclerView3 != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView3.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof PoiVideoViewHolder) {
                if (viewHolderFindViewHolderForAdapterPosition == poiVideoViewHolder) {
                    ((PoiVideoViewHolder) viewHolderFindViewHolderForAdapterPosition).o2();
                } else {
                    ((PoiVideoViewHolder) viewHolderFindViewHolderForAdapterPosition).b.LJII();
                }
            }
            if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<RequestStatus> mutableLiveData;
        MutableLiveData<RequestStatus> mutableLiveData2;
        MutableLiveData<AlbumPageStatus> mutableLiveData3;
        MutableLiveData<RequestStatus> mutableLiveData4;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d = (C16H1) C0XUD.LIZ(getActivity(), C16H1.class);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        builder.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS42S0100000_4(this, 465));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
        builder2.title(R.string.__res_0x7f116952);
        builder2.desc(R.string.__res_0x7f1169b3);
        builder2.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS42S0100000_4(this, 464));
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.jjs);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild2);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        ((DmtStatusView) _$_findCachedViewById(R.id.jjs)).setForceDarkTheme(Boolean.TRUE);
        C16H1 c16h1 = this.d;
        if (c16h1 != null) {
            C0WZF c0wzf = new C0WZF(c16h1);
            this.k = c0wzf;
            RecyclerView recyclerView2 = this.f;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(c0wzf);
            }
            C0WZF c0wzf2 = this.k;
            if (c0wzf2 != null) {
                c0wzf2.p = new GridLayoutManager.SpanSizeLookup() { // from class: X.166b
                    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                    public final int getSpanSize(int i) {
                        C0WZF c0wzf3 = this.LIZ.k;
                        if (c0wzf3 == null || c0wzf3.getItemViewType(i) != 0) {
                            return 1;
                        }
                        return 2;
                    }
                };
            }
            RecyclerView recyclerView3 = this.f;
            if (recyclerView3 != null) {
                recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.08mh
                    public final int a;

                    {
                        this.a = (int) UIUtils.dip2Px(this.b.getContext(), 4.0f);
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                        PoiAlbumParams poiAlbumParams;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        int childAdapterPosition = parent.getChildAdapterPosition(view2);
                        C16H1 c16h12 = this.b.d;
                        if (c16h12 != null && (poiAlbumParams = c16h12.j) != null && poiAlbumParams.getVideoDarkMode()) {
                            if (childAdapterPosition > 0) {
                                if (childAdapterPosition % 2 == 0) {
                                    int i = this.a;
                                    outRect.left = i;
                                    outRect.right = i * 2;
                                    return;
                                } else {
                                    int i2 = this.a;
                                    outRect.right = i2;
                                    outRect.left = i2 * 2;
                                    return;
                                }
                            }
                            return;
                        }
                        if (childAdapterPosition % 2 == 1) {
                            int i3 = this.a;
                            outRect.left = i3;
                            outRect.right = i3 * 2;
                        } else {
                            int i4 = this.a;
                            outRect.right = i4;
                            outRect.left = i4 * 2;
                        }
                    }
                });
            }
        }
        final Context context = getContext();
        if (context != null && (recyclerView = this.f) != null) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(context) { // from class: X.05Sq
                public final int a;

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.a = (int) UIUtils.dip2Px(context, 20.0f);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int itemCount = state.getItemCount();
                    if (itemCount > 0 && parent.getChildLayoutPosition(view2) == itemCount - 1) {
                        outRect.set(0, 0, 0, this.a);
                    }
                }
            });
        }
        C1315180kDh.LIZIZ(this.f, new InterfaceC1017920cUF() { // from class: X.166Z
            @Override // X.InterfaceC1017920cUF
            public final void preload() {
                C16H1 c16h12 = this.a.d;
                if (c16h12 != null) {
                    c16h12.bl1(4, false);
                }
                this.a.j = 4;
            }

            @Override // X.InterfaceC1017920cUF
            public final boolean hasMore() {
                C207622166f c207622166f;
                Boolean boolLIZ;
                C16H1 c16h12 = this.a.d;
                if (c16h12 != null && (c207622166f = c16h12.p) != null && (boolLIZ = c207622166f.LIZ()) != null) {
                    return boolLIZ.booleanValue();
                }
                return false;
            }

            @Override // X.InterfaceC1017920cUF
            public final void handleHasMore(boolean z) {
                C166Y c166y = this.a;
                if (z) {
                    C0WZF c0wzf3 = c166y.k;
                    if (c0wzf3 != null) {
                        c0wzf3.resetLoadMoreState();
                        return;
                    }
                    return;
                }
                C0WZF c0wzf4 = c166y.k;
                if (c0wzf4 == null) {
                    return;
                }
                c0wzf4.LLLLLLLLLL();
            }
        }, 5, true);
        RecyclerView recyclerView4 = this.f;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(new ASListenerS9S0100000_16(this, 4));
        }
        RecyclerView recyclerView5 = this.f;
        if (recyclerView5 != null) {
            FpsKit.INSTANCE.bindScrollFpsMonitor(recyclerView5, "life_album_video");
        }
        C16H1 c16h12 = this.d;
        if (c16h12 != null && (mutableLiveData4 = c16h12.w) != null) {
            mutableLiveData4.observe(this, new C2281508q2(new ALambdaS926S0100000_42(this, 420)));
        }
        C16H1 c16h13 = this.d;
        if (c16h13 != null && (mutableLiveData3 = c16h13.i) != null) {
            mutableLiveData3.observe(this, new C2281508q2(new ALambdaS926S0100000_42(this, 421)));
        }
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            C16H1 c16h14 = this.d;
            if (c16h14 != null && (mutableLiveData2 = c16h14.w) != null) {
                mutableLiveData2.setValue(RequestStatus.FAIL);
            }
        } else {
            C16H1 c16h15 = this.d;
            if (c16h15 != null && (mutableLiveData = c16h15.w) != null) {
                mutableLiveData.setValue(RequestStatus.LOADING);
            }
            C16H1 c16h16 = this.d;
            if (c16h16 != null) {
                c16h16.bl1(1, false);
            }
            this.j = 1;
        }
        C16H1 c16h17 = this.d;
        if (c16h17 != null && !c16h17.j.getVideoDarkMode()) {
            view.setBackgroundColor(-1);
            View view2 = this.g;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = this.h;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            int statusBarHeight = StatusBarUtil.getStatusBarHeight() + ((int) UIUtils.dip2Px(view.getContext(), 44.0f));
            FrameLayout frameLayout = this.e;
            if (frameLayout != null) {
                frameLayout.setPadding(0, statusBarHeight, 0, 0);
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d28ff, viewGroup, false);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t1p);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        this.l = gridLayoutManager;
        gridLayoutManager.setOrientation(1);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4ih_res_0x7f0ac600);
        this.f = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.l);
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s34);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s35);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
