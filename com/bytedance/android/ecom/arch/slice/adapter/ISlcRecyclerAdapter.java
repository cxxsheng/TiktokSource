package com.bytedance.android.ecom.arch.slice.adapter;

import com.bytedance.android.ecom.arch.slice.ISlice;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public interface ISlcRecyclerAdapter {
    void addAdapterLifecycleListener(ISlcAdapterListener iSlcAdapterListener);

    SlcAdapterHelper getAdapterHelper();

    List<ISlice> getFlattenList();

    void removeAdapterLifecycleListener(ISlcAdapterListener iSlcAdapterListener);

    boolean removeSlice(boolean z, Function1<? super ISlice, Boolean> function1);

    public static final class DefaultImpls {
        public static void addAdapterLifecycleListener(ISlcRecyclerAdapter iSlcRecyclerAdapter, ISlcAdapterListener iSlcAdapterListener) {
            iSlcRecyclerAdapter.getAdapterHelper().LIZJ.LIZ.add(iSlcAdapterListener);
        }

        public static void removeAdapterLifecycleListener(ISlcRecyclerAdapter iSlcRecyclerAdapter, ISlcAdapterListener iSlcAdapterListener) {
            iSlcRecyclerAdapter.getAdapterHelper().LIZJ.LIZ.remove(iSlcAdapterListener);
        }
    }
}
