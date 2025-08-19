package com.bytedance.android.bcm.api.inner;

/* loaded from: classes47.dex */
public final class JSON {
    public static final JSON INSTANCE = new JSON();

    public final String toString(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }
}
