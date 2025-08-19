package X;

import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06UT, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06UT {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (LIZIZ() && C06UU.LIZ.getValue().getDelayInitRevenue()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        C06UU c06uu = C06UU.LIZ;
        if (c06uu.getValue().LIZ() && c06uu.getValue().LIZIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        MiddlewareRoomContext middlewareRoomContextLIZIZ = C313670CBe.LIZIZ();
        if (middlewareRoomContextLIZIZ != null && (room = middlewareRoomContextLIZIZ.getRoom()) != null && (value = room.getValue()) != null) {
            if (value.isLiveTypeAudio() && value.linkMap.isEmpty()) {
                return true;
            }
            Map<String, Long> linkMap = value.linkMap;
            Intrinsics.checkNotNullExpressionValue(linkMap, "linkMap");
            if ((!linkMap.isEmpty()) && value.linkerDetail != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ() {
        /*
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r0 = X.C313670CBe.LIZIZ()
            if (r0 == 0) goto L15
            X.04Zt r0 = r0.zn1()
            if (r0 == 0) goto L15
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.booleanValue()
        L15:
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r0 = X.C313670CBe.LIZIZ()
            r3 = 1
            if (r0 == 0) goto La8
            X.04Zt r0 = r0.LJJJJZI()
            if (r0 == 0) goto La8
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
        L2c:
            X.06UU r5 = X.C06UU.LIZ
            java.lang.Object r0 = r5.getValue()
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.FirstScreenOptConfig r0 = (com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.FirstScreenOptConfig) r0
            boolean r0 = r0.LJ()
            r4 = 0
            if (r0 == 0) goto L7e
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r0 = X.C313670CBe.LIZIZ()
            if (r0 == 0) goto L91
            X.04Zy r0 = r0.Il1()
            if (r0 == 0) goto L91
            java.lang.Object r0 = r0.getValue()
            X.078C r0 = (X.C078C) r0
            if (r0 == 0) goto L91
            boolean r0 = r0.ic()
            if (r0 != r3) goto L91
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r0 = X.C313670CBe.LIZIZ()
            java.lang.String r2 = "click"
            if (r0 == 0) goto L74
            X.06ep r0 = r0.zl1()
            if (r0 == 0) goto L74
            java.lang.Object r1 = r0.getValue()
            com.bytedance.ies.sdk.widgets.DataCenter r1 = (com.bytedance.ies.sdk.widgets.DataCenter) r1
            if (r1 == 0) goto L74
            java.lang.String r0 = "data_live_enter_type_correct"
            java.lang.Object r0 = r1.get(r0, r2)
            if (r0 == 0) goto L74
            r2 = r0
        L74:
            java.lang.String r0 = "draw"
            boolean r0 = r0.equals(r2)
        L7a:
            r0 = r0 ^ 1
            if (r0 != 0) goto L90
        L7e:
            java.lang.Object r0 = r5.getValue()
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.FirstScreenOptConfig r0 = (com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.FirstScreenOptConfig) r0
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto Laa
            boolean r0 = LIZLLL()
            if (r0 == 0) goto Laa
        L90:
            return r4
        L91:
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r0 = X.C313670CBe.LIZIZ()
            if (r0 == 0) goto L90
            X.04Zt r0 = r0.zn1()
            if (r0 == 0) goto L90
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L7a
        La8:
            r6 = 1
            goto L2c
        Laa:
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r0 = X.C313670CBe.LIZIZ()
            if (r0 == 0) goto Lf7
            X.06eo r0 = r0.isAnchor()
            if (r0 == 0) goto Lf7
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r2 = r0.booleanValue()
        Lc0:
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r1 = X.C313670CBe.LIZIZ()
            if (r1 == 0) goto Lf9
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r1.pn1()
            boolean r0 = r0.isMergeVSRoom()
            if (r0 != 0) goto Lf9
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r1.pn1()
            boolean r0 = r0.isMediaRoom()
            if (r0 != 0) goto Lf9
            if (r2 != 0) goto Lf9
            if (r6 == 0) goto Lf9
            java.lang.Object r0 = r5.getValue()
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.FirstScreenOptConfig r0 = (com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.FirstScreenOptConfig) r0
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto Lf9
            java.lang.Object r0 = r5.getValue()
            com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.FirstScreenOptConfig r0 = (com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.FirstScreenOptConfig) r0
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto Lf9
            return r3
        Lf7:
            r2 = 1
            goto Lc0
        Lf9:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C06UT.LIZIZ():boolean");
    }
}
