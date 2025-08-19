package com.bytedance.android.ecom.arch.slice;

import X.C0CQ9;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.adapter.BaseSlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.ecom.arch.slice.slices.ISlcViewHolder;
import com.bytedance.android.ecom.arch.slice.style.SlcStyle;
import com.google.gson.annotations.SerializedName;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class BaseSlice extends BaseSlcAdapterItem implements ISlice {
    public static final C0CQ9 Companion = new Object() { // from class: X.0CQ9
    };

    @SerializedName("slice_type")
    public final String _sliceType;

    @SerializedName("view_type")
    public final String _viewType;

    @SerializedName("config")
    public final Map<String, Object> config;
    public boolean isFooter;
    public boolean isHeader;
    public SliceGroup parent;

    @SerializedName("show_action")
    public final IAction showAction;

    @SerializedName("slice_id")
    public final String sliceId;

    @SerializedName("style")
    public final SlcStyle style;

    @SerializedName("track_meta")
    public final Map<String, String> trackMeta;
    public WeakReference<ISlcViewHolder> viewHolderWr;

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public Map<String, Object> getData() {
        return null;
    }

    public void onUpdateData(Map<String, ? extends Object> map, int i) {
    }

    public final Map<String, Object> getConfig() {
        return this.config;
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public SliceGroup getParent() {
        return this.parent;
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public IAction getShowAction() {
        return this.showAction;
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public final WeakReference<ISlcViewHolder> getSlcViewHolder() {
        return this.viewHolderWr;
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public String getSliceId() {
        return this.sliceId;
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public SlcStyle getStyle() {
        return this.style;
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public Map<String, String> getTrackMeta() {
        return this.trackMeta;
    }

    public final String get_sliceType() {
        return this._sliceType;
    }

    public final String get_viewType() {
        return this._viewType;
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public boolean isFooter() {
        return this.isFooter;
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public boolean isHeader() {
        return this.isHeader;
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public String getSliceType() {
        String str = this._sliceType;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public String getViewType() {
        String str = this._viewType;
        if (str == null) {
            return "";
        }
        return str;
    }

    public BaseSlice() {
        this("", null, null, null, null, null, null);
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public void setFooter(boolean z) {
        this.isFooter = z;
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public void setHeader(boolean z) {
        this.isHeader = z;
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public void setParent(SliceGroup sliceGroup) {
        this.parent = sliceGroup;
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public final Object getConfig(String str) {
        Map<String, Object> map = this.config;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public final void setSlcViewHolder(ISlcViewHolder iSlcViewHolder) {
        WeakReference<ISlcViewHolder> weakReference;
        if (iSlcViewHolder == null) {
            weakReference = null;
        } else {
            weakReference = new WeakReference<>(iSlcViewHolder);
        }
        this.viewHolderWr = weakReference;
    }

    @Override // com.bytedance.android.ecom.arch.slice.adapter.BaseSlcAdapterItem, com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem
    public boolean areItemsTheSame(ISlcAdapterItem iSlcAdapterItem) {
        String sliceId;
        ISlice iSlice;
        String sliceId2;
        if (getItemKey() == iSlcAdapterItem.getItemKey() || ((iSlcAdapterItem instanceof ISlice) && (sliceId = getSliceId()) != null && sliceId.length() != 0 && (sliceId2 = (iSlice = (ISlice) iSlcAdapterItem).getSliceId()) != null && sliceId2.length() != 0 && Intrinsics.areEqual(getSliceId(), iSlice.getSliceId()))) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlice
    public final void updateData(final Map<String, ? extends Object> map, final int i, final boolean z) {
        SlcOsUtils.executeOnUIThread(new Function0<Unit>() { // from class: com.bytedance.android.ecom.arch.slice.BaseSlice.updateData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                ISlcViewHolder iSlcViewHolder;
                BaseSlice.this.onUpdateData(map, i);
                WeakReference<ISlcViewHolder> slcViewHolder = BaseSlice.this.getSlcViewHolder();
                if (slcViewHolder != null && (iSlcViewHolder = slcViewHolder.get()) != null) {
                    iSlcViewHolder.LLLZIIL(z);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public BaseSlice(String str, String str2, String str3, SlcStyle slcStyle, IAction iAction, Map<String, String> map, Map<String, ? extends Object> map2) {
        super(0L, 1, null);
        this._sliceType = str;
        this.sliceId = str2;
        this._viewType = str3;
        this.style = slcStyle;
        this.showAction = iAction;
        this.trackMeta = map;
        this.config = map2;
    }
}
