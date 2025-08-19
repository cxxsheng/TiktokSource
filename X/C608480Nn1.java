package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.window.base.common.starter.ECWindowAddCartStarter;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.router.WindowEntranceInfoScene;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Nn1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608480Nn1 {
    public static final C608480Nn1 LJFF = new C608480Nn1();
    public final /* synthetic */ C609460Nob LIZ = new Object() { // from class: X.0Nob
    };
    public final /* synthetic */ C609450Noa LIZIZ = new Object() { // from class: X.0Noa
    };
    public final /* synthetic */ C0DTV LIZJ = new C0DTV();
    public final /* synthetic */ C609440NoZ LIZLLL = new Object() { // from class: X.0NoZ
    };
    public final /* synthetic */ ECWindowAddCartStarter LJ = new ECWindowAddCartStarter();

    public final void LIZ(Activity activity, WindowV2ProductItemVO currentItem, C608540Nn7 require, String btmPageId, Function1<? super Integer, Unit> function1, Function3<? super String, ? super String, ? super Long, Unit> function3, BtmModel btmModel, WindowEntranceInfoScene entranceInfoScene) {
        Intrinsics.checkNotNullParameter(currentItem, "currentItem");
        Intrinsics.checkNotNullParameter(require, "require");
        Intrinsics.checkNotNullParameter(btmPageId, "btmPageId");
        Intrinsics.checkNotNullParameter(entranceInfoScene, "entranceInfoScene");
        this.LJ.getClass();
        ECWindowAddCartStarter.LIZ(activity, currentItem, require, btmPageId, function1, function3, btmModel, entranceInfoScene);
    }

    public final void LIZIZ(Context context, String currentPromotionId, String enterFrom, String str, String kolId, String secKolId, String str2, Integer num, String str3, String str4, String str5, String str6, JSONObject jSONObject, String str7, boolean z, String str8, String str9, long j, Boolean bool, Map map, String str10, String str11, String str12, Integer num2, String str13, String str14, String str15) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentPromotionId, "currentPromotionId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(kolId, "kolId");
        Intrinsics.checkNotNullParameter(secKolId, "secKolId");
        this.LIZJ.LIZ(context, currentPromotionId, enterFrom, str, kolId, secKolId, str2, num, str3, str4, str5, str6, jSONObject, str7, z, str8, str9, j, bool, map, str10, str11, str12, num2, str13, str14, str15);
    }

    public final void LIZJ(Context context, String schema, String followStatus, JSONObject entranceInfo, Map map, String str, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        this.LIZJ.LIZIZ(context, schema, followStatus, entranceInfo, map, str, num, z);
    }
}
