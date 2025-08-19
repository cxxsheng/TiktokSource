package X;

import android.app.Activity;
import android.content.Context;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.dux.tools.ContextExtKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927030a7e {
    public static final List<Long> LIZ = new ArrayList();
    public static final HashMap<Long, C925450a56> LIZIZ = new HashMap<>();
    public static final List<Long> LIZJ = new ArrayList();
    public static long LIZLLL;

    public static List LIZ(Context context) {
        BaseListFragmentPanel baseListFragmentPanelHV;
        IFeedDataContext iFeedDataContextFeedDataContext;
        List<Aweme> listV3;
        Long lValueOf;
        Long lValueOf2;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activityLIZ = ContextExtKt.LIZ(context);
        ArrayList arrayList = new ArrayList();
        if (activityLIZ instanceof FragmentActivity) {
            AbstractC21647719h2.w.getClass();
            ActivityResultCaller activityResultCallerYk1 = C565630M0g.LIZ((FragmentActivity) activityLIZ).Yk1();
            if (activityResultCallerYk1 instanceof InterfaceC2209291BSa) {
                C1B2O c1b2oU2 = ((InterfaceC2209291BSa) activityResultCallerYk1).u2();
                if ((c1b2oU2 instanceof C140Z) && (baseListFragmentPanelHV = ((C140Z) c1b2oU2).HV()) != null && (iFeedDataContextFeedDataContext = baseListFragmentPanelHV.feedDataContext()) != null && (listV3 = iFeedDataContextFeedDataContext.v3()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listV3) {
                        if (((Aweme) obj).isLive()) {
                            arrayList2.add(obj);
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        Aweme aweme = (Aweme) it.next();
                        List<Long> list = LIZJ;
                        Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
                        if (roomLIZ != null) {
                            lValueOf = Long.valueOf(roomLIZ.getId());
                        } else {
                            lValueOf = null;
                        }
                        if (!CollectionsKt___CollectionsKt.contains(list, lValueOf)) {
                            Room roomLIZ2 = AwemeUtilsKt.LIZ(aweme);
                            if (roomLIZ2 != null) {
                                lValueOf2 = Long.valueOf(roomLIZ2.getId());
                            } else {
                                lValueOf2 = null;
                            }
                            arrayList.add(lValueOf2);
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
