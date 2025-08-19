package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.android.btm.impl.ShowIdUpdateReason;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.PageWoods;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F0V, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F0V {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIJJ() != 1) {
            z = false;
        }
        LIZ = z;
    }

    public static void LIZ(Activity activity, ShowIdUpdateReason showIdUpdateReason) {
        Object tag;
        C1F0T c1f0tLIZ;
        PageInfo pageInfoCurrent;
        View viewPeekDecorView = activity.getWindow().peekDecorView();
        if (viewPeekDecorView != null) {
            tag = viewPeekDecorView.getTag(R.id.cdg);
        } else {
            tag = null;
        }
        if (Intrinsics.areEqual(tag, Boolean.TRUE) && (c1f0tLIZ = PageWoods.LIZ(activity)) != null) {
            View viewPeekDecorView2 = activity.getWindow().peekDecorView();
            if (viewPeekDecorView2 != null) {
                viewPeekDecorView2.setTag(R.id.cdg, Boolean.FALSE);
            }
            ConcurrentHashMap<String, C1F0U> concurrentHashMap = c1f0tLIZ.b;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, C1F0U> entry : concurrentHashMap.entrySet()) {
                if (entry.getValue().f) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(((C1F0U) ((Map.Entry) it.next()).getValue()).LIZ());
            }
            for (Object obj : CollectionsKt___CollectionsKt.filterNotNull(arrayList)) {
                String str = BtmPageRecorder.LIZ;
                PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(obj);
                if (pageInfoStackLJIIIIZZ != null && (pageInfoCurrent = pageInfoStackLJIIIIZZ.current()) != null) {
                    pageInfoCurrent.updateShowIdIfNeed(showIdUpdateReason);
                }
            }
        }
    }
}
