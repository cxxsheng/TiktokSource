package X;

import android.app.Dialog;
import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.share.command.Schema;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LuO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562090LuO {
    public static void LIZ(Context context, final Dialog dialog, String str, String str2, String str3, Schema schema, Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (function0 != null) {
            function0.invoke();
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("token_form", str);
        eventMapBuilder.appendParam("token_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("report_entrance_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.backflow.views.ReportTextView", "com.ss.android.ugc.aweme.backflow.views.ReportTextView$Companion", "onClick", "(Landroid/content/Context;Landroid/app/Dialog;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/share/command/Schema;Lkotlin/jvm/functions/Function0;)V", "0");
        if (schema != null) {
            C1350530l8i.LIZIZ("report", schema, str2, str, null, "report");
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f116154)).show();
        } else if (str != null && str2 != null && str3 != null) {
            CommandServiceImpl.LIZJ().LJIIL(context, str, str2, str3, new InterfaceC562640LvH() { // from class: X.0LuQ
                @Override // X.InterfaceC562640LvH
                public final void onFinish() {
                    Dialog dialog2 = dialog;
                    if (dialog2 != null) {
                        dialog2.dismiss();
                    }
                }
            });
        }
    }
}
