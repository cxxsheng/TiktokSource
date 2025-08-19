package X;

import com.bytedance.android.live.multilink.internal.api.core.service.IMultiLinkInternalService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C38, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C38 {
    @JvmStatic
    public static int LIZ(C0CI6 mergeData) {
        boolean z;
        C315640CIt c315640CIt;
        C0CBI c0cbiLJLJLJ;
        Intrinsics.checkNotNullParameter(mergeData, "mergeData");
        C0C8G multiLinkComponentService = null;
        if (C0C3A.LIZ(mergeData, null)) {
            IMultiLinkInternalService iMultiLinkInternalService = (IMultiLinkInternalService) ServiceManager.getService(IMultiLinkInternalService.class);
            if (iMultiLinkInternalService != null) {
                multiLinkComponentService = iMultiLinkInternalService.getMultiLinkComponentService();
            }
            if (multiLinkComponentService != null && (c0cbiLJLJLJ = multiLinkComponentService.LJLJLJ()) != null && c0cbiLJLJLJ.LJJ()) {
                z = true;
            } else {
                z = false;
            }
            if (!z && (c315640CIt = mergeData.LIZJ) != null) {
                if (c315640CIt.LIZJ != 3) {
                    return 1;
                }
            } else if (mergeData.LIZ.getLinkType() != 3) {
                return 1;
            }
            return 3;
        }
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x03b5  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.gson.JsonObject LIZIZ(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r10) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C38.LIZIZ(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge):com.google.gson.JsonObject");
    }
}
