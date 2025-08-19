package X;

import Y.ARunnableS365S0100000_29;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IStartEditPageCallback;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import t.TimonTransmit;

/* renamed from: X.0m6h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387720m6h implements IStartEditPageCallback {
    public final /* synthetic */ PublishVideoJumpActivity LIZ;

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IStartEditPageCallback
    public final void onFinish() {
        TimonTransmit.android_app_Activity_runOnUiThread(this.LIZ, new ARunnableS365S0100000_29(this, 7));
    }

    public C1387720m6h(PublishVideoJumpActivity publishVideoJumpActivity) {
        this.LIZ = publishVideoJumpActivity;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IStartEditPageCallback
    public final void onOutPermission(boolean z) {
        if (!z) {
            TimonTransmit.android_app_Activity_runOnUiThread(this.LIZ, new ARunnableS365S0100000_29(this, 6));
        }
    }
}
