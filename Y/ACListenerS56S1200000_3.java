package Y;

import X.C07M4;
import X.C1721806hx;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1034210cuW;
import X.InterfaceC311570C3c;
import android.app.Activity;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Handler;
import com.bytedance.android.live.broadcast.dialog.LiveBroadcastEducationDialog;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.MultiLinkBroadcastOrSwtSceneActionHandler;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ACListenerS56S1200000_3 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS56S1200000_3(Activity activity, InterfaceC1034210cuW interfaceC1034210cuW, int i) {
        this.$t = i;
        this.l1 = activity;
        this.s0 = "send_message";
        this.l2 = interfaceC1034210cuW;
    }

    public static final void onClick$0(ACListenerS56S1200000_3 aCListenerS56S1200000_3, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        Activity activity = (Activity) aCListenerS56S1200000_3.l1;
        String str = aCListenerS56S1200000_3.s0;
        ((IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class)).startBindMobileFullFragment(activity, "live_detail", "live_detail", (InterfaceC1034210cuW) aCListenerS56S1200000_3.l2);
        HashMap map = new HashMap();
        map.put("bind_page_source", str);
        C1721806hx.LIZIZ.LIZLLL("phone_bind_page_show", map, new Object[0]);
    }

    public static final void onClick$1(ACListenerS56S1200000_3 aCListenerS56S1200000_3, DialogInterface dialogInterface, int i) {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            final MultiLinkBroadcastOrSwtSceneActionHandler multiLinkBroadcastOrSwtSceneActionHandler = (MultiLinkBroadcastOrSwtSceneActionHandler) aCListenerS56S1200000_3.l1;
            final Activity activity = (Activity) aCListenerS56S1200000_3.l2;
            final String str = aCListenerS56S1200000_3.s0;
            iInteractService.guestDisconnect(CameraPositionSearchWaitTime.DEFAULT, new InterfaceC311570C3c() { // from class: X.07ch
                @Override // X.InterfaceC311570C3c
                public final void LIZ() {
                    ToastUtil.centerToast(R.string.__res_0x7f119fcc);
                }

                @Override // X.InterfaceC311570C3c
                public final void LIZIZ() {
                    ToastUtil.centerToast(R.string.__res_0x7f119fcb);
                    Handler handlerLIZIZ = GlobalHandler.LIZIZ();
                    final MultiLinkBroadcastOrSwtSceneActionHandler multiLinkBroadcastOrSwtSceneActionHandler2 = multiLinkBroadcastOrSwtSceneActionHandler;
                    final Activity activity2 = activity;
                    final String str2 = str;
                    handlerLIZIZ.post(new Runnable() { // from class: X.07cg
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            multiLinkBroadcastOrSwtSceneActionHandler2.handleMultiBroadcast(activity2, str2);
                        }
                    });
                }
            });
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$3(ACListenerS56S1200000_3 aCListenerS56S1200000_3, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        Activity activity = (Activity) aCListenerS56S1200000_3.l1;
        String str = aCListenerS56S1200000_3.s0;
        ((IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class)).startBindMobileFullFragment(activity, "live_detail", "live_detail", (InterfaceC1034210cuW) aCListenerS56S1200000_3.l2);
        HashMap map = new HashMap();
        map.put("bind_page_source", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_phone_bind_page_show", map, new C274780Aj3(), IRoom.class);
    }

    public static final void onClick$2(ACListenerS56S1200000_3 aCListenerS56S1200000_3, DialogInterface dialog, int i) {
        LiveBroadcastEducationDialog liveBroadcastEducationDialog;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.handleSchema(((C07M4) aCListenerS56S1200000_3.l1).LIZ, Uri.parse(aCListenerS56S1200000_3.s0));
        }
        dialog.dismiss();
        HashMap map = new HashMap();
        map.put("click_position", "learn");
        map.putAll((Map) aCListenerS56S1200000_3.l2);
        C2359291HGy.LIZLLL().sendLog("livesdk_violate_learn_pop_click", map, new Object[0]);
        if ((dialog instanceof LiveBroadcastEducationDialog) && (liveBroadcastEducationDialog = (LiveBroadcastEducationDialog) dialog) != null) {
            liveBroadcastEducationDialog.dismiss("learn", ((C07M4) aCListenerS56S1200000_3.l1).LIZLLL);
        } else {
            dialog.dismiss();
        }
    }

    public ACListenerS56S1200000_3(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
