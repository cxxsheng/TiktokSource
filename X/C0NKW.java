package X;

import com.bytedance.android.shopping.api.host.IECGeckoHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NKW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NKW implements IECGeckoHostService {
    @Override // com.bytedance.android.shopping.api.host.IECGeckoHostService
    public final void downDefaultStoreChannels() {
        Object objCreateFailure;
        String str = C595330NGm.LIZ;
        try {
            Gson gson = new Gson();
            Object obj = "[]";
            try {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_shop_hybrid_channel", String.class, "[]", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                obj = obj2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ge.sto23", "get93def1cha12", "java/lang/Exception", ProfileManager.VERSION);
            }
            objCreateFailure = (List) gson.fromJson((String) obj, new TypeToken<List<? extends String>>() { // from class: X.01mu
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ge.sto23", "dow1defsho1cha10", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        List arrayList = (List) objCreateFailure;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        C595330NGm.LIZ(arrayList);
    }

    @Override // com.bytedance.android.shopping.api.host.IECGeckoHostService
    public final void downLoadResourceByChannel(List<String> channels) {
        Intrinsics.checkNotNullParameter(channels, "channels");
        C595330NGm.LIZ(channels);
    }
}
