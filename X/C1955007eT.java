package X;

import android.text.TextUtils;
import com.bytedance.android.live.room.api.report.ReportObject;
import com.bytedance.android.live.room.report.ReportTracer;
import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07eT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1955007eT {
    public static ReportObject LIZ(C1955107eU params) {
        ReportObject reportObject;
        Intrinsics.checkNotNullParameter(params, "params");
        ReportTracer.LIZIZ(ReportTracer.EventName.get_report_object);
        if (C1954907eS.LIZ(params.LJ) && !TextUtils.isEmpty(C1956907em.LIZ.getValue())) {
            reportObject = ReportObject.DHXT_Link_OR_PK;
        } else if (params.LJIIIIZZ && !TextUtils.isEmpty(C1956907em.LIZ.getValue()) && C074G.LIZ.getValue().booleanValue()) {
            reportObject = ReportObject.DH_Anchor;
        } else if (params.LJIIIZ != null && new SSettingKey<Boolean>() { // from class: X.07ec
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            reportObject = params.LJIIIZ;
        } else if (!TextUtils.isEmpty(C074H.LIZ.getValue()) && params.LJI != null && (TextUtils.equals("personal_profile", params.LIZLLL) || TextUtils.equals("live_barrage", params.LIZLLL))) {
            reportObject = ReportObject.Comment;
        } else if (TextUtils.equals("room_channel_link", params.LIZLLL) && !TextUtils.isEmpty(C1955707ea.LIZ.getValue())) {
            reportObject = ReportObject.ChannelLink;
        } else {
            reportObject = ReportObject.User;
        }
        ReportTracer.LIZLLL(ReportTracer.EventName.report_object, reportObject.name());
        return reportObject;
    }
}
