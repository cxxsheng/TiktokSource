package com.bytedance.android.ecom.arch.slice;

import com.bytedance.android.ecom.arch.slice.ISlcTemplateStore;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes53.dex */
public final class DefaultSlcTemplateStore implements ISlcTemplateStore {
    public final HashMap<String, SlcElement> LIZ = new HashMap<>();

    @Override // com.bytedance.android.ecom.arch.slice.ISlcTemplateStore
    public final void addTemplate(Map<String, SlcElement> map) {
        ISlcTemplateStore.DefaultImpls.addTemplate(this, map);
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlcTemplateStore
    public final SlcElement getTemplate(String str) {
        return this.LIZ.get(str);
    }

    @Override // com.bytedance.android.ecom.arch.slice.ISlcTemplateStore
    public final void LIZ(String str, SlcElement slcElement) {
        if (!this.LIZ.containsKey(str)) {
            this.LIZ.put(str, slcElement);
        }
    }
}
