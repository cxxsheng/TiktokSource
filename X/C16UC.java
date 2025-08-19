package X;

import android.content.Context;
import com.bytedance.locallife.biz.collect.guide.SettingData;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16UC, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16UC {
    public static final LinkedList<C16VT> LIZ = new LinkedList<>();
    public static volatile C16VT LIZIZ;

    public static void LIZJ(String str) {
        Iterator<C16VT> it = LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "mBindPoiPages.iterator()");
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().LIZ, str)) {
                it.remove();
                return;
            }
        }
    }

    public static C16VR LIZ(C16UE viewWrapper, Context context) {
        C16VT c16vt;
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        Intrinsics.checkNotNullParameter(context, "context");
        SettingData settingData = C2160408Rr.LIZ;
        String url = viewWrapper.LIZJ;
        Intrinsics.checkNotNullParameter(url, "url");
        List<String> matchUrls = C2160408Rr.LIZ.getMatchUrls();
        if (matchUrls != null && matchUrls.contains(url) && (c16vt = LIZIZ) != null) {
            return new C16VR(c16vt, viewWrapper, context);
        }
        return null;
    }

    public static void LIZIZ(String sessionId, boolean z) {
        C16VT last;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (z) {
            LIZJ(sessionId);
            C16VT c16vt = new C16VT(sessionId);
            LIZIZ = c16vt;
            LIZ.add(c16vt);
            return;
        }
        LIZJ(sessionId);
        LinkedList<C16VT> linkedList = LIZ;
        if (linkedList.isEmpty()) {
            last = null;
        } else {
            last = linkedList.getLast();
        }
        LIZIZ = last;
    }
}
