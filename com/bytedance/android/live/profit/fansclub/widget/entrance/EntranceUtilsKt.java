package com.bytedance.android.live.profit.fansclub.widget.entrance;

import X.C1621630sBy;
import X.C1635900sYz;
import X.C1637050saq;
import X.C17YK;
import X.C21085117Wk;
import X.InterfaceC1162204Zt;
import X.InterfaceC1614080rzn;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class EntranceUtilsKt {
    public static final C17YK LIZ() {
        long j;
        String strLJJIII;
        InterfaceC1162204Zt<C21085117Wk> participateIncentive;
        C21085117Wk value;
        InterfaceC1162204Zt<C21085117Wk> participateIncentive2;
        C21085117Wk value2;
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a122);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        Object[] objArr = new Object[2];
        InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
        if (interfaceC1614080rznLIZJ != null && (participateIncentive2 = interfaceC1614080rznLIZJ.getParticipateIncentive()) != null && (value2 = participateIncentive2.getValue()) != null) {
            j = value2.LIZ;
        } else {
            j = 0;
        }
        objArr[0] = Long.valueOf(j);
        InterfaceC1614080rzn interfaceC1614080rznLIZJ2 = C1635900sYz.LIZJ();
        if (interfaceC1614080rznLIZJ2 == null || (participateIncentive = interfaceC1614080rznLIZJ2.getParticipateIncentive()) == null || (value = participateIncentive.getValue()) == null || (strLJJIII = value.LIZIZ) == null) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119945);
        }
        objArr[1] = strLJJIII;
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a121, objArr);
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        return new C17YK(new C1637050saq(strLJJIII2, strLJJIIJ));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(X.InterfaceC1605870rmY r13) {
        /*
            java.lang.String r0 = "inst"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource r8 = X.C21068617Qb.LIZ()
            if (r8 != 0) goto Lc
            return
        Lc:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r8.getRoom()
            boolean r0 = X.C1647210srE.LIZLLL(r0)
            if (r0 == 0) goto L89
            kotlin.properties.ReadOnlyProperty r2 = X.C17SV.LJIILLIIL
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C17SV.LIZ
            r0 = 14
            r0 = r1[r0]
            r7 = 0
            java.lang.Object r0 = r2.getValue(r7, r0)
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            r6 = 1
            if (r0 == 0) goto L89
            X.17X1 r0 = r8.LJFF()
            if (r0 == 0) goto L89
            boolean r0 = r0.LJFF
            if (r0 != r6) goto L89
            X.17PT r0 = r8.LJIIIZ()
            java.lang.String r5 = r0.getCurrentUserId()
            com.bytedance.tools.kcp.spongepreference.runtime.Preference r4 = X.C17HW.LJ
            kotlin.reflect.KProperty<java.lang.Object>[] r3 = X.C17HW.LIZ
            r2 = 3
            r0 = r3[r2]
            java.lang.Object r1 = r4.getValue(r7, r0)
            java.util.List r1 = (java.util.List) r1
            boolean r0 = r1.contains(r5)
            if (r0 != 0) goto L7b
            r1.add(r5)
            r0 = r3[r2]
            r4.setValue(r7, r0, r1)
        L59:
            com.bytedance.android.live.profit.fansclub.FansClubEntranceParams$Page r5 = com.bytedance.android.live.profit.fansclub.FansClubEntranceParams.Page.FansGroup
        L5b:
            com.bytedance.android.live.profit.fansclub.FansClubEntranceParams r4 = new com.bytedance.android.live.profit.fansclub.FansClubEntranceParams
            boolean r6 = r8.LJJIFFI()
            java.lang.String r7 = "fans_club_button"
            java.lang.String r8 = "top"
            com.bytedance.android.live.profit.fansclub.FansClubEntranceParams$Entrance r9 = com.bytedance.android.live.profit.fansclub.FansClubEntranceParams.Entrance.UserInfoFansClubWidget
            r10 = 0
            r11 = 0
            r12 = 208(0xd0, float:2.91E-43)
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            r1 = 0
            kotlin.jvm.internal.ALambdaS568S0200000_43 r3 = new kotlin.jvm.internal.ALambdaS568S0200000_43
            r0 = 10
            r3.<init>(r13, r4, r0)
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIZILJ(r1, r10, r10, r3)
            return
        L7b:
            X.17X1 r0 = r8.LJFF()
            if (r0 == 0) goto L59
            X.17Wy r0 = r0.LJI
            if (r0 == 0) goto L59
            boolean r0 = r0.LIZIZ
            if (r0 != r6) goto L59
        L89:
            boolean r0 = X.C17SV.LIZ()
            if (r0 == 0) goto L92
            com.bytedance.android.live.profit.fansclub.FansClubEntranceParams$Page r5 = com.bytedance.android.live.profit.fansclub.FansClubEntranceParams.Page.FansClub
            goto L5b
        L92:
            com.bytedance.android.live.profit.fansclub.FansClubEntranceParams$Page r5 = com.bytedance.android.live.profit.fansclub.FansClubEntranceParams.Page.Default
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.fansclub.widget.entrance.EntranceUtilsKt.LIZIZ(X.0rmY):void");
    }
}
