package com.bytedance.android.livesdk.event;

import Y.AComparatorS83S0000000_32;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class SendInfoToJsonList {
    public final List<ISendInfo> LIZ;
    public final List<ISendInfo> LIZIZ;

    public final String toJsonArray() {
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = new ArrayList();
        List<ISendInfo> list = this.LIZ;
        if (list != null) {
            arrayList.addAll(list);
        }
        List<ISendInfo> list2 = this.LIZIZ;
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        Collections.sort(arrayList, new AComparatorS83S0000000_32(0));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ISendInfo iSendInfo = (ISendInfo) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", iSendInfo.getType());
            jSONObject.put("value", iSendInfo.getValue());
            jSONObject.put("start", iSendInfo.getStart());
            jSONObject.put("length", iSendInfo.getLength());
            jSONArray.put(jSONObject);
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SendInfoToJsonList(List<? extends ISendInfo> list, List<? extends ISendInfo> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
