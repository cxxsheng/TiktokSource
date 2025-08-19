package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livehostapi.business.depend.locallife.ShortTermState;
import com.bytedance.android.livehostapi.business.depend.locallife.ShortTermStateListener;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.livesdkapi.service.ICurrentInteractionUiAction;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.ss.android.ugc.aweme.live.message.LiveLocalLifeMessage;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import com.ss.android.ugc.aweme.live.msgcenter.interfaces.ReleaseScene;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gc6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340071Gc6 extends AbstractC2340261GcP {
    public final C2340101Gc9 i;
    public final C2243901ClN j;

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onActivityCreated() {
        ILiveMergeRoomController.DefaultImpls.onActivityCreated(this);
        C2238841CdD.LIZ(new C20300514Oq("enter_room"));
    }

    @Override // X.AbstractC19830212bZ, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onEnterRoomPrepared() {
        ILiveMergeRoomController.DefaultImpls.onEnterRoomPrepared(this);
        MsgCenter.a.LJFF(new C2236861Ca1("event_enter_room", null, null, 6));
    }

    static {
        C2243901ClN c2243901ClN = new C2243901ClN("event_lls_live_request_location_permission", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("global_listener", Boolean.TRUE)), new C0JYB() { // from class: X.0Xdl
            @Override // X.C0JYB
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                String packageName;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                try {
                    Activity activityLIZ = C21285618Bn.LIZ(LiveLocalLifeViewModel.f11070O);
                    if (activityLIZ == null) {
                        activityLIZ = AppMonitor.INSTANCE.getCurrentActivity();
                    }
                    Intent intentLIZIZ = PermissionKeeperBusinessService.LIZ().LIZIZ();
                    if (intentLIZIZ == null) {
                        intentLIZIZ = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        if (activityLIZ != null) {
                            packageName = activityLIZ.getPackageName();
                        } else {
                            packageName = null;
                        }
                        intentLIZIZ.setData(Uri.fromParts("package", packageName, null));
                    }
                    if (activityLIZ != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityLIZ, intentLIZIZ);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.con2.LiveLocalLifeMsgCenterController$Companion$requestLocationPermissionListener$1", "orec1me", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJI(c2243901ClN);
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
    public final void onResume() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            return;
        }
        Event event = new Event("event_live_maybe_exit_to_preview", System.currentTimeMillis(), null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source", "open_schema");
        linkedHashMap.put("special_params", "checkWhenOnResume");
        event.setMapParams(linkedHashMap);
        EventCenter.enqueueEvent(event);
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onDestroy() {
        Context contextLIZ;
        FragmentActivity fragmentActivity;
        ILiveService liveService;
        ILiveLocalLifeService iLiveLocalLifeService;
        ILiveMergeRoomController.DefaultImpls.onDestroy(this);
        if (C010I.LIZ()) {
            if (LJIIJJI()) {
                contextLIZ = LJIIIZ();
            } else {
                contextLIZ = C21285618Bn.LIZ(this.h);
            }
            if ((contextLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLIZ) != null) {
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
                if ((liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) || (liveService = TTLiveService.getLiveService()) == null || (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) == null) {
                    return;
                }
                iLiveLocalLifeService.removeShortTermStateListener(fragmentActivity, this.i);
            }
        }
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onExitRoom() {
        Context contextLIZ;
        FragmentActivity fragmentActivity;
        ILiveLocalLifeService iLiveLocalLifeService;
        ILiveService liveService;
        ILiveLocalLifeService iLiveLocalLifeService2;
        ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
        C2238841CdD.LIZ(new C20300514Oq("exit_room"));
        MsgCenter.a.LJFF(new C2236861Ca1("event_exit_room", null, null, 6));
        ReleaseScene scene = ReleaseScene.EXIT_ROOM;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Iterator<T> it = MsgCenter.d.iterator();
        while (it.hasNext()) {
            ((InterfaceC2243781ClB) it.next()).LIZIZ(scene, null);
        }
        synchronized (C2340181GcH.LIZ) {
            C2340181GcH.LIZJ = 0;
            C2340181GcH.LIZIZ = 0L;
        }
        if (LJIIJJI()) {
            contextLIZ = LJIIIZ();
        } else {
            contextLIZ = C21285618Bn.LIZ(this.h);
        }
        if ((contextLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLIZ) != null) {
            if (C010I.LIZ()) {
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
                if ((liveLocalLifeViewModelLIZ == null || !liveLocalLifeViewModelLIZ.l) && (liveService = TTLiveService.getLiveService()) != null && (iLiveLocalLifeService2 = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                    iLiveLocalLifeService2.removeShortTermStateListener(fragmentActivity, this.i);
                }
            } else {
                ILiveService liveService2 = TTLiveService.getLiveService();
                if (liveService2 != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService2.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                    iLiveLocalLifeService.removeShortTermStateListener(fragmentActivity, this.i);
                }
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.h);
            if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.l) {
                return;
            }
            MsgCenter msgCenter = MsgCenter.a;
            MsgCenter.LJII(this.j);
        }
    }

    @Override // X.AbstractC2340261GcP
    public final void LJIILIIL(LiveLocalLifeMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        MsgCenter msgCenter = MsgCenter.a;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("type", Integer.valueOf(message.type));
        String str = message.body;
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("body", str);
        msgCenter.LJFF(new C2236861Ca1("poi_live_message_deliver", MapsKt__MapsKt.mutableMapOf(pairArr), null, 4));
    }

    public final void LJIILJJIL(ShortTermState shortTermState) {
        boolean z;
        MsgCenter msgCenter = MsgCenter.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("data_name", "short_term_state_change");
        Pair[] pairArr = new Pair[2];
        if (shortTermState.LIZ > 0) {
            z = true;
        } else {
            z = false;
        }
        pairArr[0] = TuplesKt.to("is_showing", Boolean.valueOf(z));
        pairArr[1] = TuplesKt.to("frame", MapsKt__MapsKt.mapOf(TuplesKt.to("top", Integer.valueOf(shortTermState.LIZIZ.top)), TuplesKt.to("left", Integer.valueOf(shortTermState.LIZIZ.left)), TuplesKt.to("bottom", Integer.valueOf(shortTermState.LIZIZ.bottom)), TuplesKt.to("right", Integer.valueOf(shortTermState.LIZIZ.right))));
        linkedHashMap.put("data", MapsKt__MapsKt.mutableMapOf(pairArr));
        msgCenter.LJFF(new C2236861Ca1("live_life_set_data", linkedHashMap, null, 4));
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onContextAttached(Context context) {
        ILiveLocalLifeService iLiveLocalLifeService;
        ILiveLocalLifeService iLiveLocalLifeService2;
        ShortTermState shortTermState;
        ILiveService liveService;
        ILiveLocalLifeService iLiveLocalLifeService3;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onContextAttached(context);
        if (context instanceof FragmentActivity) {
            if (C010I.LIZ()) {
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.h);
                if ((liveLocalLifeViewModelLIZ == null || !liveLocalLifeViewModelLIZ.l) && (liveService = TTLiveService.getLiveService()) != null && (iLiveLocalLifeService3 = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                    iLiveLocalLifeService3.addShortTermStateListener((FragmentActivity) context, this.i);
                }
            } else {
                ILiveService liveService2 = TTLiveService.getLiveService();
                if (liveService2 != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService2.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                    iLiveLocalLifeService.addShortTermStateListener((FragmentActivity) context, this.i);
                }
            }
            ILiveService liveService3 = TTLiveService.getLiveService();
            if (liveService3 != null && (iLiveLocalLifeService2 = (ILiveLocalLifeService) liveService3.liveLocalLifeService(ILiveLocalLifeService.class)) != null && (shortTermState = iLiveLocalLifeService2.getShortTermState((FragmentActivity) context)) != null) {
                LJIILJJIL(shortTermState);
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.h);
            if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.l) {
                return;
            }
            MsgCenter msgCenter = MsgCenter.a;
            MsgCenter.LJI(this.j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Gc9] */
    public C2340071Gc6(String roomId, final String uniqueKey) {
        super(roomId, uniqueKey);
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.i = new ShortTermStateListener() { // from class: X.1Gc9
            @Override // com.bytedance.android.livehostapi.business.depend.locallife.ShortTermStateListener
            public final void onChange(ShortTermState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                this.LIZ.LJIILJJIL(state);
            }
        };
        this.j = new C2243901ClN("event_live_life_valid_action", null, new C0JYB() { // from class: X.1Gbo
            @Override // X.C0JYB
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                String strLJFF;
                String roomId2;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
                if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
                    return;
                }
                if (map == null || (strLJFF = C513001sT.LJFF(map, "source")) == null) {
                    strLJFF = "";
                }
                C2340401Gcd.LIZ("show_transparency_livesdk", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action_behavior", strLJFF)), true);
                ICurrentInteractionUiAction currentInteractionUiAction = ((IMiddlewareLiveService) ServiceManager.LJIIJ(ILiveService.class)).getCurrentInteractionUiAction();
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(uniqueKey);
                if (liveLocalLifeViewModelLIZ2 != null) {
                    roomId2 = liveLocalLifeViewModelLIZ2.il1().getRoomId();
                } else {
                    roomId2 = null;
                }
                currentInteractionUiAction.showInteractionAndEnterRoom(roomId2);
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(uniqueKey);
                if (liveLocalLifeViewModelLIZ3 != null) {
                    liveLocalLifeViewModelLIZ3.pl1("none", "none");
                }
            }
        });
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJI(new C2243901ClN("life_live_shelf_api_preload", null, new C0JYB() { // from class: X.0pKl
            /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r1
              0x000d: PHI (r1v5 java.lang.Long) = (r1v1 java.lang.Long), (r1v6 java.lang.Long) binds: [B:13:0x0025, B:6:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.C0JYB
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.String r10, java.util.Map<java.lang.String, ? extends java.lang.Object> r11, java.util.Map<java.lang.String, ? extends java.lang.Object> r12) {
                /*
                    r9 = this;
                    java.lang.String r0 = "eventName"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    r2 = 0
                    if (r11 == 0) goto L9
                    goto Lf
                L9:
                    r1 = r2
                    if (r11 == 0) goto Ld
                    goto L1f
                Ld:
                    r0 = r2
                    goto L2f
                Lf:
                    java.lang.String r0 = "age_limit"
                    java.lang.Object r0 = r11.get(r0)     // Catch: java.lang.Exception -> L59
                    if (r0 == 0) goto L9
                    long r0 = X.C2238841CdD.LIZJ(r0)     // Catch: java.lang.Exception -> L59
                    java.lang.Long r1 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L59
                L1f:
                    java.lang.String r0 = "random_time"
                    java.lang.Object r0 = r11.get(r0)     // Catch: java.lang.Exception -> L59
                    if (r0 == 0) goto Ld
                    int r0 = X.C2238841CdD.LIZIZ(r0)     // Catch: java.lang.Exception -> L59
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L59
                L2f:
                    X.1GeF r3 = new X.1GeF     // Catch: java.lang.Exception -> L59
                    if (r1 == 0) goto L38
                    long r4 = r1.longValue()     // Catch: java.lang.Exception -> L59
                    goto L3b
                L38:
                    r4 = 300000(0x493e0, double:1.482197E-318)
                L3b:
                    r6 = 0
                    if (r0 == 0) goto L3f
                    goto L41
                L3f:
                    r7 = 0
                    goto L45
                L41:
                    int r7 = r0.intValue()     // Catch: java.lang.Exception -> L59
                L45:
                    r8 = r6
                    r3.<init>(r4, r6, r7, r8)     // Catch: java.lang.Exception -> L59
                    java.lang.String r1 = "Unit-life_live_shelf_api_preload"
                    if (r11 == 0) goto L53
                    java.lang.String r0 = r11.toString()     // Catch: java.lang.Exception -> L59
                    if (r0 != 0) goto L55
                L53:
                    java.lang.String r0 = ""
                L55:
                    X.C412720G0d.LIZ(r1, r0, r2)     // Catch: java.lang.Exception -> L59
                    return
                L59:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.l.uti.UnitRegister$registerShelfApiPreload$1"
                    java.lang.String r2 = "orec1me"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.String r0 = "life_live_shelf_api_preload"
                    X.C412720G0d.LIZIZ(r4, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1511760pKl.LIZ(java.lang.String, java.util.Map, java.util.Map):void");
            }
        }));
        MsgCenter.LJI(new C2243901ClN("life_live_shelf_detail_api_preload", null, new C0JYB() { // from class: X.0pKh
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00b4 A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:3:0x000d, B:5:0x0019, B:6:0x001d, B:10:0x0032, B:12:0x0038, B:13:0x0047, B:16:0x004f, B:18:0x0057, B:19:0x005a, B:22:0x0066, B:24:0x0070, B:29:0x0095, B:30:0x009d, B:32:0x00a4, B:34:0x00aa, B:35:0x00ae, B:37:0x00b4, B:39:0x00c0, B:40:0x00c4, B:43:0x00cc, B:45:0x00d2, B:46:0x00d6, B:51:0x00e3, B:53:0x00e9, B:55:0x00f1, B:57:0x00f9, B:59:0x0104, B:61:0x0108, B:63:0x0110, B:68:0x0136, B:70:0x013e, B:72:0x015c, B:74:0x0166, B:76:0x016a, B:78:0x0172, B:79:0x018a, B:82:0x01a1, B:89:0x01ba, B:91:0x01c9, B:94:0x01d0, B:87:0x01b4, B:25:0x0080, B:27:0x0084, B:99:0x0213, B:102:0x021b), top: B:107:0x000d }] */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00cc A[Catch: Exception -> 0x021f, TRY_ENTER, TryCatch #0 {Exception -> 0x021f, blocks: (B:3:0x000d, B:5:0x0019, B:6:0x001d, B:10:0x0032, B:12:0x0038, B:13:0x0047, B:16:0x004f, B:18:0x0057, B:19:0x005a, B:22:0x0066, B:24:0x0070, B:29:0x0095, B:30:0x009d, B:32:0x00a4, B:34:0x00aa, B:35:0x00ae, B:37:0x00b4, B:39:0x00c0, B:40:0x00c4, B:43:0x00cc, B:45:0x00d2, B:46:0x00d6, B:51:0x00e3, B:53:0x00e9, B:55:0x00f1, B:57:0x00f9, B:59:0x0104, B:61:0x0108, B:63:0x0110, B:68:0x0136, B:70:0x013e, B:72:0x015c, B:74:0x0166, B:76:0x016a, B:78:0x0172, B:79:0x018a, B:82:0x01a1, B:89:0x01ba, B:91:0x01c9, B:94:0x01d0, B:87:0x01b4, B:25:0x0080, B:27:0x0084, B:99:0x0213, B:102:0x021b), top: B:107:0x000d }] */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0130  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x0205  */
            /* JADX WARN: Removed duplicated region for block: B:96:0x0208  */
            /* JADX WARN: Type inference failed for: r0v72, types: [X.1Ggp] */
            /* JADX WARN: Type inference failed for: r1v12, types: [android.net.Uri] */
            /* JADX WARN: Type inference failed for: r1v2 */
            /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Map] */
            /* JADX WARN: Type inference failed for: r1v4 */
            /* JADX WARN: Type inference failed for: r1v5, types: [android.net.Uri] */
            @Override // X.C0JYB
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.String r30, java.util.Map<java.lang.String, ? extends java.lang.Object> r31, java.util.Map<java.lang.String, ? extends java.lang.Object> r32) {
                /*
                    Method dump skipped, instructions count: 561
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1511720pKh.LIZ(java.lang.String, java.util.Map, java.util.Map):void");
            }
        }));
    }
}
