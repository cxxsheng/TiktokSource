package X;

import Y.ACallableS71S0300000_44;
import Y.AConsumerS49S0400000_44;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostPermissionDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.OnPermissionCallback;
import com.bytedance.ies.xbridge.base.runtime.depend.PermissionState;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.ss.android.agilelogger.ALog;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Ij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21303418Ij extends AbstractC21301318Ho {
    public final String d = "[XCreateCalendarEventMethod]";

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, final XBridgePlatformType type) {
        IHostPermissionDepend iHostPermissionDepend;
        final C18J8 params = (C18J8) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            ALog.e(this.d, "try to obtain context, but got a null.");
            CompletionBlock.DefaultImpls.onFailure$default(callback, CalendarErrorCode.Failed.getValue(), "try to obtain context, but got a null.", null, 4, null);
            return;
        }
        final ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            ALog.e(this.d, "try to obtain contentResolver, but got a null");
            CompletionBlock.DefaultImpls.onFailure$default(callback, CalendarErrorCode.Failed.getValue(), "try to obtain contentResolver, but got a null", null, 4, null);
            return;
        }
        if (params.getIdentifier().length() == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "identifier can not be empty.", null, 4, null);
        }
        String[] strArr = {"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"};
        XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
        if (instance == null || (iHostPermissionDepend = instance.LJIIJ) == null) {
            return;
        }
        if (iHostPermissionDepend.isPermissionAllGranted(context, (String[]) Arrays.copyOf(strArr, 2))) {
            LIZJ(params, callback, type, contentResolver);
            return;
        }
        XBridgeMethodHelper.INSTANCE.getClass();
        Activity activityLIZ = XBridgeMethodHelper.LIZ(context);
        if (activityLIZ == null) {
            return;
        }
        iHostPermissionDepend.requestPermission(activityLIZ, (String[]) Arrays.copyOf(strArr, 2), new OnPermissionCallback() { // from class: X.18Id
            @Override // com.bytedance.ies.xbridge.base.runtime.depend.OnPermissionCallback
            public final void onResult(boolean z, Map<String, ? extends PermissionState> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (z) {
                    C21303418Ij c21303418Ij = this.LIZ;
                    C18J8 c18j8 = params;
                    CompletionBlock<InterfaceC21302418Hz> completionBlock = callback;
                    XBridgePlatformType xBridgePlatformType = type;
                    ContentResolver contentResolver2 = contentResolver;
                    Intrinsics.checkNotNullExpressionValue(contentResolver2, "contentResolver");
                    c21303418Ij.LIZJ(c18j8, completionBlock, xBridgePlatformType, contentResolver2);
                    return;
                }
                Iterator<T> it = result.values().iterator();
                while (it.hasNext()) {
                    if (it.next() == PermissionState.REJECTED) {
                        ALog.d(this.LIZ.d, "user rejected permission");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, CalendarErrorCode.UserRejected.getValue(), "user rejected permission", null, 4, null);
                        return;
                    }
                }
                ALog.d(this.LIZ.d, "user denied permission");
                CompletionBlock.DefaultImpls.onFailure$default(callback, CalendarErrorCode.UserDenied.getValue(), "user denied permission", null, 4, null);
            }
        });
    }

    public final void LIZJ(C18J8 c18j8, CompletionBlock<InterfaceC21302418Hz> completionBlock, XBridgePlatformType xBridgePlatformType, ContentResolver contentResolver) {
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS71S0300000_44(this, c18j8, contentResolver, 5)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS49S0400000_44(this, (C21303418Ij) c18j8, (C18J8) completionBlock, (CompletionBlock<InterfaceC21302418Hz>) xBridgePlatformType, (XBridgePlatformType) contentResolver, (ContentResolver) 1), new Consumer() { // from class: X.04Yj
            @Override // io.reactivex.functions.Consumer
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
            }
        }), "private fun dispatchActi… /* onError */ {})\n\n    }");
    }
}
