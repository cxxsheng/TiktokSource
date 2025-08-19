package X;

import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0NVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599210NVk {
    public static final AnonymousClass0301 LIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = (AnonymousClass0301) GsonHelper.get().fromJson(ECSPService.INSTANCE.getString("sp_key_shop_invalid_room_ids", ""), AnonymousClass0301.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.l.uti.sho67", "glocca", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (AnonymousClass0301) objCreateFailure;
    }
}
