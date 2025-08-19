package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.model.Resources;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.GeckoLowSpaceDownWhiteList;
import com.ss.android.ugc.aweme.experiment.GeckoSensitiveBlockList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.01Mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C364001Mt {
    public static HashMap<String, Resources> LIZ;
    public static HashMap<String, Resources> LIZIZ;

    public static HashMap<String, Resources> LIZ() {
        List<C364101Mu> listEmptyList;
        if (LIZ == null) {
            LIZ = new HashMap<>();
            try {
                Lazy lazy = GeckoLowSpaceDownWhiteList.LIZ;
                C01LY c01ly = (C01LY) GeckoLowSpaceDownWhiteList.LIZ.getValue();
                if (c01ly == null || (listEmptyList = c01ly.LIZ()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                C364101Mu[] c364101MuArr = (C364101Mu[]) listEmptyList.toArray(new C364101Mu[0]);
                if (c364101MuArr.length > 0) {
                    for (int i = 0; i < c364101MuArr.length; i++) {
                        Resources resources = new Resources();
                        resources.setGroups(c364101MuArr[i].LIZJ());
                        resources.setChannels(c364101MuArr[i].LIZIZ());
                        LIZ.put(c364101MuArr[i].LIZ(), resources);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.req2.idl1.gec11", "glowsto2whili", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return LIZ;
    }

    public static HashMap<String, Resources> LIZIZ() {
        List<C364101Mu> listEmptyList;
        if (LIZIZ == null) {
            LIZIZ = new HashMap<>();
            try {
                C363901Ms c363901Ms = (C363901Ms) GeckoSensitiveBlockList.LIZ.getValue();
                if (c363901Ms == null || (listEmptyList = c363901Ms.LIZ()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                C364101Mu[] c364101MuArr = (C364101Mu[]) listEmptyList.toArray(new C364101Mu[0]);
                if (c364101MuArr.length > 0) {
                    for (int i = 0; i < c364101MuArr.length; i++) {
                        Resources resources = new Resources();
                        resources.setGroups(c364101MuArr[i].LIZJ());
                        resources.setChannels(c364101MuArr[i].LIZIZ());
                        LIZIZ.put(c364101MuArr[i].LIZ(), resources);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.req2.idl1.gec11", "gsen2sto2blli", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return LIZIZ;
    }
}
