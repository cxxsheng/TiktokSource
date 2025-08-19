package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z0Y, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z0Y {
    public static final List<C1205890hNQ> LIZ(List<String> content) {
        Intrinsics.checkNotNullParameter(content, "content");
        ArrayList arrayList = new ArrayList();
        for (String str : content) {
            if (str != null) {
                try {
                    arrayList.add((C1205890hNQ) C898070Z4w.LIZ.fromJson(str, C1205890hNQ.class));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.q.tex.mo.MessageKt", "convertAiTextMessage", "java/lang/Exception", ProfileManager.VERSION);
                    SearchTool.LIZLLL(e);
                    SearchTool.LJIIL("SearchCommonCustomCrash", e);
                }
            }
        }
        return arrayList;
    }
}
