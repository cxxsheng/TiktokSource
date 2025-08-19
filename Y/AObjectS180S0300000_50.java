package Y;

import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.LiveParams;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes47.dex */
public class AObjectS180S0300000_50 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final Object invoke$1(AObjectS180S0300000_50 aObjectS180S0300000_50, Object obj) {
        return Live.lambda$openLiveRecord$5((Context) aObjectS180S0300000_50.l0, (Activity) aObjectS180S0300000_50.l1, (LiveParams) aObjectS180S0300000_50.l2, (CallScope) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(final AObjectS180S0300000_50 aObjectS180S0300000_50, Object obj) {
        ((IExternalService) obj).asyncServiceWithActivity((Context) aObjectS180S0300000_50.l0, "Live", new SimpleServiceLoadCallback() { // from class: X.1G8x
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                Activity currentActivity = Live.getCurrentActivity((Activity) this.LIZ.l1);
                if (currentActivity != null) {
                    Live.jumpToLive(currentActivity, (LiveParams) this.LIZ.l2, asyncAVService);
                }
            }
        });
        return null;
    }

    public AObjectS180S0300000_50(Context context, Activity activity, LiveParams liveParams, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = context;
            this.l1 = activity;
            this.l2 = liveParams;
        } else {
            this.l0 = context;
            this.l1 = activity;
            this.l2 = liveParams;
        }
    }
}
