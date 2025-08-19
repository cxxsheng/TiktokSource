package X;

import Y.AObjectS81S0200000_25;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.rewarded_ad.pendant.ShoppingPendantManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131090fQm extends AbstractC1506330pC0 implements Observer<C1131030fQg> {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1131090fQm(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "initAdShoppingPendant";
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        C1131030fQg c1131030fQg = (C1131030fQg) obj;
        if (c1131030fQg != null) {
            JSONObject jSONObject = new JSONObject();
            C21398218ht.LJ(new ALambdaS550S0200000_25(jSONObject, c1131030fQg, 47), null);
            sendEvent("onPendantTaskStatusUpdate", jSONObject);
            String strLIZJ = c1131030fQg.LIZJ();
            if (strLIZJ != null && strLIZJ.length() > 0) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("text", c1131030fQg.LIZJ());
                sendEvent("onBannerTextUpdate", jSONObject2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAdShoppingPendant: ");
        sb.append(params);
        C1131050fQi.LIZIZ(StringBuilderCache.release(sb));
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        ShoppingPendantManager shoppingPendantManagerLIZ = C1131050fQi.LIZ();
        InterfaceC1131130fQq interfaceC1131130fQq = new InterfaceC1131130fQq() { // from class: X.0fQn
            @Override // X.InterfaceC1131130fQq
            public final void sendEvent(String event, JSONObject params2) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(params2, "params");
                this.LIZ.sendEvent(event, params2);
            }
        };
        boolean zOptBoolean = params.optBoolean("guide_page_show", false);
        C961890b1s c961890b1s = new C961890b1s(zOptBoolean, TimeUnit.SECONDS.toMillis(params.optLong("guide_page_duration", 3L)), params.optString("guide_page_text", activity.getString(R.string.__res_0x7f1182db)));
        shoppingPendantManagerLIZ.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initForMainPage: activity=");
        sb2.append(activity);
        sb2.append(" jsBridge=");
        sb2.append(interfaceC1131130fQq);
        C1131050fQi.LIZIZ(StringBuilderCache.release(sb2));
        if (!shoppingPendantManagerLIZ.a) {
            shoppingPendantManagerLIZ.a = true;
            shoppingPendantManagerLIZ.b = System.currentTimeMillis();
            shoppingPendantManagerLIZ.c = new WeakReference<>(activity);
            shoppingPendantManagerLIZ.d = interfaceC1131130fQq;
            C1131220fQz c1131220fQz = null;
            if (zOptBoolean) {
                Keva keva = C1131060fQj.LIZ;
                if (keva.getBoolean("can_show_guide_page", true)) {
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    if (timeUnit.toDays(System.currentTimeMillis()) > timeUnit.toDays(keva.getLong("last_time_shown_guide_page", 0L))) {
                        c1131220fQz = new C1131220fQz(activity, c961890b1s);
                    }
                }
            }
            shoppingPendantManagerLIZ.i = c1131220fQz;
            if ((activity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) activity) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(shoppingPendantManagerLIZ);
            }
            shoppingPendantManagerLIZ.h.observeForever(shoppingPendantManagerLIZ);
        }
        shoppingPendantManagerLIZ.LIZ(activity);
        MutableLiveData<C1131030fQg> mutableLiveData = C1131050fQi.LIZ().h;
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) activity;
        mutableLiveData.observe(lifecycleOwner2, this);
        mutableLiveData.observe(lifecycleOwner2, new AObjectS81S0200000_25(mutableLiveData, iReturn, 2));
    }
}
