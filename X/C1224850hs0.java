package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hs0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1224850hs0 {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZIZ(Activity activity, int i, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            Nita nita = Nita.INSTANCE;
            if (!nita.hasNitaView(tag)) {
                C441201gt.LIZ("nita_inflate_diamond_loading_view", "0", "");
                return null;
            }
            C441201gt.LIZ("nita_inflate_diamond_loading_view", ProfileManager.VERSION, "");
            AbstractC1680290tia abstractC1680290tia = (AbstractC1680290tia) nita.getNitaView(tag);
            abstractC1680290tia.getClass();
            return C1680320tid.LIZ(abstractC1680290tia, i, activity, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.dia.ca.nea129", "gdyv", "java/lang/Exception", ProfileManager.VERSION);
            C441201gt.LIZ("nita_inflate_diamond_loading_view", "0", "");
            return null;
        }
    }

    public static void LIZ(Activity activity, String tag, List resId, int i) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(resId, "resId");
        C1672450tVw c1672450tVwLIZ = Nita.LIZ(Nita.INSTANCE, tag, null, null, 6);
        c1672450tVwLIZ.b = activity;
        Iterator it = resId.iterator();
        while (it.hasNext()) {
            c1672450tVwLIZ.LIZIZ(((Number) it.next()).intValue());
        }
        c1672450tVwLIZ.c = i;
        c1672450tVwLIZ.LIZ();
    }
}
