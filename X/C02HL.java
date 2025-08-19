package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api.UploadMsgData;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02HL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02HL {
    public static final C02HL LIZ = new C02HL();
    public static final Keva LIZIZ = Keva.getRepo("nearby_exposure_msg_upload_repo");

    public final List<UploadMsgData> LIZ() {
        boolean z;
        ArrayList arrayList;
        String string = LIZIZ.getString("uploaded_msg", "");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList2 = null;
        if (!z) {
            try {
                Object[] objArr = (Object[]) GsonProtectorUtils.fromJson(C021T.LIZIZ(), string, UploadMsgData[].class);
                if (objArr == null) {
                    arrayList = new ArrayList();
                } else {
                    arrayList = new ArrayList(Arrays.asList(objArr));
                }
                arrayList2 = arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas2.byt3.msg4.msg9", "g", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(FunctoolsKt.LIZIZ(this), "parse json array error " + e.getMessage());
            }
        }
        CrashlyticsWrapper.log(FunctoolsKt.LIZIZ(this), "get cache msg: " + arrayList2);
        return arrayList2;
    }

    public final void LIZIZ(Collection<UploadMsgData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            String strLIZJ = C021T.LIZJ(data);
            LIZIZ.storeString("uploaded_msg", strLIZJ);
            CrashlyticsWrapper.log(FunctoolsKt.LIZIZ(this), O.C("save upload msg: ", strLIZJ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas2.byt3.msg4.msg9", "sa", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(FunctoolsKt.LIZIZ(this), O.C("to json error: ", e.getMessage()));
        }
    }
}
