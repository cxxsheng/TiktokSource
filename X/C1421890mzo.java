package X;

import android.app.Activity;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.method.abs.LogoutResultModel;
import com.bytedance.android.annie.service.userinfo.IUserInfoService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mzo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421890mzo extends AbstractC1414760moJ<JsonObject, LogoutResultModel> {
    public final WeakReference<Activity> a;

    public C1421890mzo(WeakReference<Activity> activityRef) {
        Intrinsics.checkNotNullParameter(activityRef, "activityRef");
        this.a = activityRef;
    }

    public C1421890mzo(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Object objProvideInstance = providerFactory.provideInstance(Activity.class);
        if (objProvideInstance != null) {
            this.a = new WeakReference<>(objProvideInstance);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Activity activity;
        JsonObject params = (JsonObject) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String bizKey = context.getBizKey();
        Intrinsics.checkNotNullExpressionValue(bizKey, "context.bizKey");
        IUserInfoService iUserInfoService = (IUserInfoService) Annie.LJIIIZ(IUserInfoService.class, bizKey);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String key : params.keySet()) {
            String asString = params.get(key).getAsString();
            Intrinsics.checkNotNullExpressionValue(key, "key");
            asString.toString();
            linkedHashMap.put(key, asString);
        }
        WeakReference<Activity> weakReference = this.a;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            iUserInfoService.LJJZZIII(activity, new C1421900mzp(this));
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        LogoutResultModel logoutResultModel = new LogoutResultModel();
        logoutResultModel.LIZ(LogoutResultModel.Code.Failed);
        logoutResultModel.LIZIZ("Activity is Null");
        finishWithResult(logoutResultModel);
    }
}
