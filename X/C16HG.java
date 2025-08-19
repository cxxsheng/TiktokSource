package X;

import Y.AObserverS125S1100000_42;
import Y.ASListenerS5S0101000_42;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.model.album.AlbumPageInfo;
import com.bytedance.locallife.pdp.album.model.CustomAlbumViewModel;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16HG, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16HG extends C16HQ {
    public static final /* synthetic */ int l = 0;
    public CustomAlbumViewModel c;
    public RecyclerView d;
    public DmtStatusView e;
    public int f = 1;
    public C16H7 g;
    public GridLayoutManager h;
    public Integer j;
    public String k;

    @Override // X.C16HQ, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/locallife/pdp/album/page/PictureAlbumFragment";
    }

    @Override // X.C16HQ, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PictureAlbumFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.j = Integer.valueOf(arguments.getInt("tab_index"));
            this.k = arguments.getString("tab_id");
            arguments.getInt("scroll_index");
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [X.16HH] */
    @Override // androidx.fragment.app.Fragment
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
        FragmentActivity activity = getActivity();
        ViewModel viewModel = null;
        if (activity != null) {
            viewModel = ViewModelProviders.of(activity).get((Class<ViewModel>) CustomAlbumViewModel.class);
        }
        this.c = (CustomAlbumViewModel) viewModel;
        final String str = this.k;
        if (str != null && (num = this.j) != null) {
            int iIntValue = num.intValue();
            CustomAlbumViewModel customAlbumViewModel2 = this.c;
            if (customAlbumViewModel2 != null) {
                C16H7 c16h7 = new C16H7(iIntValue, customAlbumViewModel2, str);
                this.g = c16h7;
                RecyclerView recyclerView2 = this.d;
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(c16h7);
                }
            }
            final Context context = getContext();
            if (context != null && (recyclerView = this.d) != null) {
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(context) { // from class: X.05Sj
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
            final Context applicationContext = HostServiceUtilsKt.LJJII().getApplicationContext();
            RecyclerView recyclerView3 = this.d;
            ?? r2 = new C16IA() { // from class: X.16HH
                @Override // X.C16IA
                public final void LIZ() {
                    C16H7 c16h72 = this.LIZ.g;
                    if (c16h72 != null) {
                        C16HM c16hm = c16h72.h;
                        if (c16hm != null) {
                            ((DmtStatusView) c16hm.itemView).showEmpty();
                        }
                        c16h72.b = 1;
                    }
                }

                @Override // X.C16IA
                public final void preload() {
                    CustomAlbumViewModel customAlbumViewModel3 = this.LIZ.c;
                    if (customAlbumViewModel3 != null) {
                        customAlbumViewModel3.Yk1(4, str);
                    }
                    this.LIZ.f = 4;
                }

                @Override // X.C16IA
                public final boolean hasMore() {
                    HashMap<String, AlbumPageInfo> map4;
                    AlbumPageInfo albumPageInfo;
                    Boolean hasMore;
                    CustomAlbumViewModel customAlbumViewModel3 = this.LIZ.c;
                    if (customAlbumViewModel3 != null && (map4 = customAlbumViewModel3.h) != null && (albumPageInfo = map4.get(str)) != null && (hasMore = albumPageInfo.getHasMore()) != null) {
                        return hasMore.booleanValue();
                    }
                    return false;
                }
            };
            recyclerView3.addOnScrollListener(new RecyclerView.OnScrollListener(applicationContext) { // from class: X.0aUO
                public final int a;

                {
                    if (applicationContext != null) {
                        this.a = ViewConfiguration.get(applicationContext).getScaledTouchSlop();
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView4, int i) {
                    super.onScrollStateChanged(recyclerView4, i);
                    if (i == 0) {
                        Fresco.getImagePipeline().resume();
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView4, int i, int i2) {
                    super.onScrolled(recyclerView4, i, i2);
                    int iAbs = Math.abs(i2);
                    if (recyclerView4.getScrollState() == 1 && iAbs < this.a) {
                        Fresco.getImagePipeline().resume();
                        return;
                    }
                    if (recyclerView4.getScrollState() == 1 && iAbs >= this.a) {
                        Fresco.getImagePipeline().pause();
                    } else {
                        if (recyclerView4.getScrollState() != 2) {
                            return;
                        }
                        Fresco.getImagePipeline().pause();
                    }
                }
            });
            C16I9 c16i9 = new C16I9(recyclerView3, r2);
            c16i9.LJI = 5;
            recyclerView3.setOnFlingListener(c16i9);
            RecyclerView recyclerView4 = this.d;
            if (recyclerView4 != null) {
                recyclerView4.addOnScrollListener(new ASListenerS5S0101000_42(this, iIntValue, 2));
            }
        }
        String str2 = this.k;
        if (str2 != null && (customAlbumViewModel = this.c) != null && (mutableLiveData3 = customAlbumViewModel.j) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new AObserverS125S1100000_42(this, str2, 3));
        }
        String str3 = this.k;
        if (str3 != null) {
            CustomAlbumViewModel customAlbumViewModel3 = this.c;
            if (customAlbumViewModel3 == null || (map3 = customAlbumViewModel3.h) == null || map3.get(str3) == null) {
                if (!NetworkUtils.isNetworkAvailable(getContext())) {
                    CustomAlbumViewModel customAlbumViewModel4 = this.c;
                    if (customAlbumViewModel4 != null && (map2 = customAlbumViewModel4.k) != null) {
                        map2.put(str3, CustomAlbumViewModel.RequestStatus.FAIL);
                    }
                    CustomAlbumViewModel customAlbumViewModel5 = this.c;
                    if (customAlbumViewModel5 != null && (mutableLiveData2 = customAlbumViewModel5.j) != null) {
                        mutableLiveData2.setValue(str3);
                        return;
                    }
                    return;
                }
                CustomAlbumViewModel customAlbumViewModel6 = this.c;
                if (customAlbumViewModel6 != null && (map = customAlbumViewModel6.k) != null) {
                    map.put(str3, CustomAlbumViewModel.RequestStatus.LOADING);
                }
                CustomAlbumViewModel customAlbumViewModel7 = this.c;
                if (customAlbumViewModel7 != null && (mutableLiveData = customAlbumViewModel7.j) != null) {
                    mutableLiveData.setValue(str3);
                }
                CustomAlbumViewModel customAlbumViewModel8 = this.c;
                if (customAlbumViewModel8 != null) {
                    customAlbumViewModel8.Yk1(1, str3);
                }
                this.f = 1;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d0e, viewGroup, false);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        this.h = gridLayoutManager;
        gridLayoutManager.setOrientation(1);
        this.d = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ah6);
        this.e = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jjs);
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.h);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
