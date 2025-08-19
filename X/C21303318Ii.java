package X;

import Y.ACallableS137S0200000_44;
import Y.AConsumerS131S0100000_44;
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
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Ii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21303318Ii extends AbstractC21300918Hk {
    public final String d = "[XReadCalendarEventMethod]";

    public static void LIZJ(InterfaceC21302118Hw interfaceC21302118Hw, CompletionBlock completionBlock, ContentResolver contentResolver) {
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS137S0200000_44(interfaceC21302118Hw, contentResolver, 24)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44(completionBlock, 91), new AConsumerS131S0100000_44(completionBlock, 92)), "params: XReadCalendarEve…message}\")\n            })");
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, final XBridgePlatformType type) {
        IHostPermissionDepend iHostPermissionDepend;
        final InterfaceC21302118Hw params = (InterfaceC21302118Hw) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            ALog.e(this.d, "try to obtain context, but got a null.");
            CompletionBlock.DefaultImpls.onFailure$default(callback, CalendarErrorCode.Failed.getValue(), "try to obtain context, but got a null.", null, 4, null);
            return;
        }
        if (params.getIdentifier().length() == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "identifier can not be empty.", null, 4, null);
        }
        final ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            ALog.e(this.d, "try to obtain contentResolver, but got a null");
            CompletionBlock.DefaultImpls.onFailure$default(callback, CalendarErrorCode.Failed.getValue(), "try to obtain contentResolver, but got a null", null, 4, null);
            return;
        }
        XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
        if (instance == null || (iHostPermissionDepend = instance.LJIIJ) == null) {
            return;
        }
        if (iHostPermissionDepend.isPermissionAllGranted(context, "android.permission.READ_CALENDAR")) {
            LIZJ(params, callback, contentResolver);
            return;
        }
        XBridgeMethodHelper.INSTANCE.getClass();
        Activity activityLIZ = XBridgeMethodHelper.LIZ(context);
        if (activityLIZ == null) {
            return;
        }
        iHostPermissionDepend.requestPermission(activityLIZ, new String[]{"android.permission.READ_CALENDAR"}, new OnPermissionCallback(params, callback, type, contentResolver) { // from class: X.18If
            public final /* synthetic */ InterfaceC21302118Hw LIZIZ;
            public final /* synthetic */ CompletionBlock<C18I1> LIZJ;
            public final /* synthetic */ ContentResolver LIZLLL;

            @Override // com.bytedance.ies.xbridge.base.runtime.depend.OnPermissionCallback
            public final void onResult(boolean z, Map<String, ? extends PermissionState> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (z) {
                    C21303318Ii c21303318Ii = this.LIZ;
                    InterfaceC21302118Hw interfaceC21302118Hw = this.LIZIZ;
                    CompletionBlock<C18I1> completionBlock = this.LIZJ;
                    ContentResolver contentResolver2 = this.LIZLLL;
                    Intrinsics.checkNotNullExpressionValue(contentResolver2, "contentResolver");
                    c21303318Ii.getClass();
                    C21303318Ii.LIZJ(interfaceC21302118Hw, completionBlock, contentResolver2);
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
