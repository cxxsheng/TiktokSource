package X;

import Y.ACListenerS41S0100000_3;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.search.impl.search.ILiveSearchApi;
import com.bytedance.android.live.search.impl.search.LiveSearchPresenter;
import com.bytedance.android.live.search.impl.search.model.LiveSearchResultParam;
import com.bytedance.android.live.search.impl.search.viewmodel.LiveSearchIntermediateViewModel;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BBL, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BBL extends C04YA implements C0BBQ<C0BBR>, InterfaceC1017950cUI {
    public RecyclerView c;
    public View d;
    public C286100B3d e;
    public boolean f;
    public LiveSearchIntermediateViewModel g;
    public final LiveSearchPresenter h = new LiveSearchPresenter(this);
    public String j = "";
    public C285670B1m k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f1386m;
    public boolean n;
    public View o;
    public View p;
    public View q;
    public View r;
    public C0BBT s;

    /* renamed from: t, reason: collision with root package name */
    public View f1387t;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/search/impl/search/LiveSearchContainerFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveSearchContainerFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a216";
    }

    @Override // X.InterfaceC1017950cUI
    public final void handleHasMore(boolean z) {
    }

    @Override // X.C0BBQ
    public final void showLoadMoreLoading() {
    }

    @Override // X.InterfaceC1017950cUI
    public final boolean hasMore() {
        return this.f;
    }

    @Override // X.C0BBQ
    public final void JS() {
        View view = this.d;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.l;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.o;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        this.f = false;
    }

    @Override // X.C0BBQ
    public final void showLoading() {
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.l;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.o;
        if (view3 != null) {
            view3.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1017950cUI
    public final void preload() {
        String str;
        if (this.f) {
            LiveSearchPresenter liveSearchPresenter = this.h;
            String keyWord = this.j;
            liveSearchPresenter.getClass();
            Intrinsics.checkNotNullParameter(keyWord, "keyWord");
            if (!liveSearchPresenter.LIZIZ) {
                if (liveSearchPresenter.LJII instanceof C0BBU) {
                    liveSearchPresenter.LJIIIZ.LIZIZ(keyWord, true);
                    return;
                }
                liveSearchPresenter.LIZIZ = true;
                liveSearchPresenter.LIZ.showLoadMoreLoading();
                ILiveSearchApi iLiveSearchApi = (ILiveSearchApi) LiveClient.get().getService(ILiveSearchApi.class);
                long j = liveSearchPresenter.LIZJ;
                if (TextUtils.isEmpty(liveSearchPresenter.LJI)) {
                    str = "normal_search";
                } else {
                    str = liveSearchPresenter.LJI;
                }
                String str2 = liveSearchPresenter.LIZLLL;
                String needPersonalRecommend = ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).getNeedPersonalRecommend();
                if (needPersonalRecommend == null) {
                    needPersonalRecommend = ProfileManager.VERSION;
                }
                Observable<C0BBN> observableSearchLiveList = iLiveSearchApi.searchLiveList("https://search.amemv.com/aweme/v1/live/search/", j, keyWord, 12, str, "aweme_live_square", str2, needPersonalRecommend, null);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                liveSearchPresenter.LJIIIIZZ = observableSearchLiveList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(liveSearchPresenter, 530), 294), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(liveSearchPresenter, 531), 294));
            }
        }
    }

    @Override // X.C0BBQ
    public final void showLoadMoreError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.f = false;
    }

    @Override // X.C0BBQ
    public final void showLoadError(Exception exc) {
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.o;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.f = false;
        View view3 = this.l;
        if (view3 != null) {
            view3.setVisibility(0);
        }
    }

    @Override // X.C0BBQ
    public final void Oi(boolean z) {
        int i;
        View view = this.o;
        int i2 = 0;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.l;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.d;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.q;
        if (view4 != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view4.setVisibility(i);
        }
        View view5 = this.p;
        if (view5 != null) {
            if (z) {
                i2 = 8;
            }
            view5.setVisibility(i2);
        }
    }

    public final void uV(boolean z) {
        Map<String, String> map;
        String str;
        String str2;
        LiveData liveData;
        LiveSearchResultParam liveSearchResultParam;
        String str3;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(LiveSearchLog.class);
        if (filter != null && (map = filter.getMap()) != null) {
            String str4 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("is_recommend", str);
            if (z) {
                if (this.n) {
                    str3 = "10";
                } else {
                    str3 = "21";
                }
                map.put("channel_id", str3);
            } else {
                map.remove("channel_id");
            }
            LiveSearchIntermediateViewModel liveSearchIntermediateViewModel = this.g;
            if (liveSearchIntermediateViewModel != null && (liveData = (LiveData) liveSearchIntermediateViewModel.c.getValue()) != null && (liveSearchResultParam = (LiveSearchResultParam) liveData.getValue()) != null) {
                if (!liveSearchResultParam.isHintSearch()) {
                    str4 = "0";
                }
                map.put("is_default_search", str4);
            }
            C285670B1m c285670B1m = this.k;
            if (c285670B1m == null || (str2 = c285670B1m.LJFF) == null) {
                str2 = "";
            }
            map.put("previous_page", str2);
        }
    }

    @Override // X.C0BBQ
    public final void fw(JsonObject jsonObject, String implId) {
        LiveData liveData;
        LiveSearchResultParam liveSearchResultParam;
        String str;
        Intrinsics.checkNotNullParameter(implId, "implId");
        LiveSearchIntermediateViewModel liveSearchIntermediateViewModel = this.g;
        if (liveSearchIntermediateViewModel != null && (liveData = (LiveData) liveSearchIntermediateViewModel.c.getValue()) != null && (liveSearchResultParam = (LiveSearchResultParam) liveData.getValue()) != null) {
            String keyword = liveSearchResultParam.getKeyword();
            if (keyword == null) {
                keyword = "";
            }
            String enterMethod = liveSearchResultParam.getEnterMethod();
            if (jsonObject == null) {
                jsonObject = new JsonObject();
            }
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            HashMap map = new HashMap();
            map.put("enter_from", "live_square");
            map.put("enter_method", enterMethod);
            map.put("search_type", "live_square");
            map.put("search_keyword", keyword);
            map.put("log_pb", jsonObject.toString());
            map.put("impl_id", implId);
            C2359291HGy.LIZLLL().sendLogWithPrefixCheck("search", false, map, new Object[0]);
            HashMap map2 = new HashMap();
            if (OrientationUtils.LJIIL()) {
                str = "landscape";
            } else {
                str = "portrait";
            }
            map2.put("screen_direction", str);
            map2.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            C2359291HGy.LIZLLL().sendLog("livesdk_drawer_search_confirm", map2, Room.class);
        }
    }

    public final void vV(String keyword, boolean z) {
        LiveData liveData;
        LiveSearchResultParam liveSearchResultParam;
        int i;
        String str;
        String str2;
        List<C0BBR> listLJFF;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C286100B3d c286100B3d = this.e;
        if (c286100B3d != null) {
            c286100B3d.LLLLIL("", new ArrayList());
            C286100B3d c286100B3d2 = this.e;
            if (c286100B3d2 != null) {
                c286100B3d2.notifyDataSetChanged();
            }
            View view = this.f1387t;
            if (view != null) {
                view.setVisibility(8);
            }
            this.j = keyword;
            String enterMethod = null;
            if (z) {
                LiveSearchPresenter liveSearchPresenter = this.h;
                boolean z2 = this.n;
                liveSearchPresenter.getClass();
                C0BBM c0bbm = liveSearchPresenter.LJIIIZ;
                if (z2) {
                    i = 10;
                } else {
                    i = 21;
                }
                c0bbm.LIZJ = i;
                if (z2) {
                    str = "homepage_fresh-live_cover";
                } else {
                    str = "live_merge-live_cover";
                }
                c0bbm.LIZLLL = str;
                C0BBN c0bbn = C0BBF.LJFF;
                if (c0bbn != null && (listLJFF = c0bbn.LJFF()) != null && (!listLJFF.isEmpty())) {
                    liveSearchPresenter.LJII = c0bbn.LIZ();
                    liveSearchPresenter.LIZIZ = false;
                    liveSearchPresenter.LJ = c0bbn.LIZLLL();
                    liveSearchPresenter.LIZJ = c0bbn.LIZJ();
                    liveSearchPresenter.LIZLLL = c0bbn.LJ();
                    boolean z3 = c0bbn instanceof C0BBU;
                    if (z3) {
                        liveSearchPresenter.LJIIIZ.LJ = ((C0BBU) c0bbn).LJII;
                    }
                    List<C0BBR> listLJFF2 = c0bbn.LJFF();
                    if (listLJFF2 != null && (!listLJFF2.isEmpty())) {
                        liveSearchPresenter.LIZ.wF(listLJFF2, liveSearchPresenter.LJ, keyword, z3);
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                }
                if (TextUtils.isEmpty(liveSearchPresenter.LJI)) {
                    str2 = "normal_search";
                } else {
                    str2 = liveSearchPresenter.LJI;
                }
                liveSearchPresenter.LIZ(keyword, str2, z2);
                return;
            }
            LiveSearchIntermediateViewModel liveSearchIntermediateViewModel = this.g;
            if (liveSearchIntermediateViewModel != null && (liveData = (LiveData) liveSearchIntermediateViewModel.c.getValue()) != null && (liveSearchResultParam = (LiveSearchResultParam) liveData.getValue()) != null) {
                enterMethod = liveSearchResultParam.getEnterMethod();
            }
            this.h.LIZ(keyword, enterMethod, this.n);
            return;
        }
        this.s = new C0BBT(this, keyword, z);
    }

    @Override // X.C0BBQ
    public final void LN(List list, boolean z) {
        String requestId;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(list, "list");
        C286100B3d c286100B3d = this.e;
        if (c286100B3d != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0BBP c0bbpLIZ = ((C0BBR) it.next()).LIZ();
                if (c0bbpLIZ != null) {
                    arrayList.add(c0bbpLIZ);
                }
            }
            ((ArrayList) c286100B3d.c).addAll(arrayList);
            c286100B3d.notifyItemRangeInserted(((ArrayList) c286100B3d.c).size() - arrayList.size(), arrayList.size());
            C285670B1m c285670B1m = c286100B3d.b;
            if (c285670B1m != null) {
                List<C0BBP> list2 = c286100B3d.c;
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = ((ArrayList) list2).iterator();
                while (it2.hasNext()) {
                    Room roomLIZIZ = ((C0BBP) it2.next()).LIZIZ();
                    if (roomLIZIZ != null && (lValueOf = Long.valueOf(roomLIZIZ.getId())) != null) {
                        arrayList2.add(lValueOf);
                    }
                }
                c285670B1m.LIZIZ = CollectionsKt___CollectionsKt.toLongArray(arrayList2);
            }
            C285670B1m c285670B1m2 = c286100B3d.b;
            if (c285670B1m2 != null) {
                List<C0BBP> list3 = c286100B3d.c;
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = ((ArrayList) list3).iterator();
                while (it3.hasNext()) {
                    arrayList3.add(Integer.valueOf(ArgumentsBuilder.LJ(((C0BBP) it3.next()).LIZIZ())));
                }
                c285670B1m2.LIZJ = CollectionsKt___CollectionsKt.toIntArray(arrayList3);
            }
            C285670B1m c285670B1m3 = c286100B3d.b;
            if (c285670B1m3 != null) {
                List<C0BBP> list4 = c286100B3d.c;
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = ((ArrayList) list4).iterator();
                while (it4.hasNext()) {
                    Room roomLIZIZ2 = ((C0BBP) it4.next()).LIZIZ();
                    if (roomLIZIZ2 != null && (requestId = roomLIZIZ2.getRequestId()) != null) {
                        arrayList4.add(requestId);
                    }
                }
                c285670B1m3.LIZLLL = (String[]) arrayList4.toArray(new String[0]);
            }
            C285670B1m c285670B1m4 = c286100B3d.b;
            if (c285670B1m4 != null) {
                List<C0BBP> list5 = c286100B3d.c;
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                Iterator it5 = ((ArrayList) list5).iterator();
                while (it5.hasNext()) {
                    arrayList5.add(((C0BBP) it5.next()).LIZ());
                }
                c285670B1m4.LJ = (String[]) arrayList5.toArray(new String[0]);
            }
        }
        this.f = z;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        RecyclerView recyclerView;
        FragmentActivity fragmentActivity;
        String strLJJIII;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4142, viewGroup, false);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.e = new C286100B3d(activity, this.k);
        }
        this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.recycler_view);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e___res_0x7f0a2646);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.osq);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oss);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.osr);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1dp_res_0x7f0ab255);
        this.f1387t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o_m_res_0x7f0a65d8);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o_l_res_0x7f0a65d7);
        if (textView != null) {
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness != null && iHostBusiness.isEnablePersonalRecommend()) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aeab);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aeac);
            }
            textView.setText(strLJJIII);
        }
        View view = this.r;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 94));
        }
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r36);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xfs);
        this.f1386m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 220));
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0BBW
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    return 1;
                }
            });
            recyclerView2.setLayoutManager(gridLayoutManager);
            C1017940cUH c1017940cUH = new C1017940cUH(recyclerView2, this);
            c1017940cUH.LJI = 2;
            recyclerView2.setOnFlingListener(c1017940cUH);
            recyclerView2.setAdapter(this.e);
            recyclerView2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#f3000000"));
            RecyclerView recyclerView3 = this.c;
            if (recyclerView3 != null) {
                recyclerView3.setPadding(recyclerView3.getPaddingLeft(), recyclerView3.getPaddingTop(), recyclerView3.getPaddingRight(), recyclerView3.getPaddingBottom());
            }
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BLE
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    int iLIZJ;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (view2.getVisibility() == 0) {
                        iLIZJ = C1621630sBy.LIZJ(3.0f);
                    } else {
                        iLIZJ = 0;
                    }
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                    RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                    if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && ((StaggeredGridLayoutManager.LayoutParams) layoutParams2).isFullSpan()) {
                        iLIZJ = C1621630sBy.LIZJ(3.0f);
                    }
                    int iLIZJ2 = C1621630sBy.LIZJ(1.5f);
                    outRect.set(iLIZJ2, iLIZJ, iLIZJ2, 0);
                }
            });
        }
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            this.g = (LiveSearchIntermediateViewModel) ViewModelProviders.of(fragmentActivity).get(LiveSearchIntermediateViewModel.class);
        }
        C0BBT c0bbt = this.s;
        if (c0bbt != null) {
            c0bbt.run();
        }
        this.s = null;
        if (C286110B3e.LIZIZ() && OrientationUtils.LJIIL() && (recyclerView = this.c) != null) {
            recyclerView.setBackgroundColor(0);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.C0BBQ
    public final void GA(List list, boolean z, String keyword, boolean z2) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        View view = this.l;
        int i = 8;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.o;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        C286100B3d c286100B3d = this.e;
        if (c286100B3d != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0BBP c0bbpLIZ = ((C0BBR) it.next()).LIZ();
                if (c0bbpLIZ != null) {
                    arrayList.add(c0bbpLIZ);
                }
            }
            c286100B3d.LLLLIL(keyword, arrayList);
        }
        this.f = z;
        View view4 = this.f1387t;
        if (view4 != null) {
            if (z2) {
                i = 0;
            }
            view4.setVisibility(i);
        }
        if (z && list.size() <= 6) {
            preload();
        }
        uV(z2);
    }

    @Override // X.C0BBQ
    public final void wF(List list, boolean z, String keyword, boolean z2) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        View view = this.l;
        int i = 8;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.o;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        C286100B3d c286100B3d = this.e;
        if (c286100B3d != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0BBP c0bbpLIZ = ((C0BBR) it.next()).LIZ();
                if (c0bbpLIZ != null) {
                    arrayList.add(c0bbpLIZ);
                }
            }
            c286100B3d.LLLLIL(keyword, arrayList);
        }
        this.f = z;
        View view4 = this.f1387t;
        if (view4 != null) {
            if (z2) {
                i = 0;
            }
            view4.setVisibility(i);
        }
        uV(z2);
    }
}
