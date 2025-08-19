package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyVisibleController;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0VBr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC797920VBr implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ThirdPartyVisibleController a;

    public RunnableC797920VBr(ThirdPartyVisibleController thirdPartyVisibleController) {
        this.a = thirdPartyVisibleController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map;
        ThirdPartyVisibleController thirdPartyVisibleController = this.a;
        String str = thirdPartyVisibleController.LIZ;
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        sb.append(str);
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) sb, new String[]{"|"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
        Iterator it = arrayList.iterator();
        while (true) {
            map = null;
            if (!it.hasNext()) {
                break;
            } else {
                linkedHashMap.put(it.next(), null);
            }
        }
        thirdPartyVisibleController.LIZJ = linkedHashMap;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Final 3rd party hidden platforms: ");
        Map map2 = this.a.LIZJ;
        if (map2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finalHiddenPlatforms");
        } else {
            map = map2;
        }
        sb2.append(map);
        StringBuilderCache.release(sb2);
        final ThirdPartyVisibleController thirdPartyVisibleController2 = this.a;
        C0VO9.LIZJ(new Runnable() { // from class: X.0VBs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<Function0<Unit>> it2 = thirdPartyVisibleController2.LIZLLL.iterator();
                while (it2.hasNext()) {
                    it2.next().invoke();
                }
            }
        });
    }
}
