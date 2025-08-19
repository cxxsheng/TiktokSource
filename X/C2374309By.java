package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.CertificateTaskStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09By, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2374309By {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(CertificateTaskStruct certificateTaskInfo, int i, Long l, Integer num, int i2) {
        String str;
        Intrinsics.checkNotNullParameter(certificateTaskInfo, "certificateTaskInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("id", certificateTaskInfo.getDownloadId());
        eventMapBuilderNewBuilder.appendParam("name", certificateTaskInfo.getFileName());
        eventMapBuilderNewBuilder.appendParam("url", certificateTaskInfo.getFileUrl());
        eventMapBuilderNewBuilder.appendParam("content_length", l);
        eventMapBuilderNewBuilder.appendParam("status_code", num);
        eventMapBuilderNewBuilder.appendParam("is_success", i2);
        if (i == 1) {
            str = "transaction";
        } else {
            str = "verify";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_certificate_download_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.downloadlist.MobCertificateTask", "com.ss.android.ugc.aweme.enterprise.downloadlist.MobCertificateTask", "mobCertificateDownloadResult", "(Lcom/ss/android/ugc/aweme/enterprise/downloadlist/model/CertificateTaskStruct;ILjava/lang/Long;Ljava/lang/Integer;I)V", "0");
    }
}
