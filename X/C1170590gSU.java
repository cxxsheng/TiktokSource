package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.absettings.SearchEnterPathTypeForPresentContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.partshow.JumpEntranceInfo;
import com.ss.android.ugc.aweme.partshow.SearchPartShowService;
import com.ss.android.ugc.aweme.partshow.helper.SearchPartShowPlayHelper;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gSU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170590gSU implements SearchPartShowService {
    public static final C1170590gSU LIZ = new C1170590gSU();
    public static boolean LIZIZ = true;

    @Override // com.ss.android.ugc.aweme.partshow.SearchPartShowService
    public final boolean isPartShowExperimentEnable() {
        return C1170560gSR.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.partshow.SearchPartShowService
    public final boolean canMoveToNext() {
        if (C1170560gSR.LIZLLL()) {
            return LIZIZ;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.partshow.SearchPartShowService
    public final boolean isSearchPartShowFinished(FragmentActivity fragmentActivity) {
        C1170580gST c1170580gSTLIZ = C1170570gSS.LIZ(fragmentActivity);
        if (c1170580gSTLIZ == null) {
            return false;
        }
        boolean z = c1170580gSTLIZ.a;
        c1170580gSTLIZ.a = false;
        return z;
    }

    @Override // com.ss.android.ugc.aweme.partshow.SearchPartShowService
    public final Bundle getPartShowParam(JumpEntranceInfo jumpEntranceInfo, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jumpEntranceInfo, "jumpEntranceInfo");
        boolean z = false;
        if (jSONObject != null && jSONObject.optInt("is_brand_query") == 1) {
            z = true;
        }
        return getPartShowParam(jumpEntranceInfo, z);
    }

    @Override // com.ss.android.ugc.aweme.partshow.SearchPartShowService
    public final void setWhenPlay(Context context, Object oPlayRequest) {
        InterfaceC1685040tqF interfaceC1685040tqF;
        Intrinsics.checkNotNullParameter(oPlayRequest, "oPlayRequest");
        Lazy lazy = SearchPartShowPlayHelper.LIZ;
        if (C1170560gSR.LIZIZ(context) && (oPlayRequest instanceof InterfaceC1685040tqF) && (interfaceC1685040tqF = (InterfaceC1685040tqF) oPlayRequest) != null) {
            interfaceC1685040tqF.LJIILJJIL(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.partshow.SearchPartShowService
    public final Bundle getPartShowParam(JumpEntranceInfo jumpEntranceInfo, String str) {
        Intrinsics.checkNotNullParameter(jumpEntranceInfo, "jumpEntranceInfo");
        JSONObject jSONObject = null;
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.par11.se.sea420", "gpar9spar", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return getPartShowParam(jumpEntranceInfo, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.partshow.SearchPartShowService
    public final Bundle getPartShowParam(JumpEntranceInfo jumpEntranceInfo, boolean z) {
        Intrinsics.checkNotNullParameter(jumpEntranceInfo, "jumpEntranceInfo");
        Context context = jumpEntranceInfo.getContext();
        if (context != null) {
            Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
            if (!z) {
                String entrance = jumpEntranceInfo.getEntrance();
                Intrinsics.checkNotNullParameter(entrance, "entrance");
                if (C1170560gSR.LIZLLL() && ((Set) SearchEnterPathTypeForPresentContainer.LIZIZ.getValue()).contains(entrance) && (activityByContext instanceof IMainActivity) && Intrinsics.areEqual(jumpEntranceInfo.getEventType(), "homepage_hot")) {
                    Aweme aweme = jumpEntranceInfo.getAweme();
                    if (aweme != null && aweme.isAd()) {
                        return null;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("page_type", 2);
                    return bundle;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
