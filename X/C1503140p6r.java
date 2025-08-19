package X;

import Y.ACallableS125S0200000_31;
import Y.AConsumerS118S0100000_31;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostPermissionDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.OnPermissionCallback;
import com.bytedance.ies.xbridge.base.runtime.depend.PermissionState;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.ss.android.agilelogger.ALog;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0p6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1503140p6r extends AbstractC1502900p6T {
    public final String c;

    public C1503140p6r() {
        String simpleName = Reflection.getOrCreateKotlinClass(C1503140p6r.class).getSimpleName();
        this.c = simpleName == null ? "XRemoveCalendarEventMethod" : simpleName;
    }

    public static void LIZIZ(C1502910p6U c1502910p6U, InterfaceC1502940p6X interfaceC1502940p6X, ContentResolver contentResolver) {
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS125S0200000_31(c1502910p6U, contentResolver, 21)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS118S0100000_31(interfaceC1502940p6X, 33), new AConsumerS118S0100000_31(interfaceC1502940p6X, 34)), "params: XRemoveCalendarE…n error.\")\n            })");
    }

    @Override // X.AbstractC1502900p6T
    public final void LIZ(final C1502910p6U params, final C1502890p6S eventCallbackSet, XBridgePlatformType type) {
        IHostPermissionDepend iHostPermissionDepend;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(eventCallbackSet, "eventCallbackSet");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            ALog.e(this.c, "obtaining context, but got a null.");
            eventCallbackSet.onFailure(0, "context is null!!");
            return;
        }
        final ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            ALog.e(this.c, "obtaining content resolver but got a null.");
            eventCallbackSet.onFailure(0, "contentResolver is null!!");
            return;
        }
        String[] strArr = {"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"};
        XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
        if (instance != null && (iHostPermissionDepend = instance.LJIIJ) != null) {
            if (iHostPermissionDepend.isPermissionAllGranted(context, (String[]) Arrays.copyOf(strArr, 2))) {
                LIZIZ(params, eventCallbackSet, contentResolver);
                return;
            }
            XBridgeMethodHelper.INSTANCE.getClass();
            Activity activityLIZ = XBridgeMethodHelper.LIZ(context);
            if (activityLIZ == null) {
                return;
            }
            iHostPermissionDepend.requestPermission(activityLIZ, (String[]) Arrays.copyOf(strArr, 2), new OnPermissionCallback() { // from class: X.0p6s
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.OnPermissionCallback
                public final void onResult(boolean z, Map<String, ? extends PermissionState> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (z) {
                        C1503140p6r c1503140p6r = this.LIZ;
                        C1502910p6U c1502910p6U = params;
                        InterfaceC1502940p6X interfaceC1502940p6X = eventCallbackSet;
                        ContentResolver contentResolver2 = contentResolver;
                        Intrinsics.checkNotNullExpressionValue(contentResolver2, "contentResolver");
                        c1503140p6r.getClass();
                        C1503140p6r.LIZIZ(c1502910p6U, interfaceC1502940p6X, contentResolver2);
                        return;
                    }
                    eventCallbackSet.onFailure(0, "user denied permission");
                }
            });
        }
    }
}
