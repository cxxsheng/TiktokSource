package com.bytedance.android.bcm.impl.chain;

import X.C2303101Eyf;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.bcm.impl.config.BcmConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes47.dex */
public final class ChainUtilsKt {
    public static final void LIZ(BcmRawChain bcmRawChain) {
        BcmConfig.LIZ();
        List<BcmRawChain.Item> list = bcmRawChain.getList();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C2303101Eyf.LIZ((BcmRawChain.Item) it.next()));
        }
        bcmRawChain.LIZ = arrayList;
    }

    public static final boolean LIZIZ(String str, boolean z, List<String> list, List<String> list2) {
        ChainUtilsKt$shouldAddBcmChain$1 chainUtilsKt$shouldAddBcmChain$1 = (ChainUtilsKt$shouldAddBcmChain$1) new Function2<List<? extends String>, String, Boolean>() { // from class: com.bytedance.android.bcm.impl.chain.ChainUtilsKt$shouldAddBcmChain$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(List<? extends String> list3, String str2) {
                return Boolean.valueOf(invoke2((List<String>) list3, str2));
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2(List<String> list3, String str2) {
                if (str2 != null && (!(list3 instanceof Collection) || !list3.isEmpty())) {
                    for (String str3 : list3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str3);
                        sb.append('.');
                        if (StringsKt__StringsJVMKt.startsWith$default(str2, StringBuilderCache.release(sb), false, 2, null)) {
                            return true;
                        }
                    }
                }
                return false;
            }
        };
        if (z) {
            if (!chainUtilsKt$shouldAddBcmChain$1.invoke2(list2, str)) {
                return true;
            }
            return false;
        }
        return chainUtilsKt$shouldAddBcmChain$1.invoke2(list, str);
    }
}
