package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.16ZL, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ZL {
    public static final C16ZL LIZ = new C16ZL();

    public static void LIZIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "post_page");
        eventMapBuilderNewBuilder.appendParam("enter_from", "post_page");
        eventMapBuilderNewBuilder.appendParam("enter_method", "appoint_anchor_point");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.LiveAnchorUtils", "com.ss.android.ugc.aweme.live.LiveAnchorUtils", "mobLiveAnchorEvent", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(Context context, Long l, final AnchorPublishStruct anchorPublishStruct, final Function0 deleteAction) {
        ServiceManager serviceManager;
        ILiveOuterService iLiveOuterService;
        C20841816aL c20841816aLLLD;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deleteAction, "deleteAction");
        final Activity activityLIZJ = ActivityUtil.INSTANCE.LIZJ();
        if ((activityLIZJ instanceof FragmentActivity) && (serviceManager = ServiceManager.get()) != null && (iLiveOuterService = (ILiveOuterService) serviceManager.getService(ILiveOuterService.class)) != null && (c20841816aLLLD = iLiveOuterService.LLD()) != null) {
            c20841816aLLLD.LIZLLL((FragmentActivity) activityLIZJ, null, new InterfaceC20844216aj() { // from class: X.16ZN
                @Override // X.InterfaceC20844216aj
                public final void LIZ() {
                }

                @Override // X.InterfaceC20844216aj
                public final void LIZJ(Long l2) {
                }

                @Override // X.InterfaceC20844216aj
                public final void LIZIZ() {
                    deleteAction.invoke();
                }

                @Override // X.InterfaceC20844216aj
                public final void LIZLLL(Map<String, String> map) throws JSONException, NumberFormatException {
                    long j;
                    long jValueOf;
                    Intrinsics.checkNotNullParameter(map, "map");
                    String str = map.get("announce_time_in_ms");
                    if (str != null) {
                        j = Long.parseLong(str);
                    } else {
                        j = 0;
                    }
                    String str2 = map.get("full_date");
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    C1109520erz c1109520erz = new C1109520erz(j, str2);
                    IAnnouncementService.Companion.getClass();
                    String str4 = map.get("announcement_id");
                    if (str4 != null) {
                        str3 = str4;
                    }
                    AnchorPublishStruct anchorPublishStruct2 = anchorPublishStruct;
                    if (anchorPublishStruct2 != null) {
                        C16ZL.LIZ.getClass();
                        String str5 = map.get("announcement_id");
                        if (str5 != null) {
                            jValueOf = Long.valueOf(Long.parseLong(str5));
                        } else {
                            jValueOf = 0L;
                        }
                        anchorPublishStruct2.LJIJI = jValueOf;
                    }
                    C16ZL c16zl = C16ZL.LIZ;
                    Activity activity = activityLIZJ;
                    AnchorPublishStruct anchorPublishStruct3 = anchorPublishStruct;
                    c16zl.getClass();
                    C16ZL.LIZ(activity, c1109520erz, anchorPublishStruct3, true, str3);
                    C16ZL.LIZIZ("livesdk_live_announce_editor_submit");
                }
            }, l, 10, null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r13, X.C1109520erz r14, com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct r15, boolean r16, java.lang.String r17) throws org.json.JSONException {
        /*
            r11 = 0
            r10 = r17
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Exception -> L24
            r7.<init>()     // Catch: java.lang.Exception -> L24
            java.lang.String r6 = "content"
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Exception -> L24
            r5.<init>()     // Catch: java.lang.Exception -> L24
            java.lang.String r4 = "live_start_time"
            long r0 = r14.LIZJ     // Catch: java.lang.Exception -> L24
            r2 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r2     // Catch: java.lang.Exception -> L24
            long r0 = r0 / r2
            r5.put(r4, r0)     // Catch: java.lang.Exception -> L24
            java.lang.String r0 = "appointment_id"
            r5.put(r0, r10)     // Catch: java.lang.Exception -> L26
            org.json.JSONObject r4 = r7.put(r6, r5)     // Catch: java.lang.Exception -> L26
            goto L33
        L24:
            r4 = move-exception
            goto L27
        L26:
            r4 = move-exception
        L27:
            java.lang.String r3 = "c.s.a.u.aw.l.liv629"
            java.lang.String r2 = "alivrevance"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r4 = r11
        L33:
            r2 = 1
            kotlin.Pair[] r3 = new kotlin.Pair[r2]
            long r0 = r14.LIZJ
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "live_reserve_time"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 0
            r3[r0] = r1
            java.util.HashMap r12 = kotlin.collections.MapsKt.hashMapOf(r3)
            if (r15 == 0) goto L5c
            java.lang.Long r0 = r15.LJIJI
            if (r0 == 0) goto L5c
            if (r15 == 0) goto Lb1
            java.lang.Long r0 = r15.LJIJI
        L53:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "announcement_id"
            r12.put(r0, r1)
        L5c:
            X.16YH r0 = new X.16YH
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType r1 = com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType.LIVE_RESERVATION
            int r5 = r1.getTYPE()
            if (r4 == 0) goto L6c
            java.lang.String r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r4)
            if (r6 != 0) goto L6e
        L6c:
            java.lang.String r6 = ""
        L6e:
            if (r16 == 0) goto L99
            java.lang.String r7 = r14.LIZLLL
        L72:
            r1 = 2131841850(0x7f11533a, float:1.931702E38)
            java.lang.String r8 = r13.getString(r1)
            if (r15 == 0) goto L7f
            com.ss.android.ugc.aweme.base.model.UrlModel r11 = r15.LJI()
        L7f:
            com.ss.android.ugc.aweme.services.publish.AnchorTransData r3 = new com.ss.android.ugc.aweme.services.publish.AnchorTransData
            java.lang.String r4 = "user_click"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r0.<init>(r3)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            X.16X7 r0 = new X.16X7
            r0.<init>()
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            return
        L99:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = r14.LIZ
            r3.append(r1)
            r1 = 32
            r3.append(r1)
            java.lang.String r1 = r14.LIZIZ
            r3.append(r1)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            goto L72
        Lb1:
            r0 = r11
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16ZL.LIZ(android.content.Context, X.0erz, com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct, boolean, java.lang.String):void");
    }
}
