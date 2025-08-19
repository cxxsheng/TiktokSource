package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NMO, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NMO {
    public static final <T extends View> T LIZ(Query query) {
        Intrinsics.checkNotNullParameter(query, "<this>");
        try {
            return (T) query.view();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.pro14.pre.ut.que9", "safv", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
