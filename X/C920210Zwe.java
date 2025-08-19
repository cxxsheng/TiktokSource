package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.openlive.realtime.IUserRealtimeSignalFeature;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zwe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C920210Zwe implements IService {
    public void broadcastAuthUtilsCheckLogin(Context context, boolean z, Function1<? super IBaseUser, Unit> onAuth, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(onAuth, "onAuth");
        Intrinsics.checkNotNullParameter(onError, "onError");
    }

    public void commonPopupMessageWidgetOnInRoomPushEvent(Widget widget, WeakHandler handler, Object event, int i, Function0<Unit> dismissBlock) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(dismissBlock, "dismissBlock");
    }

    public String getSchemaWithDeepLinkFlag(String str) {
        return str;
    }

    public String getSecKey() {
        return "";
    }

    public IUserRealtimeSignalFeature getUserRealtimeSignalFeature() {
        return null;
    }

    public boolean initAudioSDKPluginLoader() {
        return false;
    }

    public boolean isFromDeepLink(Context context, Uri uri) {
        return false;
    }

    public void openAgreeToStartLiveDialog(Object verifyParam) {
        Intrinsics.checkNotNullParameter(verifyParam, "verifyParam");
    }

    public void readLocationForSaas(Context context, Function1<? super String, Unit> runAfter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(runAfter, "runAfter");
    }

    public boolean shouldInterceptUri(Context context, Uri uri) {
        return false;
    }
}
