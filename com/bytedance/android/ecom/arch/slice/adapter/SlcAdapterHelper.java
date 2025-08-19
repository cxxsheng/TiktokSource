package com.bytedance.android.ecom.arch.slice.adapter;

import X.C324410Cgu;
import X.C324580ChB;
import X.C324730ChQ;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.SliceGroup;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder;
import com.bytedance.android.ecom.arch.slice.slices.SliceTypes;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public final class SlcAdapterHelper {
    public static final Companion Companion = new Companion();
    public final HashMap<Integer, String> LIZ;
    public final HashMap<String, Integer> LIZIZ;
    public final C324580ChB LIZJ;
    public final AtomicInteger LIZLLL;

    public SlcAdapterHelper() {
        this(0);
    }

    public static final class Companion {
        public final ISlcAdapterItem getItemData(View view) {
            Object tag = view.getTag(R.id.yi1);
            if (!(tag instanceof ISlcAdapterItem)) {
                tag = null;
            }
            return (ISlcAdapterItem) tag;
        }

        public static List LIZ(List list) {
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ISlice iSlice = (ISlice) it.next();
                    if (iSlice instanceof SliceGroup) {
                        SlcAdapterHelper.Companion.getClass();
                        arrayList.addAll(LIZJ((SliceGroup) iSlice));
                    } else {
                        arrayList.add(iSlice);
                    }
                }
                return arrayList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }

        public final <T extends ISlcAdapterItem> List<ISlcAdapterItem> genAdapterList(List<? extends T> list) {
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ISlcAdapterItem iSlcAdapterItem = (ISlcAdapterItem) it.next();
                    if (iSlcAdapterItem instanceof SliceGroup) {
                        SlcAdapterHelper.Companion.getClass();
                        arrayList.addAll(LIZJ((SliceGroup) iSlcAdapterItem));
                    } else {
                        arrayList.add(iSlcAdapterItem);
                    }
                }
                return arrayList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }

        public static List LIZJ(SliceGroup sliceGroup) {
            boolean z;
            boolean z2;
            if (!sliceGroup.LIZ()) {
                return CollectionsKt__CollectionsJVMKt.listOf(sliceGroup);
            }
            ArrayList arrayList = new ArrayList();
            List<ISlice> slices = sliceGroup.getSlices();
            if (slices != null) {
                arrayList.addAll(slices);
            }
            if (!arrayList.isEmpty()) {
                Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) arrayList);
                Object objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ISlice iSlice = (ISlice) it.next();
                    iSlice.setParent(sliceGroup);
                    boolean zIsHeader = iSlice.isHeader();
                    boolean zIsFooter = iSlice.isFooter();
                    if (iSlice == objFirst) {
                        z = true;
                    } else {
                        z = false;
                    }
                    iSlice.setHeader(z);
                    if (iSlice == objLast) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    iSlice.setFooter(z2);
                    if (zIsHeader != iSlice.isHeader() || zIsFooter != iSlice.isFooter()) {
                        iSlice.updateData(MapsKt__MapsKt.emptyMap(), 0, true);
                    }
                }
            }
            return arrayList;
        }

        public static boolean LIZIZ(List list, Function1 function1, boolean z) {
            Iterator it = list.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                ISlice iSlice = (ISlice) it.next();
                if (((Boolean) function1.invoke(iSlice)).booleanValue()) {
                    it.remove();
                    if (!z) {
                        return true;
                    }
                    z2 = true;
                } else if (!(iSlice instanceof SliceGroup)) {
                    continue;
                } else if (!z2 && !((SliceGroup) iSlice).LIZIZ(z, function1)) {
                    z2 = false;
                } else {
                    z2 = true;
                    if (!z) {
                        return true;
                    }
                }
            }
            return z2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void recycleViewHolder(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof ISlcViewHolder) {
            ((ISlcViewHolder) viewHolder).recycleViewHolder();
        }
        this.LIZJ.onViewRecycled(viewHolder);
    }

    public SlcAdapterHelper(int i) {
        this.LIZ = new HashMap<>();
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new C324580ChB();
        this.LIZLLL = new AtomicInteger(i);
    }

    public final int getViewType(ISlice iSlice) {
        int iIntValue;
        String viewType = iSlice.getViewType();
        Integer num = this.LIZIZ.get(viewType);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            Integer numValueOf = Integer.valueOf(this.LIZLLL.addAndGet(1));
            this.LIZIZ.put(viewType, numValueOf);
            iIntValue = numValueOf.intValue();
        }
        HashMap<Integer, String> map = this.LIZ;
        Integer numValueOf2 = Integer.valueOf(iIntValue);
        if (map.get(numValueOf2) == null) {
            map.put(numValueOf2, iSlice.getSliceType());
        }
        return iIntValue;
    }

    public final RecyclerView.ViewHolder createViewHolder(SlcContext slcContext, int i) {
        C324730ChQ<? extends ISlice> c324730ChQ;
        Function1<SlcContext, SlcBaseViewHolder<Slice>> function1;
        SlcBaseViewHolder slcBaseViewHolder;
        Function1<SlcContext, SlcBaseViewHolder<Slice>> function12;
        final String str = this.LIZ.get(Integer.valueOf(i));
        if (str == null) {
            return null;
        }
        SliceTypes.LIZLLL.getClass();
        C324730ChQ<? extends ISlice> c324730ChQ2 = SliceTypes.LIZ.get(str);
        if ((c324730ChQ2 != null && (function12 = c324730ChQ2.LIZIZ) != 0 && (slcBaseViewHolder = (SlcBaseViewHolder) function12.invoke(slcContext)) != null) || ((c324730ChQ = SliceTypes.LIZIZ.get(str)) != null && (function1 = c324730ChQ.LIZIZ) != 0 && (slcBaseViewHolder = (SlcBaseViewHolder) function1.invoke(slcContext)) != null)) {
            slcBaseViewHolder.init();
            return slcBaseViewHolder;
        }
        SlcDebug.assertNotPossible(null, new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.adapter.SlcAdapterHelper.createViewHolder.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("slice:SlcAdapterHelper:cannot createSliceVHByType:");
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
        });
        return new C324410Cgu(slcContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ(RecyclerView.ViewHolder viewHolder, ISlcAdapterItem iSlcAdapterItem, int i, boolean z) {
        ISlcAdapterItem iSlcAdapterItem2;
        try {
            if (viewHolder instanceof ISlcViewHolder) {
                if (!(iSlcAdapterItem instanceof ISlice)) {
                    iSlcAdapterItem2 = null;
                } else {
                    iSlcAdapterItem2 = iSlcAdapterItem;
                }
                ISlice iSlice = (ISlice) iSlcAdapterItem2;
                if (iSlice != null) {
                    ((ISlcViewHolder) viewHolder).LLLZZ(iSlice, z);
                    ((ISlcViewHolder) viewHolder).getSlcView().setTag(R.id.yi1, iSlcAdapterItem);
                }
                this.LIZJ.LIZ(viewHolder, i);
                return true;
            }
            this.LIZJ.LIZ(viewHolder, i);
            return false;
        } catch (Throwable th) {
            this.LIZJ.LIZ(viewHolder, i);
            throw th;
        }
    }
}
