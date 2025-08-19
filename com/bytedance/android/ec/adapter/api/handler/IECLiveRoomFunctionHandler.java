package com.bytedance.android.ec.adapter.api.handler;

import X.C2351721Gut;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import com.bytedance.android.ec.adapter.api.handler.observe.ECConfigObserver;
import com.bytedance.android.ec.adapter.api.logger.IECExternalRoomLogger;
import com.bytedance.android.ec.adapter.api.model.ECFollowPair;
import com.bytedance.android.ec.adapter.api.model.ECIUser;
import com.bytedance.android.ec.adapter.api.model.ECLoginParams;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes48.dex */
public interface IECLiveRoomFunctionHandler {
    public static final C2351721Gut Companion = new Object() { // from class: X.1Gut
    };

    void attachWindow(Activity activity, String str, Window window, Function2<? super Boolean, ? super Integer, Unit> function2);

    void detachWindow(Activity activity, String str, Window window);

    void enterRoom(String str, Bundle bundle, String str2, Bundle bundle2, Map<String, String> map);

    Observable<ECFollowPair> follow(Context context, String str, String str2, long j);

    void fullDialogHoverStateChange(int i);

    <T extends IECExternalRoomLogger> T getLogger(Class<T> cls);

    boolean insertLegalMessage(long j, String str, boolean z);

    boolean isLinkmic();

    void jetDanmaku(String str, long j, String str2, String str3);

    Observable<ECIUser> login(Context context, ECLoginParams eCLoginParams);

    void onCouponMessage(int i, long j, String str, int i2, long j2);

    void onPermissionChange(int i, boolean z);

    void onPurchasingIntentionAction();

    Observable<Boolean> previewCompShowEvent();

    void sendLogger(String str, Map<String, String> map);

    void startVBoost(int i);

    void takeLiveRoomScreenshot(ECConfigObserver<String, String> eCConfigObserver);

    void toFullScreen(Activity activity, String str, Window window);

    void toHalfScreen(Activity activity, String str, Window window);

    Observable<ECFollowPair> unFollow(Context context, String str, String str2, long j);
}
