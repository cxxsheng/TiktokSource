package X;

import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfoKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Bxd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309300Bxd {
    public static C300510BjS LIZLLL() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C300510BjS.class);
        if (c1627510sLSLJFF instanceof C300510BjS) {
            return (C300510BjS) c1627510sLSLJFF;
        }
        return null;
    }

    public static int LJ() {
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk1;
        EnlargeGuestInfo value;
        C300510BjS c300510BjSLIZLLL = LIZLLL();
        if (c300510BjSLIZLLL != null && (interfaceC1162204ZtZk1 = c300510BjSLIZLLL.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null) {
            return value.getEnlargeGuestType();
        }
        return EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Unkown.ordinal();
    }

    public static List LJFF() {
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk1;
        EnlargeGuestInfo value;
        List<String> enlargedUserIdList;
        C300510BjS c300510BjSLIZLLL = LIZLLL();
        if (c300510BjSLIZLLL == null || (interfaceC1162204ZtZk1 = c300510BjSLIZLLL.Zk1()) == null || (value = interfaceC1162204ZtZk1.getValue()) == null || (enlargedUserIdList = EnlargeGuestInfoKt.getEnlargedUserIdList(value)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return enlargedUserIdList;
    }

    public final boolean LIZJ() {
        C300510BjS c300510BjSLIZLLL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        if (!((Boolean) C0Q6W.N2.getValue(null, C0Q6W.LIZ[427])).booleanValue() || !LIZ("") || (c300510BjSLIZLLL = LIZLLL()) == null || (interfaceC1162204ZtAl1 = c300510BjSLIZLLL.al1()) == null || !interfaceC1162204ZtAl1.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ba, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r3, "2") != false) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r7) {
        /*
            java.lang.String r0 = "fromSource"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.properties.ReadOnlyProperty r2 = X.C0Q6W.M2
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C0Q6W.LIZ
            r0 = 426(0x1aa, float:5.97E-43)
            r0 = r1[r0]
            r3 = 0
            java.lang.Object r0 = r2.getValue(r3, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r6 = 0
            if (r0 != 0) goto L1c
            return r6
        L1c:
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.06eo r0 = r0.getLiveMode()
            if (r0 == 0) goto L43
            java.lang.Object r1 = r0.getValue()
        L2a:
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L41
            java.lang.Object r4 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r4 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r4
        L3a:
            boolean r0 = X.C311630C3i.LIZJ()
            if (r0 == 0) goto L45
            return r6
        L41:
            r4 = r3
            goto L3a
        L43:
            r1 = r3
            goto L2a
        L45:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO
            r2 = 1
            java.lang.String r5 = "1"
            if (r1 == r0) goto L50
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.THIRD_PARTY
            if (r1 != r0) goto L61
        L50:
            if (r4 == 0) goto L5f
            java.lang.String r0 = "double_enlarge_enable"
            java.lang.String r0 = r4.getAnchorAbValue(r0)
        L58:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L61
            return r2
        L5f:
            r0 = r3
            goto L58
        L61:
            X.0PCs r0 = X.C0PN5.G
            r0.getClass()
            X.0PN5 r0 = X.C645310PCs.LIZ()
            if (r0 == 0) goto L9c
            X.06ep r0 = r0.el1()
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r0.getValue()
            X.0Q26 r0 = (X.C0Q26) r0
            if (r0 == 0) goto L9c
            boolean r0 = r0.Y6()
            if (r0 != r2) goto L9c
            X.0PN5 r0 = X.C645310PCs.LIZ()
            if (r0 == 0) goto L9b
            X.06ep r0 = r0.el1()
            if (r0 == 0) goto L9b
            java.lang.Object r0 = r0.getValue()
            X.0Q26 r0 = (X.C0Q26) r0
            if (r0 == 0) goto L9b
            boolean r0 = r0.m0()
            if (r0 != r2) goto L9b
            r6 = 1
        L9b:
            return r6
        L9c:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.AUDIO
            if (r1 != r0) goto Ld6
            java.lang.String r1 = "audio_double_enlarge_enable"
            if (r4 == 0) goto Ld3
            java.lang.String r0 = r4.getAnchorAbValue(r1)
        La8:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 != 0) goto Lbc
            if (r4 == 0) goto Lb4
            java.lang.String r3 = r4.getAnchorAbValue(r1)
        Lb4:
            java.lang.String r0 = "2"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto Ld6
        Lbc:
            java.lang.Integer r0 = X.C309430Bxq.LJI()
            if (r0 == 0) goto Ld5
            int r1 = r0.intValue()
            r0 = 30
            if (r1 != r0) goto Ld5
            java.lang.String r0 = "AudioTalkSettingFragment"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 != 0) goto Ld5
            return r6
        Ld3:
            r0 = r3
            goto La8
        Ld5:
            return r2
        Ld6:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C309300Bxd.LIZ(java.lang.String):boolean");
    }
}
