package X;

import Y.ARunnableS364S0100000_28;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import t.TimonTransmit;

/* renamed from: X.0l6A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348950l6A extends SimpleServiceLoadCallback {
    public final /* synthetic */ EditConfig LIZ;
    public final /* synthetic */ PublishVideoJumpActivity LIZIZ;

    public C1348950l6A(PublishVideoJumpActivity publishVideoJumpActivity, EditConfig editConfig) {
        this.LIZIZ = publishVideoJumpActivity;
        this.LIZ = editConfig;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
    public final void onLoad(AsyncAVService asyncAVService, long j) {
        asyncAVService.uiService().editService().startTextEdit(this.LIZIZ, this.LIZ);
        TimonTransmit.android_app_Activity_runOnUiThread(this.LIZIZ, new ARunnableS364S0100000_28(this, 36));
    }
}
