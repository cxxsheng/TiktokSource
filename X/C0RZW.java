package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.adaptation.singlecreation.delegate.RecordPageOnCreateCheckStatus;
import com.ss.android.ugc.aweme.property.MoveRecordActivityCheckEarly;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.ugc.aweme.creative.ReportModel;
import dmt.av.video.router.CreativeRouterBlockManager;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RZW, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RZW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ() {
        PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
        perfStepMonitor.step("creative_tools_pref_path_record_first_frame", "activity_on_create", null);
        perfStepMonitor.step("creative_tools_pref_path_beauty_first_frame", "activity_on_create", null);
        perfStepMonitor.step("creative_tools_pref_path_effect_record_first_frame", "activity_on_create", null);
        perfStepMonitor.start("creative_tools_pref_path_album_icon_first_frame", "activity_on_create", null);
        perfStepMonitor.step("creative_tools_pref_path_music_record_first_frame", "activity_on_create", null);
    }

    public static String LIZ(Activity activity) {
        ReportModel reportModel;
        String stringExtra = activity.getIntent().getStringExtra("shoot_way");
        if (TextUtils.isEmpty(stringExtra)) {
            Serializable serializableExtra = activity.getIntent().getSerializableExtra("EXTRA_EDIT_REPORT_MODEL");
            if ((serializableExtra instanceof EditReportModel) && (reportModel = (ReportModel) serializableExtra) != null) {
                return reportModel.getShootWay();
            }
            return stringExtra;
        }
        return stringExtra;
    }

    public static RecordPageOnCreateCheckStatus LIZIZ(Activity activity, Bundle bundle) {
        Intent intent;
        Intrinsics.checkNotNullParameter(activity, "activity");
        PerfStepMonitor.LIZ.step("creative_tools_pref_path_record_first_frame", "activity_on_scene_create", null);
        boolean z = false;
        if (bundle != null && (intent = activity.getIntent()) != null) {
            intent.putExtra("extra_start_record_time", 0);
        }
        if (!IExternalService.Companion.isInjected()) {
            return RecordPageOnCreateCheckStatus.ERROR_PLUGIN_NOT_LOADED;
        }
        if (C0LKS.LIZ() && !C2317371Fga.LJIJI.isTeenModeOn()) {
            if (!MoveRecordActivityCheckEarly.LIZ() && !C703240RbT.LIZ(activity, LIZ(activity))) {
                ToolsLogUtil.d(C1339120kqJ.LIZIZ, "RecordConditionCheck.check() false");
                return RecordPageOnCreateCheckStatus.ERROR_RECORD_ENV_NOT_READY;
            }
            if (!CreativeRouterBlockManager.LIZ("VideoRecordNewActivity", LIZ(activity))) {
                return RecordPageOnCreateCheckStatus.ERROR_ROUTER_BLOCK;
            }
            if (bundle != null) {
                z = true;
            }
            C0RZX.LIZ = z;
            C690170QvU.LIZIZ(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(activity.getWindow(), 128);
            return RecordPageOnCreateCheckStatus.SUCCESS;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoRecordNewActivityapp privacy check failed: ");
        sb.append(C2317371Fga.LJIJI.isTeenModeOn());
        ToolsLogUtil.e(c1339120kqJ, StringBuilderCache.release(sb));
        return RecordPageOnCreateCheckStatus.ERROR_PRIVACY_NOT_PASSED_OR_TEEN_MODE;
    }
}
