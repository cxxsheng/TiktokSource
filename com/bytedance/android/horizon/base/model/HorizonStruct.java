package com.bytedance.android.horizon.base.model;

import X.InterfaceC1660550tCk;
import X.InterfaceC1662160tFL;
import X.InterfaceC1663940tID;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class HorizonStruct implements Serializable {
    public abstract Map<String, InterfaceC1660550tCk> getBizStructDataMap();

    public InterfaceC1663940tID getPhotoModel() {
        return null;
    }

    public InterfaceC1662160tFL getVideoModel() {
        return null;
    }

    public boolean updateModel() {
        return false;
    }

    public InterfaceC1660550tCk getBizData(String str) {
        if (str != null) {
            return getBizStructDataMap().get(str);
        }
        return null;
    }

    public void putBizData(String key, InterfaceC1660550tCk data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        getBizStructDataMap().put(key, data);
    }
}
