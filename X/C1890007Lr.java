package X;

import android.app.Activity;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.setting.LiveConfigSettingKeys;
import com.bytedance.android.gamecp.common.ui.RoomCenterDialog;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostUserService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.07Lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1890007Lr {
    public static TransmitHandler LIZ;

    public static void LIZ(final int i, final int i2, final Activity activity, final InterfaceC1890707Ly interfaceC1890707Ly, final String str) {
        C1890107Ls c1890107Ls = new C1890107Ls(activity);
        c1890107Ls.LIZ.LIZJ = c1890107Ls.LIZ.LIZ.getText(R.string.__res_0x7f1135d6);
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f113542);
        C1889907Lq c1889907Lq = c1890107Ls.LIZ;
        c1889907Lq.LIZLLL = strLJIIJ;
        c1889907Lq.LJ = 17;
        String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f1135cf);
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: X.11y8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                String str2;
                int i4 = i2;
                String str3 = str;
                InterfaceC1890707Ly interfaceC1890707Ly2 = interfaceC1890707Ly;
                if (i4 == 42201) {
                    HashMap map = new HashMap();
                    map.put("button_type", "cancel");
                    C19552811Vb.LJI("livesdk_name_verification_popup_click", new String[]{"PageSourceLog", "Room"}, map);
                } else {
                    HashMap map2 = new HashMap();
                    map2.put("request_page", str3);
                    if (interfaceC1890707Ly2 == null) {
                        str2 = "consume";
                    } else {
                        str2 = "recharge";
                    }
                    map2.put("popup_source", str2);
                    map2.put("click_result", "cancel");
                    C19552811Vb.LJI("livesdk_popup_for_identification_click", new String[]{"PageSourceLog", "Room"}, map2);
                }
                InterfaceC1890707Ly interfaceC1890707Ly3 = interfaceC1890707Ly;
                if (interfaceC1890707Ly3 != null) {
                    interfaceC1890707Ly3.LIZ(0);
                }
                C19597511f8.LIZ(i2, "cancel");
                dialogInterface.dismiss();
            }
        };
        C1889907Lq c1889907Lq2 = c1890107Ls.LIZ;
        c1889907Lq2.LJFF = strLJIIJ2;
        c1889907Lq2.LJI = onClickListener;
        String strLJIIJ3 = C826900WPd.LJIIJ(R.string.__res_0x7f1135a7);
        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: X.11y7
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v33, types: [X.11y9] */
            /* JADX WARN: Type inference failed for: r12v0, types: [X.11yA] */
            /* JADX WARN: Type inference failed for: r4v1, types: [X.0WQb] */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                Object obj;
                int i4 = i2;
                String str2 = str;
                InterfaceC1890707Ly interfaceC1890707Ly2 = interfaceC1890707Ly;
                String str3 = "consume";
                if (i4 == 42201) {
                    HashMap map = new HashMap();
                    map.put("button_type", "confirm");
                    C19552811Vb.LJI("livesdk_name_verification_popup_click", new String[]{"PageSourceLog", "Room"}, map);
                } else {
                    HashMap map2 = new HashMap();
                    map2.put("request_page", str2);
                    if (interfaceC1890707Ly2 == null) {
                        obj = "consume";
                    } else {
                        obj = "recharge";
                    }
                    map2.put("popup_source", obj);
                    map2.put("click_result", "confirm");
                    C19552811Vb.LJI("livesdk_popup_for_identification_click", new String[]{"PageSourceLog", "Room"}, map2);
                }
                C19597511f8.LIZ(i2, "sure");
                final Activity activity2 = activity;
                int i5 = i;
                String str4 = str;
                final InterfaceC1890707Ly interfaceC1890707Ly3 = interfaceC1890707Ly;
                if (interfaceC1890707Ly3 != null) {
                    str3 = "recharge";
                }
                final ?? r4 = new InterfaceC1890707Ly() { // from class: X.0WQb
                    @Override // X.InterfaceC1890707Ly
                    public final void LIZ(int i6) {
                        InterfaceC1890707Ly interfaceC1890707Ly4 = interfaceC1890707Ly3;
                        if (interfaceC1890707Ly4 != null) {
                            interfaceC1890707Ly4.LIZ(i6);
                            return;
                        }
                        if (i6 == 2) {
                            Activity activity3 = activity2;
                            String strLJIIJ4 = C826900WPd.LJIIJ(R.string.__res_0x7f1135a6);
                            String strLJIIJ5 = C826900WPd.LJIIJ(R.string.__res_0x7f113586);
                            DialogInterfaceOnClickListenerC827150WQc dialogInterfaceOnClickListenerC827150WQc = new DialogInterface.OnClickListener() { // from class: X.0WQc
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface2, int i7) {
                                    dialogInterface2.dismiss();
                                }
                            };
                            C826460WNl c826460WNl = new C826460WNl(activity3, 0);
                            c826460WNl.LIZ.LIZLLL = strLJIIJ4;
                            c826460WNl.LIZJ(0, strLJIIJ5, dialogInterfaceOnClickListenerC827150WQc);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(c826460WNl.LIZ());
                        }
                    }
                };
                String secUserId = null;
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.com.n.biz.im.int2.min149", "verwcal1", "java/lang/Exception", ProfileManager.VERSION);
                    C1EWE.LIZLLL("MinorInterceptor", secUserId, e);
                }
                if ((i5 & 1) != 0 && (i5 & 2) != 0) {
                    if (activity2 instanceof InterfaceC819140Vy1) {
                        ((InterfaceC819140Vy1) activity2).LLJI(new InterfaceC819130Vy0() { // from class: X.11y9
                            /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
                            @Override // X.InterfaceC819130Vy0
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LIZ(int r5, android.content.Intent r6) {
                                /*
                                    r4 = this;
                                    android.app.Activity r1 = r1
                                    java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.gamecp.host_api.callback.IGamecpActivityResultListener"
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                                    X.0Vy1 r1 = (X.InterfaceC819140Vy1) r1
                                    r0 = 0
                                    r1.LLJI(r0)
                                    X.07Ly r0 = r2
                                    if (r0 == 0) goto L25
                                    r0 = -1
                                    java.lang.String r3 = "key_verify_result"
                                    r2 = 0
                                    if (r5 != r0) goto L26
                                    if (r6 == 0) goto L35
                                    int r0 = r6.getIntExtra(r3, r2)
                                    r1 = 3
                                    if (r0 != r1) goto L28
                                    X.07Ly r0 = r2
                                    r0.LIZ(r1)
                                L25:
                                    return
                                L26:
                                    if (r6 == 0) goto L35
                                L28:
                                    int r0 = r6.getIntExtra(r3, r2)
                                    r1 = 2
                                    if (r0 != r1) goto L35
                                    X.07Ly r0 = r2
                                    r0.LIZ(r1)
                                    return
                                L35:
                                    X.07Ly r0 = r2
                                    r0.LIZ(r2)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C19715411y9.LIZ(int, android.content.Intent):void");
                            }
                        });
                    }
                    if (GameCpTargetUtils.isDouyinOrDyliteOrHuoshanOrLegouOrJingxuan()) {
                        Uri uriBuild = Uri.parse(LiveConfigSettingKeys.DOUYIN_COMMON_CERTIFICATION_URL.getValue()).buildUpon().appendQueryParameter("request_page", str4).appendQueryParameter("request_code", "101").build();
                        if (uriBuild != null) {
                            HostProxy.getHostService().getHostAction().handleSchema(activity2, uriBuild.toString(), new Bundle());
                        }
                    }
                    dialogInterface.dismiss();
                }
                if ((i5 & 2) != 0) {
                    Bundle bundle = new Bundle();
                    bundle.putString("enter_from", "minor");
                    bundle.putString("request_page", str4);
                    bundle.putString("popup_source", str3);
                    IHostUserService userService = HostProxy.getHostService().getUserService();
                    if (userService != null && userService.user().isLogin()) {
                        secUserId = userService.user().getSecUserId(userService.user().getCurrentUserId());
                    }
                    HostProxy.getHostService().getLiveService().LJZ(activity2, secUserId, bundle, new InterfaceC19715611yB() { // from class: X.11yA
                        @Override // X.InterfaceC19715611yB
                        public final void LIZ(boolean z) {
                            int i6;
                            InterfaceC1890707Ly interfaceC1890707Ly4 = r4;
                            if (interfaceC1890707Ly4 != null) {
                                if (z) {
                                    i6 = 3;
                                } else {
                                    i6 = 1;
                                }
                                interfaceC1890707Ly4.LIZ(i6);
                            }
                        }
                    }, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, ProfileManager.VERSION)));
                }
                dialogInterface.dismiss();
            }
        };
        C1889907Lq c1889907Lq3 = c1890107Ls.LIZ;
        c1889907Lq3.LJII = strLJIIJ3;
        c1889907Lq3.LJIIIIZZ = onClickListener2;
        c1889907Lq3.LJIIIZ = new DialogInterface.OnCancelListener() { // from class: X.07Lx
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C19597511f8.LIZ(i2, "cancel");
                InterfaceC1890707Ly interfaceC1890707Ly2 = interfaceC1890707Ly;
                if (interfaceC1890707Ly2 != null) {
                    interfaceC1890707Ly2.LIZ(0);
                }
            }
        };
        C1889907Lq c1889907Lq4 = c1890107Ls.LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new RoomCenterDialog(c1889907Lq4.LIZ, c1889907Lq4, null));
    }
}
