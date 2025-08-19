package X;

import android.content.Context;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.16ZH, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ZH {
    public static C19X9 LIZ;

    @JvmStatic
    public static final void LIZ(Context context, int i, Map<String, String> map) {
        String strLJIIIIZZ;
        IAnchorListManager iAnchorListManagerLJIIIIZZ;
        List<AnchorPublishStruct> listLIZIZ;
        List<AnchorPublishStruct> anchorList;
        if (context == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        IAnchorListManager iAnchorListManagerLJIIIIZZ2 = AnchorListService.LJIIIIZZ();
        Object obj = null;
        if (iAnchorListManagerLJIIIIZZ2 != null && (anchorList = iAnchorListManagerLJIIIIZZ2.getAnchorList()) != null && (!anchorList.isEmpty())) {
            arrayList.addAll(anchorList);
        }
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsPermissionCheckOpen() && (iAnchorListManagerLJIIIIZZ = AnchorListService.LJIIIIZZ()) != null && (listLIZIZ = iAnchorListManagerLJIIIIZZ.LIZIZ()) != null && (!listLIZIZ.isEmpty())) {
            arrayList.addAll(listLIZIZ);
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AnchorPublishStruct) next).getType() == i) {
                obj = next;
                break;
            }
        }
        AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) obj;
        if (anchorPublishStruct != null && (strLJIIIIZZ = anchorPublishStruct.LJIIIIZZ()) != null) {
            C1340550ksc.LIZ.getClass();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, C1340550ksc.LJ(strLJIIIIZZ, map));
            smartRouteBuildRoute.withParam("need_bottom_out", true);
            smartRouteBuildRoute.withAnimation(R.anim.bottom_in, 0);
            smartRouteBuildRoute.open();
        }
    }
}
