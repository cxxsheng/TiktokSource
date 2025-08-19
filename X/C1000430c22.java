package X;

import Y.AComparatorS72S0000000_19;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c22, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000430c22 {
    public static boolean LIZLLL;
    public final NearbyPageType LIZ;
    public final List<InterfaceC787540Uo9> LIZIZ = new ArrayList();
    public final List<InterfaceC787540Uo9> LIZJ = new ArrayList();

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void LIZIZ(InterfaceC787540Uo9 bubble) {
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        ((ArrayList) this.LIZIZ).add(bubble);
    }

    public C1000430c22(NearbyPageType nearbyPageType) {
        this.LIZ = nearbyPageType;
        EventBusWrapper.register(this);
    }

    public final void LIZJ(Activity activity, String from) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(from, "from");
        ArrayList arrayList = (ArrayList) this.LIZIZ;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS72S0000000_19(28));
        }
        ((ArrayList) this.LIZJ).clear();
        ((ArrayList) this.LIZJ).addAll(this.LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start showInner: ");
        sb.append(from);
        LIZ(StringBuilderCache.release(sb));
        WeakReference weakReference = new WeakReference(activity);
        if (weakReference.get() != null && !LIZLLL && !activity.isFinishing() && !((ArrayList) this.LIZJ).isEmpty()) {
            if (C999990c1K.LIZ) {
                LIZ("isPublishNearbyDialogShowing is true");
                return;
            }
            if (!Intrinsics.areEqual(from, "from_cold_boot") && C1117390f4g.LIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("from: ");
                sb2.append(from);
                sb2.append(" mHighPriorityBubbleShowing = ");
                sb2.append(C1117390f4g.LIZ());
                String strRelease = StringBuilderCache.release(sb2);
                C0LQI.LIZ(strRelease);
                LIZ(strRelease);
                return;
            }
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            while (it.hasNext()) {
                InterfaceC787540Uo9 interfaceC787540Uo9 = (InterfaceC787540Uo9) it.next();
                Activity activity2 = (Activity) weakReference.get();
                if (activity2 == null) {
                    return;
                }
                NearbyPageType nearbyPageType = this.LIZ;
                NearbyPageType nearbyPageType2 = NearbyPageType.TAB_NEARBY;
                if (nearbyPageType == null) {
                    nearbyPageType = nearbyPageType2;
                }
                if (interfaceC787540Uo9.LIZIZ(activity2, nearbyPageType, from)) {
                    Activity activity3 = (Activity) weakReference.get();
                    if (activity3 == null) {
                        return;
                    }
                    NearbyPageType nearbyPageType3 = this.LIZ;
                    if (nearbyPageType3 != null) {
                        nearbyPageType2 = nearbyPageType3;
                    }
                    interfaceC787540Uo9.LIZ(activity3, nearbyPageType2, new ALambdaS854S0100000_23(this, 176));
                    LIZLLL = true;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(interfaceC787540Uo9);
                    sb3.append(" ==> true");
                    LIZ(StringBuilderCache.release(sb3));
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(interfaceC787540Uo9);
                sb4.append(" ==> false");
                LIZ(StringBuilderCache.release(sb4));
            }
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("showInner return  bubbleShowing = ");
        sb5.append(LIZLLL);
        sb5.append("  empty? = ");
        sb5.append(((ArrayList) this.LIZJ).isEmpty());
        LIZ(StringBuilderCache.release(sb5));
    }
}
