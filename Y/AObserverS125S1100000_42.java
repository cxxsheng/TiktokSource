package Y;

import X.AnonymousClass0220;
import X.C16H7;
import X.C16HF;
import X.C16HG;
import X.C16OJ;
import X.C16TP;
import X.C1912220zkf;
import X.C20821716Tc;
import X.C963540b4X;
import X.InterfaceC1912620zlJ;
import X.InterfaceC497740JXd;
import android.content.Context;
import android.widget.Toast;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.common.model.LynxDitoModel;
import com.bytedance.locallife.model.album.AlbumPageInfo;
import com.bytedance.locallife.model.album.PhotoData;
import com.bytedance.locallife.pdp.album.model.CustomAlbumViewModel;
import com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView;
import com.bytedance.locallife.pdp.container.view.GoodsDetailNewLynxView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class AObserverS125S1100000_42 implements Observer {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
        }
    }

    public static final void onChanged$2(AObserverS125S1100000_42 aObserverS125S1100000_42, Object obj) {
        String str = aObserverS125S1100000_42.s0;
        InterfaceC497740JXd interfaceC497740JXd = (InterfaceC497740JXd) aObserverS125S1100000_42.l1;
        List list = (List) obj;
        CommerceModel commerceModel = new CommerceModel();
        commerceModel.setZipUri(str);
        if (!list.isEmpty()) {
            commerceModel.setRecommendAnchor(GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), list));
        }
        interfaceC497740JXd.LIZ(commerceModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    public static final void onChanged$0(AObserverS125S1100000_42 aObserverS125S1100000_42, Object obj) {
        C16OJ c16oj;
        String str;
        C963540b4X it = (C963540b4X) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Set<String> setKeySet = it.LIZ.keySet();
        GoodsDetailBaseLynxView goodsDetailBaseLynxView = (GoodsDetailBaseLynxView) aObserverS125S1100000_42.l1;
        String str2 = aObserverS125S1100000_42.s0;
        for (Object obj2 : setKeySet) {
            if (!C20821716Tc.LIZ(goodsDetailBaseLynxView.getPage().getFragment()) && Intrinsics.areEqual(obj2, AnonymousClass0220.LIZ(str2)) && (c16oj = it.LIZ.get(obj2)) != null) {
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                if (interfaceC1912620zlJLJIIIIZZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preRequestLiveData: ");
                    sb.append(ThreadMethodProxy.currentThread());
                    sb.append(" - ");
                    ?? model = goodsDetailBaseLynxView.getModel();
                    if (model != 0) {
                        str = model.LIZIZ.LIZIZ;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    interfaceC1912620zlJLJIIIIZZ.i("GoodsDetailLynxView", StringBuilderCache.release(sb));
                }
                if (goodsDetailBaseLynxView.o3) {
                    C16TP c16tpE5 = goodsDetailBaseLynxView.getPage().E5();
                    if (c16tpE5 != null) {
                        c16tpE5.LIZIZ(goodsDetailBaseLynxView.getDitoViewModel(), goodsDetailBaseLynxView.getDelegate(), (LynxDitoModel) goodsDetailBaseLynxView.getModel(), c16oj);
                    }
                    goodsDetailBaseLynxView.C3 = null;
                } else {
                    goodsDetailBaseLynxView.C3 = c16oj;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    public static final void onChanged$1(AObserverS125S1100000_42 aObserverS125S1100000_42, Object obj) {
        C16OJ c16oj;
        String str;
        C963540b4X it = (C963540b4X) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Set<String> setKeySet = it.LIZ.keySet();
        GoodsDetailNewLynxView goodsDetailNewLynxView = (GoodsDetailNewLynxView) aObserverS125S1100000_42.l1;
        String str2 = aObserverS125S1100000_42.s0;
        for (Object obj2 : setKeySet) {
            if (!C20821716Tc.LIZ(goodsDetailNewLynxView.P2.getFragment()) && Intrinsics.areEqual(obj2, AnonymousClass0220.LIZ(str2)) && (c16oj = it.LIZ.get(obj2)) != null) {
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                if (interfaceC1912620zlJLJIIIIZZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preRequestLiveData: ");
                    sb.append(ThreadMethodProxy.currentThread());
                    sb.append(" - ");
                    ?? model = goodsDetailNewLynxView.getModel();
                    if (model != 0) {
                        str = model.LIZIZ.LIZIZ;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    interfaceC1912620zlJLJIIIIZZ.i("GoodsDetailNewLynxView", StringBuilderCache.release(sb));
                }
                if (goodsDetailNewLynxView.L0) {
                    C16TP c16tpE5 = goodsDetailNewLynxView.P2.E5();
                    if (c16tpE5 != null) {
                        c16tpE5.LIZIZ(goodsDetailNewLynxView.getDitoViewModel(), goodsDetailNewLynxView.getDelegate(), (LynxDitoModel) goodsDetailNewLynxView.getModel(), c16oj);
                    }
                    goodsDetailNewLynxView.P0 = null;
                } else {
                    goodsDetailNewLynxView.P0 = c16oj;
                }
            }
        }
    }

    public static final void onChanged$3(AObserverS125S1100000_42 aObserverS125S1100000_42, Object obj) {
        HashMap<String, CustomAlbumViewModel.RequestStatus> map;
        CustomAlbumViewModel.RequestStatus requestStatus;
        String str;
        DmtStatusView dmtStatusView;
        HashMap<String, AlbumPageInfo> map2;
        AlbumPageInfo albumPageInfo;
        int size;
        C16H7 c16h7;
        List<T> list;
        List<T> list2;
        if (((String) obj).equals(aObserverS125S1100000_42.s0)) {
            CustomAlbumViewModel customAlbumViewModel = ((C16HG) aObserverS125S1100000_42.l1).c;
            String str2 = null;
            if (customAlbumViewModel != null && (map = customAlbumViewModel.k) != null && (requestStatus = map.get(aObserverS125S1100000_42.s0)) != null) {
                int i = C16HF.LIZ[requestStatus.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            DmtStatusView dmtStatusView2 = ((C16HG) aObserverS125S1100000_42.l1).e;
                            if (dmtStatusView2 != null) {
                                dmtStatusView2.setVisibility(8);
                            }
                            RecyclerView recyclerView = ((C16HG) aObserverS125S1100000_42.l1).d;
                            if (recyclerView != null) {
                                recyclerView.setVisibility(0);
                            }
                            CustomAlbumViewModel customAlbumViewModel2 = ((C16HG) aObserverS125S1100000_42.l1).c;
                            if (customAlbumViewModel2 != null && (map2 = customAlbumViewModel2.h) != null && (albumPageInfo = map2.get(aObserverS125S1100000_42.s0)) != null) {
                                C16HG c16hg = (C16HG) aObserverS125S1100000_42.l1;
                                List<PhotoData> photoData = albumPageInfo.getPhotoData();
                                if (photoData != null) {
                                    C16H7 c16h72 = c16hg.g;
                                    if (c16h72 != null && c16h72.j == null && c16h72 != null) {
                                        c16h72.j = new ArrayList();
                                        c16h72.notifyDataSetChanged();
                                    }
                                    C16H7 c16h73 = c16hg.g;
                                    if (c16h73 != null && (list2 = c16h73.j) != 0) {
                                        size = list2.size();
                                    } else {
                                        size = 0;
                                    }
                                    int size2 = photoData.size();
                                    if (size2 > size) {
                                        int size3 = photoData.size();
                                        for (int i2 = 0; i2 < size3; i2++) {
                                            if (i2 >= size && (c16h7 = c16hg.g) != null && (list = c16h7.j) != 0) {
                                                final PhotoData photoData2 = photoData.get(i2);
                                                list.add(new Object(photoData2) { // from class: X.0WZJ
                                                    public final int LIZ;
                                                    public final Object LIZIZ;

                                                    public final Object[] LIZ() {
                                                        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
                                                    }

                                                    public final boolean equals(Object obj2) {
                                                        if (this == obj2) {
                                                            return true;
                                                        }
                                                        if (obj2 instanceof C0WZJ) {
                                                            return CheckNpe.checkEqual(((C0WZJ) obj2).LIZ(), LIZ());
                                                        }
                                                        return false;
                                                    }

                                                    public final int hashCode() {
                                                        return Objects.hash(LIZ());
                                                    }

                                                    public final String toString() {
                                                        return CheckNpe.toStringFormat("PictureRecyclerViewAdapter$AlbumData:%s,%s", LIZ());
                                                    }

                                                    {
                                                        Intrinsics.checkNotNullParameter(photoData2, "data");
                                                        this.LIZ = 0;
                                                        this.LIZIZ = photoData2;
                                                    }
                                                });
                                            }
                                        }
                                        C16H7 c16h74 = c16hg.g;
                                        if (c16h74 != null) {
                                            c16h74.notifyItemRangeChanged(size, size2 - size);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C16HG c16hg2 = (C16HG) aObserverS125S1100000_42.l1;
                    if (c16hg2.f == 1 && (dmtStatusView = c16hg2.e) != null) {
                        dmtStatusView.showLoading();
                        return;
                    }
                    return;
                }
                C16HG c16hg3 = (C16HG) aObserverS125S1100000_42.l1;
                if (c16hg3.f == 1) {
                    DmtStatusView dmtStatusView3 = c16hg3.e;
                    if (dmtStatusView3 != null) {
                        dmtStatusView3.showError();
                        return;
                    }
                    return;
                }
                CustomAlbumViewModel customAlbumViewModel3 = c16hg3.c;
                if (customAlbumViewModel3 != null) {
                    str = customAlbumViewModel3.l;
                } else {
                    str = null;
                }
                if (C1912220zkf.LJIIIZ(str)) {
                    Context context = ((C16HG) aObserverS125S1100000_42.l1).getContext();
                    CustomAlbumViewModel customAlbumViewModel4 = ((C16HG) aObserverS125S1100000_42.l1).c;
                    if (customAlbumViewModel4 != null) {
                        str2 = customAlbumViewModel4.l;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str2, 0));
                }
            }
        }
    }

    public AObserverS125S1100000_42(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
