package com.bytedance.android.ecom.arch.slice;

import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import java.util.Map;

/* loaded from: classes53.dex */
public interface ISlcTemplateStore {
    void LIZ(String str, SlcElement slcElement);

    void addTemplate(Map<String, SlcElement> map);

    SlcElement getTemplate(String str);

    public static final class DefaultImpls {
        public static void addTemplate(ISlcTemplateStore iSlcTemplateStore, Map<String, SlcElement> map) {
            for (Map.Entry<String, SlcElement> entry : map.entrySet()) {
                SlcElement value = entry.getValue();
                if (value != null) {
                    iSlcTemplateStore.LIZ(entry.getKey(), value);
                }
            }
        }
    }
}
