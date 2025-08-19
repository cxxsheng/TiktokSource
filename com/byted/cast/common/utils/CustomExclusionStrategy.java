package com.byted.cast.common.utils;

import android.text.TextUtils;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes21.dex */
public class CustomExclusionStrategy implements ExclusionStrategy {
    public List<String> mSkipFileds = new ArrayList();

    @Override // com.google.gson.ExclusionStrategy
    public boolean shouldSkipClass(Class<?> cls) {
        return false;
    }

    public void addAll(List<String> list) {
        if (list != null && !list.isEmpty()) {
            this.mSkipFileds.clear();
            this.mSkipFileds.addAll(list);
        }
    }

    @Override // com.google.gson.ExclusionStrategy
    public boolean shouldSkipField(FieldAttributes fieldAttributes) {
        Iterator<String> it = this.mSkipFileds.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(fieldAttributes.getName(), it.next())) {
                return true;
            }
        }
        return false;
    }
}
