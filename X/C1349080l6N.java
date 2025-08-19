package X;

import Y.ARunnableS364S0100000_28;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.PublishConfig;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import java.util.UUID;
import t.TimonTransmit;

/* renamed from: X.0l6N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349080l6N extends SimpleServiceLoadCallback {
    public final /* synthetic */ PublishVideoJumpActivity LIZ;

    public C1349080l6N(PublishVideoJumpActivity publishVideoJumpActivity) {
        this.LIZ = publishVideoJumpActivity;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
    public final void onLoad(AsyncAVService asyncAVService, long j) {
        PublishConfig.Builder builder = new PublishConfig.Builder();
        builder.videoId(this.LIZ.n);
        builder.shootWay("review_video");
        builder.creationId(UUID.randomUUID().toString());
        builder.musicId(this.LIZ.o);
        builder.challenge(this.LIZ.p);
        builder.videoPath(this.LIZ.a);
        asyncAVService.uiService().publishService().startPublish(this.LIZ, builder.build());
        TimonTransmit.android_app_Activity_runOnUiThread(this.LIZ, new ARunnableS364S0100000_28(this, 34));
    }
}
