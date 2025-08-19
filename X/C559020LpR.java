package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LpR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559020LpR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJFF(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        C1866710yZG.LJFF("maya_driving_click", c1849320y7D.builder());
    }

    public static void LJI(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        C1866710yZG.LJFF("maya_driving_show", c1849320y7D.builder());
    }

    public static void LIZ(InterfaceC559030LpS interfaceC559030LpS, boolean z) {
        String str;
        if (z) {
            str = "group";
        } else {
            str = "private";
        }
        interfaceC559030LpS.LJJIFFI("chat_type", str);
    }

    public static void LIZIZ(InterfaceC559030LpS interfaceC559030LpS, String str) {
        long jLJ = C1754620veT.LJ(str);
        if (jLJ > 0) {
            interfaceC559030LpS.LJIJJLI(jLJ, "to_user_id");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        r6 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(com.bytedance.im.core.model.Message r8, com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent r9) {
        /*
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r7 = "4"
            if (r9 != 0) goto La
            return r7
        La:
            java.lang.String r4 = X.C0FQE.LIZ()
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent
            r6 = 0
            r3 = 1
            r5 = 0
            if (r0 == 0) goto L7d
            r0 = r9
            com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent) r0
            java.util.List r0 = r0.getLoraUserInfo()
            if (r0 == 0) goto L42
            java.util.Iterator r5 = r0.iterator()
        L22:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r2 = r5.next()
            r1 = r2
            com.ss.android.ugc.aweme.im.sdk.model.AiPortraitSlotDetailStruct r1 = (com.ss.android.ugc.aweme.im.sdk.model.AiPortraitSlotDetailStruct) r1
            java.lang.String r0 = r1.getUserId()
            if (r0 == 0) goto L22
            java.lang.String r0 = r1.getUserId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L22
            if (r2 == 0) goto L42
        L41:
            r6 = 1
        L42:
            java.lang.Integer r2 = r9.getMixPhotosStatus()
            if (r2 == 0) goto Lac
            int r0 = r2.intValue()
            if (r0 != 0) goto L5b
            com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper r0 = com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper.LIZ
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper.LJIILJJIL(r8)
            if (r0 != 0) goto L5a
            if (r6 == 0) goto La9
            java.lang.String r7 = "1"
        L5a:
            return r7
        L5b:
            int r0 = r2.intValue()
            if (r0 != r3) goto L64
            java.lang.String r7 = "2"
            return r7
        L64:
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L6e
            java.lang.String r7 = "3"
            return r7
        L6e:
            int r1 = r2.intValue()
            r0 = 4
            if (r1 == r0) goto L5a
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto Lac
            return r7
        L7d:
            java.util.List r0 = r9.getUserInfo()
            if (r0 == 0) goto L42
            java.util.Iterator r2 = r0.iterator()
        L87:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.im.sdk.chat.model.CollaboratePhotosUserInfo r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.CollaboratePhotosUserInfo) r0
            java.lang.Long r0 = r0.getUid()
            if (r0 == 0) goto La7
            java.lang.String r0 = r0.toString()
        L9e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L87
            if (r1 == 0) goto L42
            goto L41
        La7:
            r0 = r5
            goto L9e
        La9:
            java.lang.String r7 = "0"
            return r7
        Lac:
            java.lang.String r7 = ""
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C559020LpR.LIZJ(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.bytedance.im.core.model.Message r4, com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent r5, java.lang.String r6, java.lang.String r7, int r8, java.lang.String r9, java.lang.String r10) {
        /*
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "actionType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "clickType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.0LpS r2 = X.C1866710yZG.LIZLLL()
            X.0y7D r2 = (X.C1849320y7D) r2
            java.lang.String r0 = "enter_from"
            r2.LJJIFFI(r0, r6)
            boolean r0 = X.C1748690vUu.LIZ(r7)
            if (r0 == 0) goto L34
            java.lang.String r0 = "enter_method"
            r2.LJJIFFI(r0, r7)
        L34:
            java.lang.String r0 = "from_panel"
            r2.LJIL(r8, r0)
            boolean r1 = r4.isSelf()
            java.lang.String r0 = "is_initiate"
            r2.LJIL(r1, r0)
            java.lang.Integer r3 = r5.getMixPhotosStatus()
            r1 = 1
            if (r3 == 0) goto Lc0
            int r0 = r3.intValue()
            if (r0 != 0) goto La3
            java.lang.Integer r0 = r5.getPlayProgressNumerator()
            if (r0 == 0) goto La0
            java.lang.Integer r0 = r5.getPlayProgressNumerator()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.intValue()
            if (r0 <= r1) goto La0
            java.lang.String r1 = "ready"
        L64:
            java.lang.String r0 = "progress"
            r2.LJJIFFI(r0, r1)
            boolean r0 = X.C20456814uR.LIZIZ(r4)
            LIZ(r2, r0)
            java.lang.String r0 = r4.getConversationId()
            LIZIZ(r2, r0)
            java.lang.String r1 = "conversation_id"
            java.lang.String r0 = r4.getConversationId()
            r2.LJJIFFI(r1, r0)
            boolean r0 = X.C1748690vUu.LIZ(r9)
            if (r0 == 0) goto L8b
            java.lang.String r0 = "action_type"
            r2.LJJIFFI(r0, r9)
        L8b:
            boolean r0 = X.C1748690vUu.LIZ(r10)
            if (r0 == 0) goto L96
            java.lang.String r0 = "click_type"
            r2.LJJIFFI(r0, r10)
        L96:
            java.lang.String r1 = "chat_group_photo_detail_panel"
            java.util.Map r0 = r2.builder()
            X.C1866710yZG.LJFF(r1, r0)
            return
        La0:
            java.lang.String r1 = "primary"
            goto L64
        La3:
            int r0 = r3.intValue()
            if (r0 != r1) goto Lac
            java.lang.String r1 = "generating"
            goto L64
        Lac:
            int r1 = r3.intValue()
            r0 = 2
            if (r1 != r0) goto Lb6
            java.lang.String r1 = "failed"
            goto L64
        Lb6:
            int r1 = r3.intValue()
            r0 = 3
            if (r1 != r0) goto Lc0
            java.lang.String r1 = "done"
            goto L64
        Lc0:
            java.lang.String r1 = ""
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C559020LpR.LIZLLL(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(java.lang.String r3, boolean r4, boolean r5, int r6, int r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            java.lang.String r0 = "actionType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "clickType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            X.0LpS r2 = X.C1866710yZG.LIZLLL()
            X.0y7D r2 = (X.C1849320y7D) r2
            java.lang.String r0 = "enter_from"
            r2.LJJIFFI(r0, r8)
            boolean r0 = X.C1748690vUu.LIZ(r9)
            if (r0 == 0) goto L20
            java.lang.String r0 = "enter_method"
            r2.LJJIFFI(r0, r9)
        L20:
            java.lang.String r1 = "from_panel"
            r0 = 0
            r2.LJIL(r0, r1)
            java.lang.String r0 = "is_initiate"
            r2.LJIL(r5, r0)
            r0 = 1
            if (r7 == 0) goto L75
            if (r7 == r0) goto L72
            r0 = 2
            if (r7 == r0) goto L6f
            r0 = 3
            if (r7 == r0) goto L6c
            r0 = 100
            if (r7 == r0) goto L7a
            java.lang.String r1 = ""
        L3c:
            java.lang.String r0 = "progress"
            r2.LJJIFFI(r0, r1)
            LIZ(r2, r4)
            LIZIZ(r2, r3)
            java.lang.String r0 = "conversation_id"
            r2.LJJIFFI(r0, r3)
            boolean r0 = X.C1748690vUu.LIZ(r10)
            if (r0 == 0) goto L57
            java.lang.String r0 = "action_type"
            r2.LJJIFFI(r0, r10)
        L57:
            boolean r0 = X.C1748690vUu.LIZ(r11)
            if (r0 == 0) goto L62
            java.lang.String r0 = "click_type"
            r2.LJJIFFI(r0, r11)
        L62:
            java.lang.String r1 = "chat_group_photo_detail_panel"
            java.util.Map r0 = r2.builder()
            X.C1866710yZG.LJFF(r1, r0)
            return
        L6c:
            java.lang.String r1 = "done"
            goto L3c
        L6f:
            java.lang.String r1 = "failed"
            goto L3c
        L72:
            java.lang.String r1 = "generating"
            goto L3c
        L75:
            if (r6 <= r0) goto L7a
            java.lang.String r1 = "ready"
            goto L3c
        L7a:
            java.lang.String r1 = "primary"
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C559020LpR.LJ(java.lang.String, boolean, boolean, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
