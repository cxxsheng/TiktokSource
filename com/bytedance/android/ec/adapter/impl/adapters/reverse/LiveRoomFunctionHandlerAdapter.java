package com.bytedance.android.ec.adapter.impl.adapters.reverse;

import X.InterfaceC2351701Gur;
import Y.AFunctionS482S0100000_51;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler;
import com.bytedance.android.ec.adapter.api.handler.observe.ECConfigObserver;
import com.bytedance.android.ec.adapter.api.logger.IECExternalRoomLogger;
import com.bytedance.android.ec.adapter.api.logger.IECLivePromotionActionListener;
import com.bytedance.android.ec.adapter.api.model.ECFollowPair;
import com.bytedance.android.ec.adapter.api.model.ECIUser;
import com.bytedance.android.ec.adapter.api.model.ECLoginParams;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LiveRoomFunctionHandlerAdapter implements IECLiveRoomFunctionHandler {
    public final IBaseLiveRoomFunctionHandler LIZ;

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final boolean isLinkmic() {
        return this.LIZ.isLinkmic();
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final void onPurchasingIntentionAction() {
        this.LIZ.onPurchasingIntentionAction();
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final Observable<Boolean> previewCompShowEvent() {
        return this.LIZ.previewCompShowEvent();
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final void fullDialogHoverStateChange(int i) {
        this.LIZ.fullDialogHoverStateChange(i, false);
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final void startVBoost(int i) {
        this.LIZ.startVBoost(i);
    }

    public LiveRoomFunctionHandlerAdapter(IBaseLiveRoomFunctionHandler realHandler) {
        Intrinsics.checkNotNullParameter(realHandler, "realHandler");
        this.LIZ = realHandler;
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final void takeLiveRoomScreenshot(final ECConfigObserver<String, String> bitmapObserverEC) {
        Intrinsics.checkNotNullParameter(bitmapObserverEC, "bitmapObserverEC");
        this.LIZ.takeLiveRoomScreenshot(new InterfaceC2351701Gur<String, String>() { // from class: X.1Gun
            @Override // X.InterfaceC2351701Gur
            public final Object getConfig() {
                String config = bitmapObserverEC.getConfig();
                Intrinsics.checkNotNullExpressionValue(config, "getConfig(...)");
                return config;
            }

            @Override // X.InterfaceC2351701Gur
            public final void onChanged(Object obj) {
                bitmapObserverEC.onChanged(obj);
            }
        });
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final <T extends IECExternalRoomLogger> T getLogger(Class<T> loggerClass) throws Exception {
        Intrinsics.checkNotNullParameter(loggerClass, "loggerClass");
        if (Intrinsics.areEqual(loggerClass, IECLivePromotionActionListener.class)) {
            return new IECLivePromotionActionListener() { // from class: X.1Guo
                @Override // com.bytedance.android.ec.adapter.api.logger.IECLivePromotionActionListener
                public final void onClickPromotion(String str, String str2, String str3, JSONObject jSONObject) {
                    ((InterfaceC1617480s5H) this.LIZ.LIZ.getLogger(InterfaceC1617480s5H.class)).onClickPromotion(str, str2, str3, jSONObject);
                }
            };
        }
        throw new Exception("unknown logger class");
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final void onPermissionChange(int i, boolean z) {
        this.LIZ.onPermissionChange(i, z);
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final void sendLogger(String eventName, Map<String, String> logExtra) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.LIZ.sendLogger(eventName, logExtra);
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final Observable<ECIUser> login(Context context, ECLoginParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        IBaseLiveRoomFunctionHandler iBaseLiveRoomFunctionHandler = this.LIZ;
        MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
        builder.setSource(params.getSource());
        builder.setActionType(params.getActionType());
        builder.setEnterFrom(params.getEnterFrom());
        builder.setFromType(params.getFromType());
        builder.setImageUrl(params.getImageUrl());
        builder.setMsg(params.getMsg());
        MiddlewareLoginParams middlewareLoginParamsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(middlewareLoginParamsBuild, "build(...)");
        Observable map = iBaseLiveRoomFunctionHandler.loginIn(context, middlewareLoginParamsBuild).map(new AFunctionS482S0100000_51((Function1) AFLambdaS411S0000000_51.get$arr$(1), 1));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final void detachWindow(Activity activity, String str, Window window) {
        this.LIZ.detachWindow(activity, str, window);
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final void toFullScreen(Activity activity, String str, Window window) {
        this.LIZ.toFullScreen(activity, str, window);
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final void toHalfScreen(Activity activity, String str, Window window) {
        this.LIZ.toHalfScreen(activity, str, window);
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final boolean insertLegalMessage(long j, String content, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        return this.LIZ.insertLegalMessage(j, content, z);
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final void attachWindow(Activity activity, String str, Window window, Function2<? super Boolean, ? super Integer, Unit> function2) {
        this.LIZ.attachWindow(activity, str, window, function2);
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final void jetDanmaku(String str, long j, String str2, String str3) {
        this.LIZ.jetDanmaku(str, j, str2, str3);
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final Observable<ECFollowPair> follow(Context context, String userId, String secUserId, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        Observable map = this.LIZ.follow(context, userId, secUserId, j).map(new AFunctionS482S0100000_51((Function1) AFLambdaS411S0000000_51.get$arr$(0), 1));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final Observable<ECFollowPair> unFollow(Context context, String userId, String secUserId, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        Observable map = this.LIZ.unFollow(context, userId, secUserId, j).map(new AFunctionS482S0100000_51((Function1) AFLambdaS411S0000000_51.get$arr$(2), 1));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final void onCouponMessage(int i, long j, String str, int i2, long j2) {
        this.LIZ.onCouponMessage(i, j, str, i2, j2);
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler
    public final void enterRoom(String businesskey, Bundle businessBundle, String clickMethod, Bundle bundle, Map<String, String> commonLogParams) {
        Intrinsics.checkNotNullParameter(businesskey, "businesskey");
        Intrinsics.checkNotNullParameter(businessBundle, "businessBundle");
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        Intrinsics.checkNotNullParameter(commonLogParams, "commonLogParams");
        this.LIZ.enterRoom(businesskey, businessBundle, clickMethod, bundle, commonLogParams);
    }
}
