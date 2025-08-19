package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.dcard.DCard;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cJr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1011480cJr {
    public static final CopyOnWriteArrayList<DCard> LIZ = new CopyOnWriteArrayList<>();

    public static void LIZ(DCard dcard) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(dcard, "dcard");
        CopyOnWriteArrayList<DCard> copyOnWriteArrayList = LIZ;
        if (copyOnWriteArrayList.size() >= 3) {
            ((DCard) CollectionsKt__MutableCollectionsKt.removeFirst(copyOnWriteArrayList)).LIZ();
            ALog.w("DCardPreloadManager", "over max recycle count, remove one");
        }
        copyOnWriteArrayList.add(dcard);
        Iterator it = ((CopyOnWriteArrayList) dcard.LIZJ).iterator();
        while (it.hasNext()) {
            View viewLIZIZ = ((C1011420cJl) it.next()).LIZIZ();
            if (viewLIZIZ != null && (viewGroup = (ViewGroup) viewLIZIZ.getParent()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLIZIZ);
            }
        }
    }
}
