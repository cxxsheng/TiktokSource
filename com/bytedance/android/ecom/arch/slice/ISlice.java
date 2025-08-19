package com.bytedance.android.ecom.arch.slice;

import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder;
import com.bytedance.android.ecom.arch.slice.slices.SliceTypeAdapter;
import com.bytedance.android.ecom.arch.slice.style.SlcStyle;
import com.google.gson.annotations.JsonAdapter;
import java.lang.ref.WeakReference;
import java.util.Map;

@JsonAdapter(SliceTypeAdapter.class)
/* loaded from: classes53.dex */
public interface ISlice extends ISlcAdapterItem {

    public static final class DefaultImpls {
    }

    Object getConfig(String str);

    Map<String, Object> getData();

    SliceGroup getParent();

    IAction getShowAction();

    WeakReference<ISlcViewHolder> getSlcViewHolder();

    String getSliceId();

    String getSliceType();

    SlcStyle getStyle();

    Map<String, String> getTrackMeta();

    String getViewType();

    boolean isFooter();

    boolean isHeader();

    void setFooter(boolean z);

    void setHeader(boolean z);

    void setParent(SliceGroup sliceGroup);

    void setSlcViewHolder(ISlcViewHolder iSlcViewHolder);

    void updateData(Map<String, ? extends Object> map, int i, boolean z);
}
