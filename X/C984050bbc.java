package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bbc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984050bbc {
    public static final void LIZ(FrequencyInfo frequencyInfo, ImpressionData.Type type) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(frequencyInfo, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        List<String> actions = frequencyInfo.getActions();
        if (actions != null) {
            String lowerCase = type.name().toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolValueOf = Boolean.valueOf(actions.contains(lowerCase));
        } else {
            boolValueOf = null;
        }
        if (C547560LSt.LIZLLL(boolValueOf, false)) {
            String strLJFF = C547560LSt.LJFF(frequencyInfo.getObjectType());
            String objectIndex = frequencyInfo.getObjectIndex();
            String str = "";
            if (objectIndex == null) {
                objectIndex = "";
            }
            String objectSvrData = frequencyInfo.getObjectSvrData();
            if (objectSvrData != null) {
                str = objectSvrData;
            }
            C984160bbn c984160bbnLIZ = C984150bbm.LIZ(new ImpressionData(type, strLJFF, objectIndex, str), 7);
            MsgUploadManager msgUploadManager = MsgUploadManager.LIZ;
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            msgUploadManager.LIZIZ(application, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c984160bbnLIZ.LIZ));
        }
    }
}
