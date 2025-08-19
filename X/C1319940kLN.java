package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.hotspot.channeldialog.view.HotSpotChannelFragment;
import com.ss.android.ugc.aweme.hotspot.list.HotSpotViewHolder;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kLN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319940kLN extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final /* synthetic */ int e = 0;
    public final HotSpotChannelFragment a;
    public List<? extends HotSearchItem> b;
    public final InterfaceC1319930kLM c;
    public final C1319560kKl d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends HotSearchItem> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0kKl] */
    public C1319940kLN(HotSpotChannelFragment channelFragment) {
        InterfaceC1319930kLM interfaceC1319930kLM;
        Intrinsics.checkNotNullParameter(channelFragment, "channelFragment");
        this.a = channelFragment;
        HotSpotMainViewModel hotSpotMainViewModelUV = channelFragment.uV();
        if (hotSpotMainViewModelUV != null) {
            interfaceC1319930kLM = hotSpotMainViewModelUV.A;
        } else {
            interfaceC1319930kLM = null;
        }
        this.c = interfaceC1319930kLM;
        this.d = new InterfaceC945500abR() { // from class: X.0kKl
            @Override // X.InterfaceC945500abR
            public final void LIZ(HotSearchItem item, View view) {
                String word;
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(view, "view");
                if (item.getParentWord() != null) {
                    String word2 = item.getWord();
                    HotSearchItem parentWord = item.getParentWord();
                    if (parentWord != null) {
                        word = parentWord.getWord();
                    } else {
                        word = null;
                    }
                    if (TextUtils.equals(word2, word)) {
                        item = item.getParentWord();
                        Intrinsics.checkNotNull(item);
                    }
                }
                this.LIZ.a.xV(item);
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        InterfaceC1319930kLM interfaceC1319930kLM = this.c;
        if (interfaceC1319930kLM != null) {
            interfaceC1319930kLM.LJIILJJIL();
            return 3;
        }
        List<? extends HotSearchItem> list = this.b;
        if (list != null && !list.isEmpty()) {
            List<? extends HotSearchItem> list2 = this.b;
            Intrinsics.checkNotNull(list2);
            if (!list2.get(i).isOtherSpot()) {
                List<? extends HotSearchItem> list3 = this.b;
                Intrinsics.checkNotNull(list3);
                if (list3.get(i).getHotValue() >= 0) {
                    return 0;
                }
            }
            List<? extends HotSearchItem> list4 = this.b;
            Intrinsics.checkNotNull(list4);
            if (list4.get(i).getHotValue() < 0) {
                return 1;
            }
            return 2;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        RecyclerView.ViewHolder viewHolderLIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    int i2 = C1320370kM4.k;
                    viewHolderLIZ = C1319990kLS.LIZ(1, parent);
                } else {
                    InterfaceC1319930kLM interfaceC1319930kLM = this.c;
                    if (interfaceC1319930kLM != null) {
                        viewHolderLIZ = interfaceC1319930kLM.LJFF(parent);
                    }
                    int i3 = HotSpotViewHolder.r;
                    return C1319980kLR.LIZ(1, parent);
                }
            } else {
                int i4 = C1320010kLU.a;
                viewHolderLIZ = C1320000kLT.LIZ(parent);
            }
        } else {
            int i5 = HotSpotViewHolder.r;
            viewHolderLIZ = C1319980kLR.LIZ(1, parent);
        }
        if (viewHolderLIZ != null) {
            return viewHolderLIZ;
        }
        int i32 = HotSpotViewHolder.r;
        return C1319980kLR.LIZ(1, parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        HotSearchItem hotSearchItem;
        HotSpotMainViewModel hotSpotMainViewModelUV;
        InterfaceC1319930kLM interfaceC1319930kLM;
        HotSearchItem hotSearchItem2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        HotSearchItem hotSearchItem3 = null;
        if (holder instanceof HotSpotViewHolder) {
            HotSpotViewHolder hotSpotViewHolder = (HotSpotViewHolder) holder;
            hotSpotViewHolder.j = this.d;
            List<? extends HotSearchItem> list = this.b;
            if (list != null) {
                hotSearchItem2 = list.get(i);
            } else {
                hotSearchItem2 = null;
            }
            hotSpotViewHolder.F0(hotSearchItem2, i);
        } else if (holder instanceof C1320010kLU) {
            List<? extends HotSearchItem> list2 = this.b;
            if (list2 != null) {
                list2.get(i);
            }
            holder.getClass();
        } else if (holder instanceof C1320370kM4) {
            C1320370kM4 c1320370kM4 = (C1320370kM4) holder;
            c1320370kM4.h = this.d;
            List<? extends HotSearchItem> list3 = this.b;
            if (list3 != null) {
                hotSearchItem = list3.get(i);
            } else {
                hotSearchItem = null;
            }
            c1320370kM4.F0(hotSearchItem, i);
        }
        if (getItemViewType(i) == 3 && (interfaceC1319930kLM = this.c) != null) {
            List<? extends HotSearchItem> list4 = this.b;
            if (list4 != null) {
                hotSearchItem3 = list4.get(i);
            }
            interfaceC1319930kLM.LIZ(holder, hotSearchItem3);
        }
        InterfaceC1319930kLM interfaceC1319930kLM2 = this.c;
        int size = 0;
        if (interfaceC1319930kLM2 != null) {
            interfaceC1319930kLM2.LJIIJJI();
            List<? extends HotSearchItem> list5 = this.b;
            if (list5 != null) {
                size = list5.size();
            }
            if (i > size - 8 && (hotSpotMainViewModelUV = this.a.uV()) != null) {
                hotSpotMainViewModelUV.hl1();
            }
        }
    }

    public final void LLLLIL(List<? extends HotSearchItem> list, List<? extends HotSearchItem> list2, boolean z) {
        boolean z2;
        if (list != null && !list.isEmpty()) {
            List<? extends HotSearchItem> list3 = this.b;
            if (list3 != null && !list3.isEmpty()) {
                if (z) {
                    return;
                }
            } else if (z) {
                this.b = list;
                notifyDataSetChanged();
                return;
            }
            if (list != null) {
                if ((!(!list.isEmpty()) || !list.get(list.size() - 1).isOtherSpot() || (list = list.subList(0, list.size() - 1)) != null) && !list.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    InterfaceC1319930kLM interfaceC1319930kLM = this.c;
                    if (interfaceC1319930kLM != null) {
                        interfaceC1319930kLM.LJIILIIL();
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        HotSearchItem hotSearchItem = (HotSearchItem) obj;
                        if (z2 || (!hotSearchItem.isOtherSpot() && hotSearchItem.getHotValue() > 0 && hotSearchItem.getWordType() != 14)) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList.addAll(arrayList2);
                    if (list2 != null && !list2.isEmpty()) {
                        HotSearchItem hotSearchItem2 = new HotSearchItem();
                        hotSearchItem2.setWord(HotSpotUtils.LIZ);
                        hotSearchItem2.setHotValue(-1L);
                        hotSearchItem2.setTrending(true);
                        arrayList.add(hotSearchItem2);
                        arrayList.addAll(list2);
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        HotSearchItem hotSearchItem3 = (HotSearchItem) it.next();
                        if (!CollectionUtils.isEmpty(hotSearchItem3.getRelatedWords())) {
                            Iterator<HotSearchItem> it2 = hotSearchItem3.getRelatedWords().iterator();
                            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                            while (it2.hasNext()) {
                                HotSearchItem next = it2.next();
                                next.channelInfo = hotSearchItem3.channelInfo;
                                next.setParentWord(hotSearchItem3);
                            }
                        }
                    }
                    this.b = arrayList;
                    notifyDataSetChanged();
                }
            }
        }
    }
}
