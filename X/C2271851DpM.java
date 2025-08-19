package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.visionsearch.model.data.PageModel;
import com.ss.android.ugc.aweme.visionsearch.model.viewmodel.PageFragmentViewModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DpM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271851DpM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String aid) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aid, "aid");
        String strLJIIIIZZ = null;
        if (!NetworkUtils.isNetworkAvailable(context)) {
            if (C2271821DpJ.LJIIJ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toastApi");
            }
            InterfaceC2271941DpV interfaceC2271941DpV = C2271821DpJ.LJIIJ;
            if (interfaceC2271941DpV == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toastApi");
                interfaceC2271941DpV = null;
            }
            interfaceC2271941DpV.LIZ(context);
            return;
        }
        if (!C2271821DpJ.LIZ) {
            BusinessComponentServiceUtils.getBusinessBridgeService().LIZ().LJ(context);
        }
        long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DeviceRegisterManager.getDeviceId());
        sb.append(aid);
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        AbstractC1023460cdB<?, ?> abstractC1023460cdBLIZLLL = C1IUN.LIZJ.LIZLLL(new PageFragmentViewModel(new PageModel(null, "", strRelease, aid, 0, currentPosition, true, "", null)).a, new ArrayList(), false);
        if (abstractC1023460cdBLIZLLL instanceof InterfaceC1334580kiz) {
            obj = abstractC1023460cdBLIZLLL;
        } else {
            obj = null;
        }
        C562600LvD.LIZ = abstractC1023460cdBLIZLLL;
        C2271821DpJ.LIZ().LJFF();
        Bundle bundle = new Bundle();
        bundle.putString("video_from", "from_visual_search_result");
        bundle.putString("refer", "visual_search_result");
        bundle.putInt("page_type", 18);
        bundle.putString("VS_SESSION_ID", strRelease);
        bundle.putString("VS_ENTRANCE_TYPE", "trending_line");
        bundle.putString("VS_ENTER_FROM", "vision_search_result");
        bundle.putSerializable("VS_GROUP_ID", aid);
        bundle.putString("live_enter_method", "live_cell");
        if (obj != null) {
            strLJIIIIZZ = ((InterfaceC1334580kiz) obj).LJIIIIZZ();
        }
        bundle.putString("search_id", strLJIIIIZZ);
        DetailFeedManager detailFeedManager = DetailFeedManager.LIZ;
        InterfaceC1296520jjb interfaceC1296520jjb = new InterfaceC1296520jjb() { // from class: X.1DpS
            @Override // X.InterfaceC1296520jjb
            public final void LIZ(Aweme aweme) {
            }
        };
        detailFeedManager.getClass();
        DetailFeedManager.LIZ().launchDetailActivity(context, bundle, interfaceC1296520jjb);
    }
}
