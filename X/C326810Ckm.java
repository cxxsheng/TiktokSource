package X;

import android.view.View;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0Ckm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326810Ckm {
    public static final C326810Ckm LIZ = new C326810Ckm();

    public static AnchorV4TrackerImpl LIZIZ(AnchorV4VM anchorV4VM) {
        if (anchorV4VM == null) {
            return null;
        }
        AnchorV4TrackerImpl anchorV4TrackerImpl = anchorV4VM.H0;
        if (anchorV4TrackerImpl != null) {
            return anchorV4TrackerImpl;
        }
        AnchorV4TrackerImpl anchorV4TrackerImpl2 = new AnchorV4TrackerImpl(anchorV4VM);
        anchorV4TrackerImpl2.LIZIZ = anchorV4VM;
        return anchorV4TrackerImpl2;
    }

    public static void LIZ(C326810Ckm c326810Ckm, AnchorV4VM anchorV4VM, String str, Map map, boolean z, boolean z2, String str2, String str3, PageFinder pageFinder, int i) {
        PageFinder pageFinderVia = pageFinder;
        String str4 = str3;
        String str5 = str2;
        boolean z3 = z2;
        boolean z4 = z;
        if ((i & 4) != 0) {
            map = null;
        }
        if ((i & 8) != 0) {
            z4 = false;
        }
        if ((i & 16) != 0) {
            z3 = true;
        }
        if ((i & 32) != 0) {
            str5 = "";
        }
        if ((i & 128) != 0) {
            str4 = null;
        }
        if ((i & 256) != 0) {
            pageFinderVia = null;
        }
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            if (C337620D5h.LIZJ(str4)) {
                linkedHashMap.put("btm", str4);
            }
            anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap;
            if (pageFinderVia == null) {
                pageFinderVia = PageFinder.via((View) null);
            }
            anchorV4TrackerImplLIZIZ.LIZ(str, z3, str5, z4, pageFinderVia);
        }
    }
}
