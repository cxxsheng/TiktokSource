package X;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishSettingType;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS0S0030000_18;
import kotlin.jvm.internal.ALambdaS1S0020000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746710TAs {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(boolean z, boolean z2) {
        return z ? "on" : z2 ? "off" : "gray";
    }

    public static void LIZIZ(List publishSettingList) {
        boolean z;
        Object obj;
        Object next;
        boolean z2;
        Intrinsics.checkNotNullParameter(publishSettingList, "publishSettingList");
        Iterator it = publishSettingList.iterator();
        while (true) {
            z = true;
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (((C746740TAv) next).LIZ == PublishSettingType.NEARBY_PUBLISH_FIRST) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C746740TAv c746740TAv = (C746740TAv) next;
        if (c746740TAv != null) {
            boolean z3 = c746740TAv.LJ;
            if (c746740TAv.LJI == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            CreativeMonitorExperiment.LJII("show_fresh_recommend_button", new ALambdaS0S0030000_18(true, z3, z2, 0));
        }
        Iterator it2 = publishSettingList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (((C746740TAv) next2).LIZ == PublishSettingType.NEARBY_PUBLISH_ALLOW) {
                obj = next2;
                break;
            }
        }
        C746740TAv c746740TAv2 = (C746740TAv) obj;
        if (c746740TAv2 != null) {
            boolean z4 = c746740TAv2.LJ;
            if (c746740TAv2.LJI != null) {
                z = false;
            }
            CreativeMonitorExperiment.LJII("show_fresh_allow_button", new ALambdaS1S0020000_18(z4, z, 0));
        }
    }
}
