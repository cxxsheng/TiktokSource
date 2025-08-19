package com.bytedance.android.ecom.arch.slice.slices.template;

import com.bytedance.android.ecom.arch.slice.BaseSlice;
import com.bytedance.android.ecom.arch.slice.SlcMuiltCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.style.SlcStyle;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes53.dex */
public final class TemplateSlice extends BaseSlice {

    @SerializedName("template")
    public final TemplateNode b;

    @SerializedName("data")
    public HashMap<String, Object> c;

    @SerializedName("action_map")
    public final HashMap<String, IAction> d;

    public final HashMap<String, IAction> getActionMap() {
        return this.d;
    }

    @Override // com.bytedance.android.ecom.arch.slice.BaseSlice, com.bytedance.android.ecom.arch.slice.ISlice
    public Map<String, Object> getData() {
        return this.c;
    }

    public final TemplateNode getTemplate() {
        return this.b;
    }

    public TemplateSlice() {
        this(null, null, null, "", null, null, null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getViewType());
        sb.append(Constants.COLON_SEPARATOR);
        String sliceId = getSliceId();
        if (sliceId == null) {
            sliceId = "";
        }
        sb.append((Object) sliceId);
        return StringBuilderCache.release(sb);
    }

    public final SlcMuiltCreateViewInfo transformToMuiltCreateViewInfo() {
        String type;
        SlcElement slcElementLIZIZ;
        String strLIZJ;
        String name;
        String strLIZLLL;
        TemplateNode templateNode = this.b;
        String url = null;
        if (templateNode != null) {
            type = templateNode.getType();
        } else {
            type = null;
        }
        TemplateNode templateNode2 = this.b;
        if (templateNode2 != null) {
            slcElementLIZIZ = templateNode2.LIZIZ();
        } else {
            slcElementLIZIZ = null;
        }
        TemplateNode templateNode3 = this.b;
        if (templateNode3 != null) {
            strLIZJ = templateNode3.LIZJ();
        } else {
            strLIZJ = null;
        }
        TemplateNode templateNode4 = this.b;
        if (templateNode4 != null) {
            url = templateNode4.getUrl();
        }
        if (url == null) {
            url = "";
        }
        TemplateNode templateNode5 = this.b;
        if (templateNode5 == null || (name = templateNode5.getName()) == null) {
            name = "";
        }
        TemplateNode templateNode6 = this.b;
        if (templateNode6 == null || (strLIZLLL = templateNode6.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        return new SlcMuiltCreateViewInfo(url, slcElementLIZIZ, name, strLIZLLL, type, strLIZJ);
    }

    @Override // com.bytedance.android.ecom.arch.slice.BaseSlice
    public final void onUpdateData(Map<String, ? extends Object> map, int i) {
        Object objClone;
        super.onUpdateData(map, i);
        if (i == 1) {
            this.c = new HashMap<>(map);
            return;
        }
        if (i != 0 || !(!map.isEmpty())) {
            return;
        }
        HashMap<String, Object> map2 = this.c;
        Object obj = null;
        if (map2 != null) {
            objClone = map2.clone();
        } else {
            objClone = null;
        }
        if (objClone instanceof HashMap) {
            obj = objClone;
        }
        HashMap<String, Object> map3 = (HashMap) obj;
        if (map3 == null) {
            map3 = new HashMap<>();
        }
        map3.putAll(map);
        this.c = map3;
    }

    public TemplateSlice(TemplateNode templateNode, HashMap<String, Object> map, HashMap<String, IAction> map2, String str, String str2, String str3, SlcStyle slcStyle, IAction iAction, Map<String, String> map3, Map<String, ? extends Object> map4) {
        super(str, str2, str3, slcStyle, iAction, map3, map4);
        this.b = templateNode;
        this.c = map;
        this.d = map2;
    }
}
