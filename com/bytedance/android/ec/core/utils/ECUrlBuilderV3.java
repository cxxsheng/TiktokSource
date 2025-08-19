package com.bytedance.android.ec.core.utils;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes52.dex */
public final class ECUrlBuilderV3 {
    public final String LIZ;
    public final HashMap<String, String> LIZIZ;

    public final String build() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('?');
        String strRelease = StringBuilderCache.release(sb);
        for (Map.Entry<String, String> entry : this.LIZIZ.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            sb2.append('&');
            strRelease = StringBuilderCache.release(sb2);
        }
        return StringsKt___StringsKt.dropLast(strRelease, 1);
    }

    public final String getParam(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZIZ.get(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ECUrlBuilderV3(String url) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = "";
        this.LIZIZ = new HashMap<>();
        List listLIZ = LIZ(url, "?");
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0);
        this.LIZ = str == null ? "" : str;
        String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 1);
        if (str2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"&"}, false, 0, 6, (Object) null)) != null) {
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                Iterator it2 = ((ArrayList) LIZ((String) it.next(), "=")).iterator();
                String str3 = "";
                String str4 = "";
                int i = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    } else {
                        str3 = i == 0 ? next : str3;
                        i = i2;
                    }
                    str4 = next;
                    i = i2;
                }
                this.LIZIZ.put(str3, str4);
            }
        }
    }

    public final ECUrlBuilderV3 addToughParam(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, String> map = this.LIZIZ;
        if (str == null) {
            str = "";
        }
        map.put(key, str);
        return this;
    }

    public final ECUrlBuilderV3 addWeakParam(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.LIZIZ.containsKey(key)) {
            HashMap<String, String> map = this.LIZIZ;
            if (str == null) {
                str = "";
            }
            map.put(key, str);
        }
        return this;
    }

    public static List LIZ(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{str2}, false, 2, 2, (Object) null).iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        if (arrayList.size() < 2) {
            arrayList.add("");
        }
        return arrayList;
    }
}
