package X;

import Y.ACallableS137S0200000_44;
import Y.AConsumerS131S0100000_44;
import Y.AConsumerS289S0200000_44;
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
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Ik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21303518Ik extends AbstractC21301118Hm {
    public final String d = "[XDeleteCalendarEventMethod]";

    public static void LIZJ(InterfaceC21302218Hx interfaceC21302218Hx, CompletionBlock completionBlock, ContentResolver contentResolver) {
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS137S0200000_44(interfaceC21302218Hx, contentResolver, 23)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44(completionBlock, 90), new AConsumerS289S0200000_44(completionBlock, interfaceC21302218Hx, 9)), "params: XDeleteCalendarE…     )\n                })");
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, final XBridgePlatformType type) {
        IHostPermissionDepend iHostPermissionDepend;
        final InterfaceC21302218Hx params = (InterfaceC21302218Hx) xBaseParamModel;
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
            LIZJ(params, callback, contentResolver);
            return;
        }
        XBridgeMethodHelper.INSTANCE.getClass();
        Activity activityLIZ = XBridgeMethodHelper.LIZ(context);
        if (activityLIZ == null) {
            return;
        }
        iHostPermissionDepend.requestPermission(activityLIZ, (String[]) Arrays.copyOf(strArr, 2), new OnPermissionCallback(params, callback, type, contentResolver) { // from class: X.18Ie
            public final /* synthetic */ InterfaceC21302218Hx LIZIZ;
            public final /* synthetic */ CompletionBlock<C18I0> LIZJ;
            public final /* synthetic */ ContentResolver LIZLLL;

            @Override // com.bytedance.ies.xbridge.base.runtime.depend.OnPermissionCallback
            public final void onResult(boolean z, Map<String, ? extends PermissionState> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (z) {
                    C21303518Ik c21303518Ik = this.LIZ;
                    InterfaceC21302218Hx interfaceC21302218Hx = this.LIZIZ;
                    CompletionBlock<C18I0> completionBlock = this.LIZJ;
                    ContentResolver contentResolver2 = this.LIZLLL;
                    Intrinsics.checkNotNullExpressionValue(contentResolver2, "contentResolver");
                    c21303518Ik.getClass();
                    C21303518Ik.LIZJ(interfaceC21302218Hx, completionBlock, contentResolver2);
                    return;
                }
                Iterator<T> it = result.values().iterator();
                while (it.hasNext()) {
                    if (it.next() == PermissionState.REJECTED) {
                        ALog.d(this.LIZ.d, "user rejected permission");
                        CompletionBlock.DefaultImpls.onFailure$default(this.LIZJ, CalendarErrorCode.UserRejected.getValue(), "user rejected permission", null, 4, null);
                        return;
                    }
                }
                ALog.d(this.LIZ.d, "user denied permission");
                CompletionBlock.DefaultImpls.onFailure$default(this.LIZJ, CalendarErrorCode.UserDenied.getValue(), "user denied permission", null, 4, null);
            }

            {
                this.LIZLLL = contentResolver;
            }
        });
    }
}
