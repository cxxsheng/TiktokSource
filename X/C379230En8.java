package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.IMContactMigrateUCExperiments;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0En8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379230En8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.put("enable_imuser_uc_migrate", Integer.valueOf(ObjectExtKt.toInt(((Boolean) IMContactMigrateUCExperiments.LIZ.getValue()).booleanValue())));
        params.put("uc_mate_support_single_relation_enable", Integer.valueOf(ObjectExtKt.toInt(ABManager.getInstance().getBooleanValue(true, "uc_mate_support_single_relation_enable", 31744, false))));
    }
}
