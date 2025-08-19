package X;

import Y.ACListenerS199S0000000_3;
import Y.ACListenerS532S0100000_3;
import Y.AObjectS309S0100000_18;
import android.content.Context;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.settings.SyncToTTXGWaringContentSettings;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.experiment.PublishVideoSyncXiguaTextExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0T9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746300T9d {
    public static boolean LIZ(int i, Context context, BaseShortVideoContext baseShortVideoContext, Runnable runnable) {
        boolean z;
        String warningContent;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AwemePaasTargetUtilsKt.call(new AObjectS309S0100000_18(atomicBoolean, 34));
        XiguaVideoSyncHelper.LIZ.getClass();
        boolean zLJI = XiguaVideoSyncHelper.LJI(baseShortVideoContext);
        if (atomicBoolean.get() || !baseShortVideoContext.getShareModel().isSyncOpen() || zLJI || !PrivacyPermissionService.LIZIZ.publishAdvancedSettingsExperimentIsEnabled() || baseShortVideoContext.isXGUpdatedUserPublishVideo() || baseShortVideoContext.getPublishModel().getPublishVideoSyncModel() == null || baseShortVideoContext.getPublishModel().getPublishVideoSyncModel().getEnableNewVideoSync()) {
            return false;
        }
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync_ttxg_warning");
        sb.append(currentUserID);
        boolean z2 = Keva.getRepo(StringBuilderCache.release(sb)).getBoolean("has_show_warning_dialog", false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sync_ttxg_warning");
        sb2.append(currentUserID);
        if (Keva.getRepo(StringBuilderCache.release(sb2)).getInt("warning_content_version", 0) != i) {
            z = true;
        } else {
            z = false;
        }
        if (z2 && !z) {
            return false;
        }
        if (C0T9W.LIZIZ()) {
            warningContent = ((C0T9G) PublishVideoSyncXiguaTextExperiment.LIZIZ.getValue()).LIZ();
        } else {
            SyncToTTXGWaringContentSettings.SyncToTTXGWaringConfig syncToTTXGWaringConfig = SyncToTTXGWaringContentSettings.LIZ;
            SettingsManager settingsManager = SettingsManager.getInstance();
            SyncToTTXGWaringContentSettings.SyncToTTXGWaringConfig syncToTTXGWaringConfig2 = SyncToTTXGWaringContentSettings.LIZ;
            SyncToTTXGWaringContentSettings.SyncToTTXGWaringConfig syncToTTXGWaringConfig3 = (SyncToTTXGWaringContentSettings.SyncToTTXGWaringConfig) settingsManager.getValueSafely("afd_publish_sync_alert_tips", SyncToTTXGWaringContentSettings.SyncToTTXGWaringConfig.class, syncToTTXGWaringConfig2);
            if (syncToTTXGWaringConfig3 == null) {
                syncToTTXGWaringConfig3 = syncToTTXGWaringConfig2;
            }
            warningContent = syncToTTXGWaringConfig3.getWarningContent();
            if (warningContent == null && (warningContent = syncToTTXGWaringConfig2.getWarningContent()) == null) {
                warningContent = "";
            }
        }
        C1DRD c1drd = new C1DRD();
        String string = context.getString(R.string.__res_0x7f11875c);
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = string;
        c2260271DSc.LIZ = warningContent;
        c1drd.LIZIZ(context.getString(R.string.__res_0x7f111f0c), new ACListenerS532S0100000_3(runnable, 20));
        c1drd.LIZ(context.getString(R.string.__res_0x7f111160), new ACListenerS199S0000000_3(2));
        CreativeStyleDialogFactory.LIZ(context, 1809, c1drd).show();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("sync_ttxg_warning");
        sb3.append(currentUserID);
        Keva.getRepo(StringBuilderCache.release(sb3)).storeBoolean("has_show_warning_dialog", true);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("sync_ttxg_warning");
        sb4.append(currentUserID);
        Keva.getRepo(StringBuilderCache.release(sb4)).storeInt("warning_content_version", i);
        return true;
    }
}
