package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.videodetail.PlayletInnerMethodExceptionScopeSetting;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0fON, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129600fON {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        if (str != null && ArraysKt___ArraysKt.contains((String[]) PlayletInnerMethodExceptionScopeSetting.LIZIZ.getValue(), str)) {
            EnsureManager.ensureNotReachHere(new RuntimeException("inner method null"));
        }
    }

    public static void LIZIZ(PlayletVideoParam playletVideoParam) {
        String simpleName;
        if (playletVideoParam == null) {
            return;
        }
        String previousPage = playletVideoParam.getPreviousPage();
        if (previousPage == null || previousPage.length() == 0) {
            EnsureManager.ensureNotReachHere(new RuntimeException("必须传入previous_page参数，参考文档：https://bytedance.larkoffice.com/docx/IZmkdGCFTovLPlxxgNUcCKPinNk，可联系luyunpeng"));
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                simpleName = currentActivity.getClass().getSimpleName();
            } else {
                simpleName = "";
            }
            C1697090u9g.LJIILJJIL("playlet", "playlet_previous_page_exception", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("activity", simpleName)), null, null);
        }
    }
}
