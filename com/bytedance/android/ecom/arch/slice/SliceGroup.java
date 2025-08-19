package com.bytedance.android.ecom.arch.slice;

import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.adapter.SlcAdapterHelper;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.style.SlcStyle;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public final class SliceGroup extends BaseSlice {

    @SerializedName("is_split")
    public final boolean b;

    @SerializedName("slices")
    public List<ISlice> c;

    public final boolean LIZ() {
        return this.b;
    }

    public final List<ISlice> getSlices() {
        return this.c;
    }

    public SliceGroup() {
        this(true, null, "", null, null, null, null, null, null);
    }

    public final void updateSlices(List<? extends ISlice> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        this.c = arrayList;
    }

    public final boolean LIZIZ(boolean z, Function1<? super ISlice, Boolean> function1) {
        SlcDebug.assertMainThread();
        List<ISlice> list = this.c;
        if (list != null) {
            SlcAdapterHelper.Companion.getClass();
            return SlcAdapterHelper.Companion.LIZIZ(list, function1, z);
        }
        return false;
    }

    public SliceGroup(boolean z, List<ISlice> list, String str, String str2, String str3, SlcStyle slcStyle, IAction iAction, Map<String, String> map, Map<String, ? extends Object> map2) {
        super(str, str2, str3, slcStyle, iAction, map, map2);
        this.b = z;
        this.c = list;
    }
}
