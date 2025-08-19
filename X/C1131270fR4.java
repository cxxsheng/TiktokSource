package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fR4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131270fR4 extends AbstractC1506330pC0 implements InterfaceC1141280fhD {
    public final String a;
    public long b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // X.InterfaceC1141280fhD
    public final void onComplete() throws JSONException {
        LIZIZ(2, 0L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1131270fR4(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "initAdTaskPendant";
    }

    @Override // X.InterfaceC1141280fhD
    public final void LJIILLIIL(float f, long j) throws JSONException {
        long seconds = C1131290fR6.LIZ().b - TimeUnit.MILLISECONDS.toSeconds(j);
        if (seconds == this.b) {
            return;
        }
        this.b = seconds;
        LIZIZ(1, seconds);
    }

    public final void LIZIZ(int i, long j) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPendantStatusUpdate: status=");
        sb.append(i);
        sb.append(", leftSeconds=");
        sb.append(j);
        StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", i);
        jSONObject.put("left_seconds", j);
        sendEvent("onAdTaskPendantUpdate", jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAdTaskPendant: ");
        sb.append(params);
        StringBuilderCache.release(sb);
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        C1131240fR1 c1131240fR1 = (C1131240fR1) GsonProtectorUtils.fromJson(GsonUtil.getGson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), C1131240fR1.class);
        if (c1131240fR1 == null) {
            iReturn.onFailed(0, "params are invalid");
            return;
        }
        C1131280fR5 c1131280fR5LIZ = C1131290fR6.LIZ();
        c1131280fR5LIZ.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initForMainPage: activity=");
        sb2.append(activity);
        sb2.append(", pendantData=");
        sb2.append(GsonUtil.toJson(c1131240fR1));
        StringBuilderCache.release(sb2);
        if (c1131280fR5LIZ.a == null) {
            c1131280fR5LIZ.a = new WeakReference<>(activity);
            if ((activity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) activity) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(c1131280fR5LIZ);
            }
            if (c1131240fR1.LJ() > 0) {
                c1131280fR5LIZ.b = c1131240fR1.LJ();
            }
            RewardedAdTimer rewardedAdTimer = new RewardedAdTimer(TimeUnit.SECONDS.toMillis(c1131280fR5LIZ.b));
            c1131280fR5LIZ.c = rewardedAdTimer;
            new C1131230fR0(activity, c1131240fR1, rewardedAdTimer);
        }
        LIZIZ(0, c1131240fR1.LJ());
        RewardedAdTimer rewardedAdTimer2 = C1131290fR6.LIZ().c;
        if (rewardedAdTimer2 != null) {
            rewardedAdTimer2.LIZJ(this);
        }
        iReturn.onSuccess(null);
    }
}
