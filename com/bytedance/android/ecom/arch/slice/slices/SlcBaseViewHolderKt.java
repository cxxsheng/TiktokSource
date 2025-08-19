package com.bytedance.android.ecom.arch.slice.slices;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.SliceGroup;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionExtensionKt;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes53.dex */
public final class SlcBaseViewHolderKt {
    public static final void handleAction(SlcContext slcContext, ISlice iSlice, IAction iAction, View view, Map<String, ? extends Object> map) {
        int size;
        int size2;
        Map<String, String> trackMeta;
        Map<String, String> trackMeta2;
        SliceGroup parent;
        Map<String, String> trackMeta3;
        int size3 = 0;
        if (map != null) {
            size = map.size();
        } else {
            size = 0;
        }
        if (iSlice != null && (parent = iSlice.getParent()) != null && (trackMeta3 = parent.getTrackMeta()) != null) {
            size2 = trackMeta3.size();
        } else {
            size2 = 0;
        }
        int i = size + size2;
        if (iSlice != null && (trackMeta2 = iSlice.getTrackMeta()) != null) {
            size3 = trackMeta2.size();
        }
        HashMap map2 = new HashMap((int) (((i + size3) / 0.75f) + 1.0f));
        if (map != null) {
            map2.putAll(map);
        }
        if (iSlice != null) {
            SliceGroup parent2 = iSlice.getParent();
            if (parent2 != null && (trackMeta = parent2.getTrackMeta()) != null) {
                map2.putAll(trackMeta);
            }
            Map<String, String> trackMeta4 = iSlice.getTrackMeta();
            if (trackMeta4 != null) {
                map2.putAll(trackMeta4);
            }
        }
        ActionContext actionContext = slcContext.getActionContext();
        if (actionContext != null) {
            ActionUIContext actionUIContext = new ActionUIContext(view, map2, null, 4, null);
            ActionExtensionKt.setSlcContext(actionUIContext, slcContext);
            ActionExtensionKt.setSlice(actionUIContext, iSlice);
            actionContext.handleAction(iAction, actionUIContext, null);
        }
    }
}
