package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.model.response.ECCategoryData;
import com.bytedance.android.ec.model.response.ECCategoryDataForAi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DLq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341870DLq {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(C0OP6 promotion) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        ArrayList arrayList = new ArrayList();
        ECCategoryData categoryData = promotion.getCategoryData();
        if (categoryData != null) {
            long firstCid = categoryData.getFirstCid();
            long secondCid = categoryData.getSecondCid();
            long thirdCid = categoryData.getThirdCid();
            long fourthCid = categoryData.getFourthCid();
            if (firstCid != 0) {
                arrayList.add(Long.valueOf(firstCid));
                if (secondCid != 0) {
                    arrayList.add(Long.valueOf(secondCid));
                    if (thirdCid != 0) {
                        arrayList.add(Long.valueOf(thirdCid));
                        if (fourthCid != 0) {
                            arrayList.add(Long.valueOf(fourthCid));
                        }
                    }
                }
            }
            try {
                String json = GsonHelper.getDefault().toJson(new ECCategoryDataForAi(promotion.getLeafCategory(), arrayList));
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                return json;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ecc12", "gecatids", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                return "";
            }
        }
        return "";
    }
}
