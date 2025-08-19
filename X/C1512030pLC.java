package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.YieldError;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pLC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512030pLC extends AbstractC1506330pC0 {
    public static final IntRange d = RangesKt___RangesKt.until(50000, 60000);
    public final String a;
    public final Map<Integer, InterfaceC537170KvI> b;
    public int c;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1512030pLC(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "routePush";
        this.b = new LinkedHashMap();
        this.c = d.getFirst();
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        final IBulletActivityWrapper activityWrapper;
        Activity activity;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("schema");
        if (strOptString != null && (!TextUtils.isEmpty(strOptString)) && (activityWrapper = getActivityWrapper()) != null) {
            activityWrapper.LJI(new BaseBulletActivityDelegate() { // from class: X.0pLB
                @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                public final void onActivityResult(Activity activity2, int i, int i2, Intent intent) throws JSONException {
                    Bundle extras;
                    String string;
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    if (i2 == 50000) {
                        InterfaceC537170KvI interfaceC537170KvIRemove = this.a.b.remove(Integer.valueOf(i));
                        if (interfaceC537170KvIRemove != null) {
                            JSONObject jSONObject = new JSONObject();
                            if (intent != null && (extras = intent.getExtras()) != null && (string = extras.getString("serialized_data")) != null) {
                                try {
                                    JSONObject jSONObjectOptJSONObject = new JSONObject(string).optJSONObject("data");
                                    if (jSONObjectOptJSONObject != null) {
                                        C0WC6.LIZ(jSONObject, jSONObjectOptJSONObject);
                                    }
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.fra1.RoutePushMethod$handle$3$1$1", "oacres", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            }
                            interfaceC537170KvIRemove.onSuccess(jSONObject, 1, "push callback succeed");
                        }
                    } else {
                        InterfaceC537170KvI interfaceC537170KvIRemove2 = this.a.b.remove(Integer.valueOf(i));
                        if (interfaceC537170KvIRemove2 != null) {
                            interfaceC537170KvIRemove2.onFailed(-1, "resultCode = " + i2);
                        }
                    }
                    activityWrapper.LJ(this);
                    throw new YieldError("An operation is not implemented");
                }
            });
            IBulletActivityWrapper activityWrapper2 = getActivityWrapper();
            if (activityWrapper2 != null && (activity = activityWrapper2.getActivity()) != null) {
                int i = this.c;
                C2249061Cth.LIZLLL();
                if (C2249061Cth.LJFF.LJIIJ(activity, i, strOptString)) {
                    this.b.put(Integer.valueOf(this.c), iReturn);
                    int i2 = this.c + 1;
                    this.c = i2;
                    IntRange intRange = d;
                    if (i2 > intRange.getLast()) {
                        this.c = intRange.getFirst();
                        return;
                    }
                    return;
                }
            }
            iReturn.onFailed(-1, "router not supported");
            return;
        }
        iReturn.onFailed(-1, "params not valid");
    }
}
