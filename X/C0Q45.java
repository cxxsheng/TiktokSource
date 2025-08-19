package X;

import android.view.View;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.R;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q45, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q45 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(CallContext callContext) {
        View hybridView;
        if (C637530Osm.LIZ.getValue().intValue() >= 1 && callContext != null && (hybridView = callContext.getHybridView()) != null) {
            hybridView.setTag(R.id.ozi, null);
        }
    }

    public static void LIZJ(View view) {
        HashSet hashSet;
        if (C637530Osm.LIZ.getValue().intValue() >= 1) {
            Object tag = view.getTag(R.id.ozi);
            if ((tag instanceof LinkedHashSet) && (hashSet = (HashSet) tag) != null) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((C0Q46) it.next()).onClean();
                }
            }
            view.setTag(R.id.ozg, null);
        }
    }

    public static void LIZIZ(CallContext callContext, C0Q46 jsbMethod) {
        View hybridView;
        HashSet linkedHashSet;
        Intrinsics.checkNotNullParameter(jsbMethod, "jsbMethod");
        if (C637530Osm.LIZ.getValue().intValue() >= 1 && callContext != null && (hybridView = callContext.getHybridView()) != null) {
            Object tag = hybridView.getTag(R.id.ozi);
            if (!(tag instanceof LinkedHashSet) || (linkedHashSet = (HashSet) tag) == null) {
                linkedHashSet = new LinkedHashSet();
                hybridView.setTag(R.id.ozi, linkedHashSet);
            }
            linkedHashSet.add(jsbMethod);
        }
    }
}
