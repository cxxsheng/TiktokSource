package com.bytedance.android.gamecp.business.gamebind;

import X.AnonymousClass1208;
import X.C12CK;
import X.C19600211fZ;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener;
import com.bytedance.android.gamecp.business.gamebind.api.GameRoleBindApi;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS6S3200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class TencentGameBindManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(5));
    public static Disposable LIZIZ;
    public static C19600211fZ LIZJ;

    public static JSONObject LIZ(String str) {
        if (str == null) {
            return new JSONObject();
        }
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam8.ten", "att3json", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static void LIZIZ(Map params, IGameJSBCallerListener listener) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (Intrinsics.areEqual(params.get("type"), "unbind_auth")) {
            ((GameRoleBindApi) C12CK.LIZ().LIZIZ(GameRoleBindApi.class)).bindRoleAuth(String.valueOf(params.get("game_id")), 1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(listener, 51), 27), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(listener, 52), 27));
        } else {
            ToastUtil.LIZIZ("功能暂不支持", 0);
        }
    }

    public static void LIZJ(Context context, Map map, IGameJSBCallerListener iGameJSBCallerListener) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String str;
        String str2;
        Disposable disposable;
        String string7 = null;
        LIZJ = null;
        Object obj = map.get("route");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        Object obj2 = map.get("common_params");
        if (obj2 != null) {
            string2 = obj2.toString();
        } else {
            string2 = null;
        }
        Object obj3 = map.get("extra_params");
        if (obj3 != null) {
            string3 = obj3.toString();
        } else {
            string3 = null;
        }
        Object obj4 = map.get("extra_attr");
        if (obj4 != null) {
            string7 = obj4.toString();
        }
        try {
            Uri.Builder builderBuildUpon = Uri.parse((String) LIZ.getValue()).buildUpon();
            Object obj5 = map.get("game_id");
            String str3 = "";
            if (obj5 == null || (string4 = obj5.toString()) == null) {
                string4 = "";
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("game_id", string4);
            Object obj6 = map.get("activity_id");
            if (obj6 == null || (string5 = obj6.toString()) == null) {
                string5 = "";
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("activity_id", string5);
            Object obj7 = map.get("role_update_time");
            if (obj7 == null || (string6 = obj7.toString()) == null) {
                string6 = "";
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("role_update_time", string6);
            if (string == null) {
                str = "";
            } else {
                str = string;
            }
            Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("route_params", str);
            if (string2 == null) {
                str2 = "";
            } else {
                str2 = string2;
            }
            Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("custom_track_context", str2);
            if (string3 == null) {
                string3 = "";
            }
            Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("extra_params", string3);
            if (string7 != null) {
                str3 = string7;
            }
            if (!HostProxy.getHostService().getActionHandleService().handle(context, builderAppendQueryParameter6.appendQueryParameter("extra_attr", str3).build())) {
                iGameJSBCallerListener.onError("open platform panel failed");
                return;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            LIZJ = new C19600211fZ(objectRef, string, string2, string7);
            Disposable disposable2 = LIZIZ;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = LIZIZ) != null) {
                disposable.dispose();
            }
            Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("tencentBindRoleResult").observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            LIZIZ = AnonymousClass1208.LIZJ(observableObserveOn, new ALambdaS6S3200000_39(iGameJSBCallerListener, (IGameJSBCallerListener) string, string2, string7, (String) objectRef, (Ref.ObjectRef<String>) 0));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam8.ten", "spla1pag", "java/lang/Exception", ProfileManager.VERSION);
            iGameJSBCallerListener.onError("open platform panel failed");
        }
    }
}
