package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.GalleryModel;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4PhotoWithTitleVH;
import com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4VideoPlayerCompatVH;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CvJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333340CvJ extends C343520DRz {
    public final InterfaceC333590Cvi g;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Unit> f1476m;
    public InterfaceC333620Cvl n;
    public C333380CvN p;
    public List<? extends InterfaceC333440CvT> h = CollectionsKt__CollectionsKt.emptyList();
    public List<? extends View> i = CollectionsKt__CollectionsKt.emptyList();
    public List<RecyclerView.ViewHolder> j = new ArrayList();
    public List<Integer> k = CollectionsKt__CollectionsKt.emptyList();
    public List<Integer> l = CollectionsKt__CollectionsKt.emptyList();
    public int o = -1;

    @Override // X.C343520DRz, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter
    public final void onDestroy() {
        for (RecyclerView.ViewHolder viewHolder : this.j) {
            if (viewHolder instanceof AnchorV4VideoPlayerCompatVH) {
                ((AnchorV4VideoPlayerCompatVH) viewHolder).r0();
            }
        }
    }

    @Override // X.C343520DRz, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        onViewDetachedFromWindow((C333340CvJ) viewHolder);
    }

    public C333340CvJ(InterfaceC333590Cvi interfaceC333590Cvi) {
        this.g = interfaceC333590Cvi;
    }

    public final void LLLLLILLIL(List<? extends View> viewProvideList) {
        Object orNull;
        int i;
        Intrinsics.checkNotNullParameter(viewProvideList, "viewProvideList");
        List<Integer> list = this.k;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((Number) it.next()).intValue() == 4) {
                i = i2 + 1;
                orNull = CollectionsKt___CollectionsKt.getOrNull(viewProvideList, i2);
            } else {
                orNull = null;
                i = i2;
            }
            arrayList.add(orNull);
            i2 = i;
        }
        this.i = arrayList;
    }

    public final void LLLLLJIL(List<? extends InterfaceC333440CvT> videoProvider2List) {
        Object orNull;
        int i;
        Intrinsics.checkNotNullParameter(videoProvider2List, "videoProvider2List");
        List<Integer> list = this.k;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((Number) it.next()).intValue() == 2) {
                i = i2 + 1;
                orNull = CollectionsKt___CollectionsKt.getOrNull(videoProvider2List, i2);
            } else {
                orNull = null;
                i = i2;
            }
            arrayList.add(orNull);
            i2 = i;
        }
        this.h = arrayList;
    }

    @Override // X.C343520DRz, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter
    public final void onViewDetachedFromWindow(TransitionViewHolder holder) {
        InterfaceC333440CvT interfaceC333440CvT;
        PlayerBlock player;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(this.k, holder.getAdapterPosition());
        if (num != null && num.intValue() == 2 && (interfaceC333440CvT = (InterfaceC333440CvT) CollectionsKt___CollectionsKt.getOrNull(this.h, holder.getAdapterPosition())) != null && (player = interfaceC333440CvT.getPlayer()) != null) {
            player.LJJII(true);
        }
    }

    public final Pair<Integer, Integer> LLLLLJLJLL(int i) {
        int size;
        Iterator<Integer> it = this.k.iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next().intValue() == 7) {
                    if (i2 != -1) {
                        size = i2;
                    }
                } else {
                    i2++;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        size = this.k.size();
        if (i < i2) {
            return new Pair<>(Integer.valueOf(i), Integer.valueOf(size));
        }
        return new Pair<>(Integer.valueOf(i - i2), Integer.valueOf(this.k.size() - size));
    }

    @Override // X.C343520DRz, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Integer num;
        int itemViewType = super.getItemViewType(i);
        Integer num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(this.k, i);
        if (num2 != null) {
            if ((num2.intValue() == 2 || num2.intValue() == 4 || num2.intValue() == 6 || num2.intValue() == 5 || num2.intValue() == 7 || num2.intValue() == 8) && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(this.l, i)) != null) {
                return num.intValue();
            }
            return itemViewType;
        }
        return itemViewType;
    }

    @Override // X.C343520DRz, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder(i, (TransitionViewHolder) viewHolder);
    }

    @Override // X.C343520DRz, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return onCreateViewHolder(i, viewGroup);
    }

    public final void LLLLLIL(List<Integer> viewTypeList, List<Integer> itemTypeList) {
        Intrinsics.checkNotNullParameter(viewTypeList, "viewTypeList");
        Intrinsics.checkNotNullParameter(itemTypeList, "itemTypeList");
        this.k = viewTypeList;
        this.l = itemTypeList;
        int size = ((ArrayList) viewTypeList).size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(null);
        }
        this.j = arrayList;
    }

    @Override // X.C343520DRz
    /* renamed from: LLLLJI */
    public final void onBindViewHolder(int i, TransitionViewHolder holder) {
        AnchorV4PhotoWithTitleVH anchorV4PhotoWithTitleVH;
        GalleryModel galleryModel;
        GalleryMediaModel galleryMediaModel;
        C333370CvM c333370CvM;
        AnchorV4VideoPlayerCompatVH anchorV4VideoPlayerCompatVH;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i < this.k.size()) {
            ((ArrayList) this.j).set(i, holder);
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(this.k, i);
        String skuDescTitle = null;
        if (num != null) {
            if (num.intValue() == 2) {
                if ((holder instanceof AnchorV4VideoPlayerCompatVH) && (anchorV4VideoPlayerCompatVH = (AnchorV4VideoPlayerCompatVH) holder) != null) {
                    anchorV4VideoPlayerCompatVH.a2(i, null);
                    return;
                }
                return;
            }
            if (num.intValue() == 4) {
                if (!(holder instanceof C333370CvM) || (c333370CvM = (C333370CvM) holder) == null) {
                    return;
                }
                Function0<Unit> function0 = this.f1476m;
                View view = (View) CollectionsKt___CollectionsKt.getOrNull(c333370CvM.a, c333370CvM.getAdapterPosition());
                ViewGroup viewGroup = c333370CvM.c;
                if (viewGroup != null && viewGroup.getChildCount() == 0) {
                    viewGroup.addView(view);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c333370CvM.b, new ACListenerS40S0100000_2(function0, 860));
                return;
            }
            if (num.intValue() == 7) {
                if ((holder instanceof AnchorV4PhotoWithTitleVH) && (anchorV4PhotoWithTitleVH = (AnchorV4PhotoWithTitleVH) holder) != null) {
                    List<? extends GalleryModel> list = this.b;
                    if (list != null) {
                        galleryModel = (GalleryModel) CollectionsKt___CollectionsKt.getOrNull(list, i);
                    } else {
                        galleryModel = null;
                    }
                    if ((galleryModel instanceof GalleryMediaModel) && (galleryMediaModel = (GalleryMediaModel) galleryModel) != null) {
                        skuDescTitle = galleryMediaModel.getSkuDescTitle();
                    }
                    anchorV4PhotoWithTitleVH.j2(skuDescTitle);
                }
                super.onBindViewHolder(i, holder);
                return;
            }
            if (num.intValue() == 8) {
                this.o = holder.getAdapterPosition();
                return;
            }
        }
        super.onBindViewHolder(i, holder);
    }

    @Override // X.C343520DRz
    /* renamed from: LLLLL */
    public final TransitionViewHolder onCreateViewHolder(int i, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(this.k, this.l.indexOf(Integer.valueOf(i)));
        if (num != null) {
            if (num.intValue() == 2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d45, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new AnchorV4VideoPlayerCompatVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false, false, null, new ALambdaS891S0100000_7(this, 233));
            }
            if (num != null) {
                if (num.intValue() == 4) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d3d, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                    return new C333370CvM(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.i);
                }
                if (num.intValue() == 5) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d42, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
                    return new C333600Cvj(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.g);
                }
                if (num.intValue() == 6) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d41, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
                    return new C0DSC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                }
                if (num.intValue() == 7) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d43, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
                    return new AnchorV4PhotoWithTitleVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, this.g);
                }
                if (num.intValue() == 8) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d40, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, "inflate(...)");
                    C333380CvN c333380CvN = new C333380CvN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, this.n, false, 4);
                    this.p = c333380CvN;
                    return c333380CvN;
                }
            }
        }
        return super.onCreateViewHolder(i, parent);
    }
}
