package X;

import android.view.View;
import com.bytedance.android.livesdk.livecommerce.model.ECV2RoomTagOfflineInfo;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0OWG, reason: invalid class name */
/* loaded from: classes7.dex */
public interface C0OWG {
    void IN(String str, boolean z, boolean z2);

    void JA(boolean z);

    float[] SF(int i, float[] fArr);

    String TG();

    View Z9();

    Pair ZO(String str);

    void dismissAllowingStateLoss();

    void doPromotionListCartEntryIconMotion();

    String gS();

    Map<String, String> getReportParams();

    boolean isDialogShowing();

    void iw(PromotionCategory promotionCategory);

    void kv(ECV2RoomTagOfflineInfo eCV2RoomTagOfflineInfo);

    void switchFlashConfig(boolean z);

    void vA(boolean z);

    float[] xc();

    int zQ();
}
