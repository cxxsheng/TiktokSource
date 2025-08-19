package X;

import com.ss.android.ugc.aweme.poidetail.container.plugin.business.PoiBusinessFooterPlugin;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zcD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906980zcD {
    public static final ConcurrentHashMap<String, WeakReference<PoiBusinessFooterPlugin>> LIZ = new ConcurrentHashMap<>();

    public static boolean LIZ(C786020Ulh cardInfo, String str) {
        WeakReference<PoiBusinessFooterPlugin> weakReference;
        PoiBusinessFooterPlugin poiBusinessFooterPlugin;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        if (str != null && (weakReference = LIZ.get(str)) != null && (poiBusinessFooterPlugin = weakReference.get()) != null) {
            Iterator<C786020Ulh> it = poiBusinessFooterPlugin.d.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().LIZ, cardInfo.LIZ)) {
                }
            }
            boolean zAdd = poiBusinessFooterPlugin.d.add(cardInfo);
            poiBusinessFooterPlugin.LJIIZILJ();
            return zAdd;
        }
        return false;
    }
}
