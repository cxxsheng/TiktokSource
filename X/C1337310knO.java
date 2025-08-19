package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionHelper;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.music.service.IMusicRecordService;
import com.ss.android.ugc.aweme.music.service.IMusicService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;

/* renamed from: X.0knO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337310knO implements IMusicRecordService {
    public C1337820koD LIZ;

    @Override // com.ss.android.ugc.aweme.music.service.IMusicRecordService
    public final void startRecord(LifecycleOwner lifecycleOwner, Activity activity, MusicModel musicModel, String str, int i, int i2, String str2, String str3, String str4, String str5, Bundle bundle, String str6) {
        startRecord(lifecycleOwner, activity, false, musicModel, str, null, 0, i, i2, str2, str3, str4, str5, bundle, str6, null, null);
    }

    @Override // com.ss.android.ugc.aweme.music.service.IMusicRecordService
    public final void startRecord(LifecycleOwner lifecycleOwner, Activity activity, boolean z, MusicModel musicModel, String str, String str2, int i, int i2, int i3, String str3, String str4, String str5, String str6, Bundle bundle, String str7, String str8, String str9) {
        if (AccountProxyService.userService().getCurUser().isLive()) {
            DmtToast.makeNeutralToast(activity, R.string.__res_0x7f114f62).show();
            return;
        }
        IExternalService orDefault = IExternalService.Companion.getOrDefault();
        if (!orDefault.publishService().checkIsAlreadyPublished(activity)) {
            return;
        }
        if (true == orDefault.landingRecordService().needLegoExecutionDegrade()) {
            PageExecutionHelper.INSTANCE.toggle(PageExecutionType.RECORD_PAGE_ENTER);
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "PageExecution", "enter record page start degrade");
        }
        IMusicService iMusicService = (IMusicService) ServiceManagerExt.getOrNull(IMusicService.class);
        if (musicModel != null && iMusicService != null && !iMusicService.LIZ(musicModel, activity, true)) {
            return;
        }
        C1337820koD c1337820koD = new C1337820koD(activity, new C1337810koC(this, activity, z, str, str2, i, i2, i3, str3, str5, str4, str6, str7, str8, str9, bundle));
        this.LIZ = c1337820koD;
        c1337820koD.LIZ(musicModel);
    }
}
