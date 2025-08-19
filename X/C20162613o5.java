package X;

import android.ss.com.vboost.VboostListener;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13o5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20162613o5 implements VboostListener.VboostApplogListener {
    public static final C20162613o5 LIZ = new C20162613o5();

    @Override // android.ss.com.vboost.VboostListener.VboostApplogListener
    public final void onInternalEventV3(String event, JSONObject jSONObject, String str, String str2, String productType) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(productType, "productType");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, jSONObject, "com.ss.android.ugc.aweme.launcher.config.impl.VBoostSchedulerInitConfigProviderImpl", "com.ss.android.ugc.aweme.launcher.config.impl.VBoostSchedulerInitConfigProviderImpl$getApplogListener$1", "onInternalEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
