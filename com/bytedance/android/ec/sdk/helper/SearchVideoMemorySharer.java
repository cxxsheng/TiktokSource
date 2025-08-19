package com.bytedance.android.ec.sdk.helper;

import X.InterfaceC338290D7w;
import java.lang.ref.SoftReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes53.dex */
public final class SearchVideoMemorySharer implements InterfaceC338290D7w {
    public static final SearchVideoMemorySharer INSTANCE = new SearchVideoMemorySharer();
    public static final SearchVideoMemorySharer$store$1 LIZ = new SearchVideoMemorySharer$store$1();

    public void remove(String str) {
        TypeIntrinsics.asMutableMap(LIZ).remove(str);
    }

    public static String LIZ(String str) {
        if (str == null) {
            return null;
        }
        SearchVideoMemorySharer$store$1 searchVideoMemorySharer$store$1 = LIZ;
        SoftReference softReference = (SoftReference) searchVideoMemorySharer$store$1.get((Object) str);
        if (softReference == null) {
            return null;
        }
        String str2 = (String) softReference.get();
        if (str2 != null) {
            return str2;
        }
        searchVideoMemorySharer$store$1.remove((Object) str);
        return null;
    }

    public void put(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ.put(key, new SoftReference(value));
    }
}
