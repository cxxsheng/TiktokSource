package X;

import android.app.Activity;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07TI, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07TI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Activity activity, final int i, final InterfaceC1034210cuW listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        HashMap map = new HashMap();
        map.put("verify_type", "phone");
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_verify_popup_show", map, IRoom.class, C274780Aj3.class);
        if (activity != null) {
            LiveDialog.Builder builder = new LiveDialog.Builder(activity, 0);
            builder.LIZ.LJIIJ = true;
            builder.LJI(R.string.__res_0x7f119b06);
            builder.LIZIZ(0, R.string.__res_0x7f11a043, new DialogInterface.OnClickListener() { // from class: X.07TJ
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialog, int i2) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    dialog.dismiss();
                }
            });
            builder.LIZIZ(1, R.string.__res_0x7f11a044, new DialogInterface.OnClickListener() { // from class: X.07TH
                public final /* synthetic */ String b = "guest_connection";

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.dismiss();
                    HashMap map2 = new HashMap();
                    map2.put("verify_type", "phone");
                    MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_verify_popup_click", map2, IRoom.class, new C274780Aj3());
                    Activity activity2 = activity;
                    String str = this.b;
                    int i3 = i;
                    InterfaceC1034210cuW interfaceC1034210cuW = listener;
                    if (i3 != 20089) {
                        if (i3 != 4002168) {
                            IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
                            if (iMiddlewareHostApp != null) {
                                iMiddlewareHostApp.startBindMobileFullFragment(activity2, "live_detail", "live_detail", interfaceC1034210cuW);
                            }
                        } else {
                            IMiddlewareHostApp iMiddlewareHostApp2 = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
                            if (iMiddlewareHostApp2 != null) {
                                iMiddlewareHostApp2.startBindSafeMobileFullFragment(activity2, "live_detail", "live_detail", null, interfaceC1034210cuW);
                            }
                        }
                    } else {
                        IMiddlewareHostApp iMiddlewareHostApp3 = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
                        if (iMiddlewareHostApp3 != null) {
                            iMiddlewareHostApp3.startBindMobileFullFragment(activity2, "live_detail", "live_detail", interfaceC1034210cuW);
                        }
                    }
                    HashMap map3 = new HashMap();
                    map3.put("bind_page_source", str);
                    MiddlewareLiveLogger.inst().sendLog("livesdk_phone_bind_page_show", map3, new C274780Aj3(), IRoom.class);
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.LIZ());
        }
    }
}
