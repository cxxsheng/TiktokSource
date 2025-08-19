package X;

import com.bytedance.android.live.base.model.ShortTouchArea;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mwp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420040mwp extends BaseStatefulMethod<ShortTouchArea, Object> {
    public final String a = "ShowShortTouchBubbleMethod";

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(ShortTouchArea shortTouchArea, CallContext callContext) {
        ShortTouchArea shortTouchArea2 = shortTouchArea;
        Intrinsics.checkNotNullParameter(shortTouchArea2, "shortTouchArea");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("short touch info is ");
        sb.append(GsonProtectorUtils.toJson(new Gson(), shortTouchArea2));
        ALogger.d(str, StringBuilderCache.release(sb));
        RxBus.LIZJ().LIZ(new C1420170mx2(3, shortTouchArea2.LIZ, shortTouchArea2));
        finishWithSuccess();
    }
}
