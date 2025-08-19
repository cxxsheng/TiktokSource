package X;

import Y.ACallableS71S0300000_44;
import Y.AConsumerS131S0100000_44;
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

/* renamed from: X.18Jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21307418Jx extends AbstractC21307018Jt {
    public final String c = "XSetCalendarEventMethod";

    public final void LIZIZ(C21307118Ju c21307118Ju, C18K5 c18k5, ContentResolver contentResolver) {
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS71S0300000_44(this, c21307118Ju, contentResolver, 2)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS131S0100000_44(c18k5, 79), new AConsumerS131S0100000_44(c18k5, 80)), "private fun createAction…t.\")\n            })\n    }");
    }

    @Override // X.AbstractC21307018Jt
    public final void LIZ(final C21307118Ju params, final C18K1 eventCallbackSet, final XBridgePlatformType type) {
        IHostPermissionDepend iHostPermissionDepend;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(eventCallbackSet, "eventCallbackSet");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            eventCallbackSet.onFailure(0, "context is null!!!!");
            ALog.e(this.c, "obtain context, however context == null");
            return;
        }
        final ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            eventCallbackSet.onFailure(0, "contentResolver is null!!!!");
            ALog.e(this.c, "obtain contentResolver, however contentResolver == null");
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
            iHostPermissionDepend.requestPermission(activityLIZ, (String[]) Arrays.copyOf(strArr, 2), new OnPermissionCallback(params, eventCallbackSet, type, contentResolver) { // from class: X.18Jz
                public final /* synthetic */ C21307118Ju LIZIZ;
                public final /* synthetic */ C18K5 LIZJ;
                public final /* synthetic */ ContentResolver LIZLLL;

                @Override // com.bytedance.ies.xbridge.base.runtime.depend.OnPermissionCallback
                public final void onResult(boolean z, Map<String, ? extends PermissionState> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (z) {
                        C21307418Jx c21307418Jx = this.LIZ;
                        C21307118Ju c21307118Ju = this.LIZIZ;
                        C18K5 c18k5 = this.LIZJ;
                        ContentResolver contentResolver2 = this.LIZLLL;
                        Intrinsics.checkNotNullExpressionValue(contentResolver2, "contentResolver");
                        c21307418Jx.LIZIZ(c21307118Ju, c18k5, contentResolver2);
                        return;
                    }
                    ALog.d(this.LIZ.c, "user denied permission");
                    this.LIZJ.onFailure(0, "user denied permission");
                }

                {
                    this.LIZLLL = contentResolver;
                }
            });
        }
    }
}
