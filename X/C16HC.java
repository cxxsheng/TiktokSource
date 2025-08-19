package X;

import Y.ASListenerS5S0101000_42;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.album.model.CustomAlbumViewModel;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16HC, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16HC extends C16HR {
    public static final /* synthetic */ int l = 0;
    public CustomAlbumViewModel d;
    public RecyclerView e;
    public C0WZB g;
    public GridLayoutManager h;
    public Integer j;
    public String k;
    public Map<Integer, View> c = new LinkedHashMap();
    public int f = 1;

    @Override // X.C16HR, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/album/page/PictureAlbumFragment";
    }

    @Override // X.C16HR, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PictureAlbumFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(i));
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

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.j = Integer.valueOf(arguments.getInt("tab_index"));
            this.k = arguments.getString("tab_id");
            arguments.getInt("scroll_index");
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<String> mutableLiveData;
        HashMap<String, CustomAlbumViewModel.RequestStatus> map;
        MutableLiveData<String> mutableLiveData2;
        HashMap<String, CustomAlbumViewModel.RequestStatus> map2;
        HashMap<String, AlbumPageInfo> map3;
        CustomAlbumViewModel customAlbumViewModel;
        MutableLiveData<String> mutableLiveData3;
        Integer num;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d = (CustomAlbumViewModel) C0XUD.LIZ(getActivity(), CustomAlbumViewModel.class);
        final String str = this.k;
        if (str != null && (num = this.j) != null) {
            int iIntValue = num.intValue();
            CustomAlbumViewModel customAlbumViewModel2 = this.d;
            if (customAlbumViewModel2 != null) {
                C0WZB c0wzb = new C0WZB(customAlbumViewModel2, str, iIntValue);
                this.g = c0wzb;
                RecyclerView recyclerView2 = this.e;
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(c0wzb);
                }
            }
            final Context context = getContext();
            if (context != null && (recyclerView = this.e) != null) {
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(context) { // from class: X.05Sl
                    public final int a;

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.a = (int) UIUtils.dip2Px(context, 70.0f);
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
            C1315180kDh.LIZIZ(this.e, new InterfaceC1017920cUF() { // from class: X.16HD
                @Override // X.InterfaceC1017920cUF
                public final void preload() {
                    CustomAlbumViewModel customAlbumViewModel3 = this.d;
                    if (customAlbumViewModel3 != null) {
                        customAlbumViewModel3.Yk1(4, str);
                    }
                    this.f = 4;
                }

                @Override // X.InterfaceC1017920cUF
                public final boolean hasMore() {
                    HashMap<String, AlbumPageInfo> map4;
                    AlbumPageInfo albumPageInfo;
                    Boolean hasMore;
                    CustomAlbumViewModel customAlbumViewModel3 = this.d;
                    if (customAlbumViewModel3 != null && (map4 = customAlbumViewModel3.h) != null && (albumPageInfo = map4.get(str)) != null && (hasMore = albumPageInfo.getHasMore()) != null) {
                        return hasMore.booleanValue();
                    }
                    return false;
                }

                @Override // X.InterfaceC1017920cUF
                public final void handleHasMore(boolean z) {
                    C16HC c16hc = this;
                    if (z) {
                        C0WZB c0wzb2 = c16hc.g;
                        if (c0wzb2 != null) {
                            c0wzb2.resetLoadMoreState();
                            return;
                        }
                        return;
                    }
                    C0WZB c0wzb3 = c16hc.g;
                    if (c0wzb3 == null) {
                        return;
                    }
                    c0wzb3.LLLLLLLLLL();
                }
            }, 5, true);
            RecyclerView recyclerView3 = this.e;
            if (recyclerView3 != null) {
                recyclerView3.addOnScrollListener(new ASListenerS5S0101000_42(this, iIntValue, 0));
            }
        }
        String str2 = this.k;
        if (str2 != null && (customAlbumViewModel = this.d) != null && (mutableLiveData3 = customAlbumViewModel.j) != null) {
            mutableLiveData3.observe(this, new C510790Jtq(new ALambdaS167S1100000_42(str2, this, 14)));
        }
        String str3 = this.k;
        if (str3 != null) {
            CustomAlbumViewModel customAlbumViewModel3 = this.d;
            if (customAlbumViewModel3 == null || (map3 = customAlbumViewModel3.h) == null || map3.get(str3) == null) {
                if (!NetworkUtils.isNetworkAvailable(getContext())) {
                    CustomAlbumViewModel customAlbumViewModel4 = this.d;
                    if (customAlbumViewModel4 != null && (map2 = customAlbumViewModel4.k) != null) {
                        map2.put(str3, CustomAlbumViewModel.RequestStatus.FAIL);
                    }
                    CustomAlbumViewModel customAlbumViewModel5 = this.d;
                    if (customAlbumViewModel5 != null && (mutableLiveData2 = customAlbumViewModel5.j) != null) {
                        mutableLiveData2.setValue(str3);
                        return;
                    }
                    return;
                }
                CustomAlbumViewModel customAlbumViewModel6 = this.d;
                if (customAlbumViewModel6 != null && (map = customAlbumViewModel6.k) != null) {
                    map.put(str3, CustomAlbumViewModel.RequestStatus.LOADING);
                }
                CustomAlbumViewModel customAlbumViewModel7 = this.d;
                if (customAlbumViewModel7 != null && (mutableLiveData = customAlbumViewModel7.j) != null) {
                    mutableLiveData.setValue(str3);
                }
                CustomAlbumViewModel customAlbumViewModel8 = this.d;
                if (customAlbumViewModel8 != null) {
                    customAlbumViewModel8.Yk1(1, str3);
                }
                this.f = 1;
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d28a1, viewGroup, false);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        this.h = gridLayoutManager;
        gridLayoutManager.setOrientation(1);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ah6);
        this.e = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.h);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
