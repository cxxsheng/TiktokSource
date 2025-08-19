package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.LiveParams;

/* renamed from: X.1G8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2331701G8v implements ServiceLoadSuccessCallback<IExternalService> {
    public final /* synthetic */ Context LIZ;
    public final /* synthetic */ Activity LIZIZ;
    public final /* synthetic */ LiveParams LIZJ;

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
    public final void onSuccess(IExternalService iExternalService, String str) {
        IExternalService iExternalService2 = iExternalService;
        C1EWD.LIZJ(4, "Live", "tools plugin install success");
        if (iExternalService2 != null) {
            iExternalService2.asyncServiceWithActivity(this.LIZ, "Live", new SimpleServiceLoadCallback() { // from class: X.1G8w
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService asyncAVService, long j) {
                    Activity currentActivity = Live.getCurrentActivity(this.LIZ.LIZIZ);
                    if (currentActivity != null) {
                        Live.jumpToLive(currentActivity, this.LIZ.LIZJ, asyncAVService);
                    }
                }
            });
        }
    }

    public C2331701G8v(Context context, Activity activity, LiveParams liveParams) {
        this.LIZ = context;
        this.LIZIZ = activity;
        this.LIZJ = liveParams;
    }
}
