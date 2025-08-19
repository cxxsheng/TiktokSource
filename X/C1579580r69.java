package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.RoomChannelRtcExtInfo;

/* renamed from: X.0r69, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579580r69 {
    public static boolean LIZIZ(RoomChannelRtcExtInfo roomChannelRtcExtInfo) {
        if (!TextUtils.isEmpty(roomChannelRtcExtInfo.linkMicIdStr) && !TextUtils.isEmpty(roomChannelRtcExtInfo.rtcExtInfo) && !TextUtils.isEmpty(roomChannelRtcExtInfo.rtcStrategy)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b4  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel LIZ(X.C1579700r6L r43, long r44, boolean r46) {
        /*
            java.lang.String r0 = "channelInfo"
            r10 = r43
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            long r15 = r10.LIZIZ
            java.lang.String r9 = r10.LIZJ
            if (r9 != 0) goto Lf
            java.lang.String r9 = ""
        Lf:
            java.lang.String r8 = r10.LJFF
            r6 = 0
            if (r8 == 0) goto Lba
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            r0 = r0 ^ 1
            if (r0 == 0) goto Lba
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            long r0 = r10.LJIIIZ
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            long r3 = r5.longValue()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto Lb6
            long r21 = r5.longValue()
        L33:
            com.bytedance.android.livesdkapi.depend.model.live.roomchannel.RoomChannelRtcExtInfo r7 = r10.LJIIZILJ
            if (r7 == 0) goto Lb4
            java.lang.String r0 = com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel.D
            boolean r0 = LIZIZ(r7)
            if (r0 == 0) goto Lb4
        L3f:
            com.bytedance.android.livesdkapi.depend.model.live.roomchannel.RoomChannelRtcExtInfo r0 = r10.LJIIZILJ
            r25 = r0
            boolean r0 = r10.LIZLLL
            r20 = r0
            long r13 = r10.LJ
            java.util.List<com.bytedance.android.live.base.model.user.User> r6 = r10.LJI
            if (r6 != 0) goto L52
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L52:
            com.bytedance.android.live.base.model.user.User r5 = r10.LJIIIIZZ
            if (r5 != 0) goto L5b
            com.bytedance.android.live.base.model.user.User r5 = new com.bytedance.android.live.base.model.user.User
            r5.<init>()
        L5b:
            X.0ATI r4 = r10.LJIIL
            long r0 = r10.LJIIJ
            long r11 = r10.LJIIJJI
            r18 = 1
            int r2 = (r0 > r18 ? 1 : (r0 == r18 ? 0 : -1))
            if (r2 != 0) goto Lb1
            if (r4 == 0) goto Lb1
            long r2 = r4.LIZJ
            int r17 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r17 != 0) goto Lb1
            r42 = 1
        L71:
            java.lang.Boolean r3 = r10.LJIILJJIL
            java.lang.String r2 = "disableInvite"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            boolean r32 = r3.booleanValue()
            java.lang.Boolean r3 = r10.LJIILIIL
            java.lang.String r2 = "enableAnnouncement"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            boolean r43 = r3.booleanValue()
            X.0AQs r2 = r10.LJIILL
            java.lang.String r3 = r10.LJIILLIIL
            com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel r17 = new com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel
            r33 = r46
            r23 = r44
            r28 = r11
            r30 = r4
            r31 = r2
            r34 = r7
            r35 = r20
            r36 = r8
            r37 = r3
            r38 = r13
            r40 = r6
            r41 = r5
            r18 = r15
            r20 = r9
            r25 = r25
            r26 = r0
            r17.<init>(r18, r20, r21, r23, r25, r26, r28, r30, r31, r32, r33, r34, r35, r36, r37, r38, r40, r41, r42, r43)
            return r17
        Lb1:
            r42 = 0
            goto L71
        Lb4:
            r7 = r6
            goto L3f
        Lb6:
            r21 = 500(0x1f4, double:2.47E-321)
            goto L33
        Lba:
            java.lang.String r8 = com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel.D
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1579580r69.LIZ(X.0r6L, long, boolean):com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel");
    }
}
