package X;

import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ri0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707290Ri0 {
    public static final void LIZIZ(InterfaceC705870Rfi interfaceC705870Rfi) {
        Intrinsics.checkNotNullParameter(interfaceC705870Rfi, "<this>");
        String networkAccessType = NetworkUtils.getNetworkAccessType(C704300RdB.LIZIZ());
        Intrinsics.checkNotNullExpressionValue(networkAccessType, "getNetworkAccessType(...)");
        interfaceC705870Rfi.param("connect_type", networkAccessType);
        try {
            C13B7 networkQuality = TTNetInit.getNetworkQuality();
            if (networkQuality != null) {
                interfaceC705870Rfi.param("common_net_quality_http_rtt", networkQuality.LIZIZ);
                interfaceC705870Rfi.param("common_net_quality_transport_rtt", networkQuality.LIZ);
                interfaceC705870Rfi.param("common_net_quality_download_speed", networkQuality.LIZJ);
            }
            interfaceC705870Rfi.param("common_net_quality_connect_type", TTNetInit.getEffectiveConnectionType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pe.ipm.par32", "acon9ty", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg:");
            sb.append(th.getMessage());
            Log.e("PerfNetQualityUtils", StringBuilderCache.release(sb));
        }
    }

    public static final void LIZ(InterfaceC705870Rfi interfaceC705870Rfi, ShortVideoContext shortVideoContext) {
        boolean zContainsEffect;
        String effectIdOrNull;
        Intrinsics.checkNotNullParameter(interfaceC705870Rfi, "<this>");
        if (shortVideoContext == null) {
            return;
        }
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        String shootWay = editReportModel.getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        interfaceC705870Rfi.param("shoot_way", shootWay);
        String contentSource = editReportModel.getContentSource();
        if (contentSource == null) {
            contentSource = "";
        }
        interfaceC705870Rfi.param("content_source", contentSource);
        String contentType = editReportModel.getContentType();
        if (contentType == null) {
            contentType = "";
        }
        interfaceC705870Rfi.param("content_type", contentType);
        String enterFrom = editReportModel.getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        interfaceC705870Rfi.param("enter_from", enterFrom);
        String str2 = shortVideoContext.F;
        if (str2 == null) {
            str2 = "";
        }
        interfaceC705870Rfi.param("creation_id", str2);
        String enterMethod = editReportModel.getEnterMethod();
        if (enterMethod != null) {
            str = enterMethod;
        }
        interfaceC705870Rfi.param("enter_method", str);
        RecordPresetResource recordPresetResource = shortVideoContext.L1;
        if (recordPresetResource != null) {
            zContainsEffect = recordPresetResource.containsEffect();
        } else {
            zContainsEffect = false;
        }
        interfaceC705870Rfi.param("record_with_effect", zContainsEffect);
        RecordPresetResource recordPresetResource2 = shortVideoContext.L1;
        if (recordPresetResource2 != null && (effectIdOrNull = recordPresetResource2.getEffectIdOrNull()) != null) {
            interfaceC705870Rfi.param("record_with_effect_id", effectIdOrNull);
        }
    }
}
