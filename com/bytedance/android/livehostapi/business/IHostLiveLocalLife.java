package com.bytedance.android.livehostapi.business;

import X.InterfaceC1618650s7A;
import X.InterfaceC1618660s7B;
import X.InterfaceC2340831GdK;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public interface IHostLiveLocalLife extends IService {
    void addDebugData(String str, String str2, String str3, String str4, Object obj);

    void callInjectMessage();

    String createBtmSourceToken(Activity activity, String str, Map<String, ? extends Object> map);

    String createBtmSourceToken(View view, String str, Map<String, ? extends Object> map);

    void doExtremeShelfPreload(String str, FragmentActivity fragmentActivity, long j, String str2, String str3, String str4, String str5, String str6);

    JSONObject fetchSessionInfo(String str);

    JsonObject getBcmChain(View view, int i, boolean z);

    List<Object> getFullCouponInfo();

    InterfaceC1618650s7A getGroupPurchaseAnchorView(Context context, Bundle bundle, String str, Object obj);

    List<Object> getInvalidCouponInfo();

    void getLifeComponentInfo(String str, long j, InterfaceC2340831GdK interfaceC2340831GdK, String str2, String str3);

    InterfaceC1618660s7B getLiveGoodsDetailDialogFragment(String str, boolean z, String str2);

    DialogFragment getLiveGoodsShelvesDialogFragment(String str, Bundle bundle);

    boolean getLiveLifeIconButtonOptEnable();

    JsonObject getPageBtmInfo(View view);

    List<IBackendHandler> getRoomBackendHandlers();

    boolean handleEnterAction(String str, Context context, String str2);

    void initRoomController();

    boolean isLifeCart();

    boolean isLiveLifeMemoryLeakExperimentHit();

    void jumpByPreviewCardInfo(String str, String str2, String str3, String str4, Map<String, String> map, String str5, String str6);

    void log(String str, Map<String, String> map);

    void notifyWatchedRoomCount(String str, int i);

    void openLiveLifeGrouponPage(Map<String, ? extends Object> map);

    void openMiniApp(String str, Context context, String str2, String str3, String str4, String str5);

    void openUrlByBullet(Context context, String str);

    JsonObject postMsg(String str, JsonObject jsonObject, JsonObject jsonObject2, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> function3);

    boolean registerBtmPage(View view, String str, String str2, Map<String, ? extends Object> map);

    int registerLiveLifeMsgCenter(String str, JsonObject jsonObject, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> function3);

    void sendLog(String str, String str2, Map<String, String> map);

    void sendPoiLog(String str, Map<String, String> map, String str2, Boolean bool, Boolean bool2, Integer num);

    void setBcmParams(View view, Map<String, ? extends Object> map);

    void setEnterModuleName(String str, String str2, String str3);

    void setLifeCartShown(String str);

    void setLiveActivity(FragmentActivity fragmentActivity, String str, boolean z);

    boolean startIconAnimation(String str, long j);

    int unRegisterLiveLifeMsgCenter(String str, JsonObject jsonObject, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> function3);

    boolean updateSessionInfo(String str, HashMap<String, String> map);

    /* renamed from: com.bytedance.android.livehostapi.business.IHostLiveLocalLife$-CC, reason: invalid class name */
    /* loaded from: classes48.dex */
    public final /* synthetic */ class CC {
        public static void $default$addDebugData(IHostLiveLocalLife iHostLiveLocalLife, String uniqueKey, String type, String name, String str, Object obj) {
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(name, "name");
        }

        public static void $default$callInjectMessage(IHostLiveLocalLife iHostLiveLocalLife) {
        }

        public static String $default$createBtmSourceToken(IHostLiveLocalLife iHostLiveLocalLife, Activity activity, String sourceBtm, Map map) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
            return null;
        }

        public static String $default$createBtmSourceToken(IHostLiveLocalLife iHostLiveLocalLife, View view, String sourceBtm, Map map) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
            return null;
        }

        public static void $default$doExtremeShelfPreload(IHostLiveLocalLife iHostLiveLocalLife, String uniqueKey, FragmentActivity activity, long j, String anchorId, String enterFromMerge, String enterMethod, String actionType, String enterLocalLifeParams) {
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(anchorId, "anchorId");
            Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            Intrinsics.checkNotNullParameter(enterLocalLifeParams, "enterLocalLifeParams");
        }

        public static JSONObject $default$fetchSessionInfo(IHostLiveLocalLife iHostLiveLocalLife, String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return null;
        }

        public static InterfaceC1618650s7A $default$getGroupPurchaseAnchorView(IHostLiveLocalLife iHostLiveLocalLife, Context context, Bundle bundle, String uniqueKey, Object obj) {
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            return null;
        }

        public static void $default$getLifeComponentInfo(IHostLiveLocalLife iHostLiveLocalLife, String str, long j, InterfaceC2340831GdK interfaceC2340831GdK, String uniqueKey, String extraData) {
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            Intrinsics.checkNotNullParameter(extraData, "extraData");
        }

        public static InterfaceC1618660s7B $default$getLiveGoodsDetailDialogFragment(IHostLiveLocalLife iHostLiveLocalLife, String url, boolean z, String uniqueKey) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            return null;
        }

        public static DialogFragment $default$getLiveGoodsShelvesDialogFragment(IHostLiveLocalLife iHostLiveLocalLife, String uniqueKey, Bundle bundle) {
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            return null;
        }

        public static boolean $default$getLiveLifeIconButtonOptEnable(IHostLiveLocalLife iHostLiveLocalLife) {
            return false;
        }

        public static boolean $default$handleEnterAction(IHostLiveLocalLife iHostLiveLocalLife, String uniqueKey, Context context, String str) {
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            Intrinsics.checkNotNullParameter(context, "context");
            return false;
        }

        public static boolean $default$isLifeCart(IHostLiveLocalLife iHostLiveLocalLife) {
            return false;
        }

        public static boolean $default$isLiveLifeMemoryLeakExperimentHit(IHostLiveLocalLife iHostLiveLocalLife) {
            return false;
        }

        public static void $default$jumpByPreviewCardInfo(IHostLiveLocalLife iHostLiveLocalLife, String uniqueKey, String str, String str2, String eventFrom, Map map, String clickFrom, String str3) {
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
            Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        }

        public static void $default$openUrlByBullet(IHostLiveLocalLife iHostLiveLocalLife, Context context, String scheme) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
        }

        public static boolean $default$registerBtmPage(IHostLiveLocalLife iHostLiveLocalLife, View view, String btm, String str, Map map) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(btm, "btm");
            return false;
        }

        public static int $default$registerLiveLifeMsgCenter(IHostLiveLocalLife iHostLiveLocalLife, String str, JsonObject jsonObject, Function3 jsEventDelegate) {
            Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
            return 0;
        }

        public static void $default$sendLog(IHostLiveLocalLife iHostLiveLocalLife, String uniqueKey, String event, Map map) {
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            Intrinsics.checkNotNullParameter(event, "event");
        }

        public static void $default$setBcmParams(IHostLiveLocalLife iHostLiveLocalLife, View view, Map bcm) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(bcm, "bcm");
        }

        public static void $default$setEnterModuleName(IHostLiveLocalLife iHostLiveLocalLife, String uniqueKey, String moduleName, String actionParams) {
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            Intrinsics.checkNotNullParameter(moduleName, "moduleName");
            Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        }

        public static void $default$setLiveActivity(IHostLiveLocalLife iHostLiveLocalLife, FragmentActivity activity, String uniqueKey, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        }

        public static boolean $default$startIconAnimation(IHostLiveLocalLife iHostLiveLocalLife, String uniqueKey, long j) {
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            return false;
        }

        public static int $default$unRegisterLiveLifeMsgCenter(IHostLiveLocalLife iHostLiveLocalLife, String str, JsonObject jsonObject, Function3 jsEventDelegate) {
            Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
            return 0;
        }

        public static JsonObject $default$getPageBtmInfo(IHostLiveLocalLife iHostLiveLocalLife, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            return new JsonObject();
        }

        public static JsonObject $default$getBcmChain(IHostLiveLocalLife iHostLiveLocalLife, View view, int i, boolean z) {
            Intrinsics.checkNotNullParameter(view, "view");
            return new JsonObject();
        }

        public static JsonObject $default$postMsg(IHostLiveLocalLife iHostLiveLocalLife, String str, JsonObject jsonObject, JsonObject jsonObject2, Function3 jsEventDelegate) {
            Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
            return new JsonObject();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void log$default(IHostLiveLocalLife iHostLiveLocalLife, String str, Map map, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    map = null;
                }
                iHostLiveLocalLife.log(str, map);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
    }
}
