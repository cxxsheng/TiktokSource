package com.bytedance.android.annie.service.prefetch;

import X.C1537780q0j;
import X.InterfaceC1537190pzm;
import X.InterfaceC705002iL;
import com.bytedance.android.annie.Annie;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class AbsAnnieGeckoResLoader implements InterfaceC705002iL {
    public static boolean LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 26));

    @Override // X.InterfaceC705002iL
    public final InputStream LIZ(String relativePath, String channel) {
        File file;
        C1537780q0j c1537780q0j;
        String str;
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (!LIZIZ && (str = (c1537780q0j = (C1537780q0j) this).LIZLLL) != null && str.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<String> listLJIIZILJ = ((InterfaceC1537190pzm) Annie.LJIIIZ(InterfaceC1537190pzm.class, "host")).LJIIZILJ();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIZILJ, 10));
            for (String str2 : listLJIIZILJ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prefetch.");
                sb.append(str2);
                sb.append(".json");
                linkedHashMap.put(str2, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{StringBuilderCache.release(sb), "protobuf/definitions_v2.json", "protobuf/definitions.json", "protobuf/shrink_config.json", "latch.json"}));
                arrayList.add(Unit.INSTANCE);
            }
            GeckoGlobalManager.inst().registerPrefetchConfigs(c1537780q0j.LIZLLL, linkedHashMap);
            LIZIZ = true;
        }
        C1537780q0j c1537780q0j2 = (C1537780q0j) this;
        String str3 = c1537780q0j2.LJ;
        if (str3 != null) {
            file = new File(str3);
        } else {
            file = null;
        }
        return ResLoadUtils.getPrefetchDataForPath(file, c1537780q0j2.LIZLLL, channel, relativePath);
    }
}
