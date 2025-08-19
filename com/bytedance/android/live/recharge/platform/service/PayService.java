package com.bytedance.android.live.recharge.platform.service;

import X.AbstractC21156117jw;
import X.C07VH;
import X.C1427630n94;
import X.C1486800ogV;
import X.C15979067i;
import X.C21156817k3;
import X.C21160317kc;
import X.C21160917ki;
import X.C21163017l3;
import X.C21165317lQ;
import X.C21166217lZ;
import X.C21167817lp;
import X.C21167917lq;
import X.C21170817mJ;
import X.C21175617n5;
import X.C21179217nf;
import X.C658270Pl8;
import X.InterfaceC15980067j;
import X.InterfaceC1636450sZs;
import X.InterfaceC1642330sjM;
import X.InterfaceC20938116ps;
import X.InterfaceC21154717ji;
import X.InterfaceC21182717oE;
import X.InterfaceC21187917p4;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.recharge.platform.service.PayService;
import com.bytedance.android.live.revenue.model.extension.IMainUser;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.wallet.DetailChargeDeal;
import java.util.HashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes39.dex */
public final class PayService implements C07VH {
    public final C21160917ki a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PayProgress {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PayProgress[] $VALUES;
        public static final PayProgress QUERY_ORDER;
        public static final PayProgress SHOW_CASHIER;
        public static final PayProgress START;
        public static final PayProgress UNKNOWN;
        public final int value;

        public static EnumEntries<PayProgress> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static PayProgress[] values() {
            return (PayProgress[]) $VALUES.clone();
        }

        static {
            PayProgress payProgress = new PayProgress("UNKNOWN", 0, -1);
            UNKNOWN = payProgress;
            PayProgress payProgress2 = new PayProgress("START", 1, 0);
            START = payProgress2;
            PayProgress payProgress3 = new PayProgress("SHOW_CASHIER", 2, 2);
            SHOW_CASHIER = payProgress3;
            PayProgress payProgress4 = new PayProgress("QUERY_ORDER", 3, 1);
            QUERY_ORDER = payProgress4;
            PayProgress[] payProgressArr = {payProgress, payProgress2, payProgress3, payProgress4};
            $VALUES = payProgressArr;
            $ENTRIES = EnumEntriesKt.enumEntries(payProgressArr);
        }

        public static PayProgress valueOf(String str) {
            return (PayProgress) Enum.valueOf(PayProgress.class, str);
        }

        public PayProgress(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public PayService(C21160917ki env) {
        Intrinsics.checkNotNullParameter(env, "env");
        this.a = env;
    }

    public static C21170817mJ LIZIZ(C21179217nf c21179217nf) {
        long j = c21179217nf.LIZ;
        long j2 = c21179217nf.LIZIZ;
        String str = c21179217nf.LIZJ;
        if (str == null) {
            str = "";
        }
        String str2 = c21179217nf.LIZLLL;
        if (str2 == null) {
            str2 = "";
        }
        HashMap<String, String> map = c21179217nf.LJFF;
        if (map == null) {
            map = new HashMap<>();
        }
        String str3 = c21179217nf.LJ;
        if (str3 == null) {
            str3 = "";
        }
        return new C21170817mJ(j, j2, str, str2, str3, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v72, types: [X.17mP] */
    public final void LIZ(AbstractC21156117jw deal, C21167817lp entranceParams, final C21175617n5 callback, int i) {
        long roomId;
        boolean z;
        boolean z2;
        Activity activity;
        IRoom room;
        IBaseUser owner;
        IMainUser iMainUser;
        IRoom room2;
        Intrinsics.checkNotNullParameter(deal, "deal");
        Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C21167917lq c21167917lq = new C21167917lq();
        c21167917lq.LJIILJJIL = deal.LIZIZ();
        c21167917lq.LJIILL = (int) deal.LJI();
        if ((deal instanceof C21165317lQ) || ((deal instanceof C21156817k3) && ((C21156817k3) deal).LJII)) {
            c21167917lq.LJIIJ = deal.LJI();
        }
        boolean z3 = false;
        c21167917lq.LJIIJJI = 0;
        this.a.getClass();
        C15979067i c15979067i = InterfaceC15980067j.LJJLIL;
        c15979067i.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        long id = 0;
        if (interfaceC1642330sjM != null && (room2 = interfaceC1642330sjM.getRoom()) != null) {
            roomId = room2.getRoomId();
        } else {
            roomId = 0;
        }
        c21167917lq.LIZ = roomId;
        c21167917lq.LJIILLIIL = deal.LJIIIIZZ();
        c21167917lq.LIZJ = entranceParams.LIZ.LIZLLL();
        C21166217lZ c21166217lZ = entranceParams.LIZ;
        c21167917lq.LJIJ = (String) c21166217lZ.c.LIZ(c21166217lZ, C21166217lZ.i[1]);
        String strLIZ = entranceParams.LIZ.LIZ();
        if (strLIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        Context context = null;
        if (z) {
            c21167917lq.LJIIZILJ = strLIZ;
        }
        c21167917lq.LJ = deal.LIZJ().LIZIZ();
        c21167917lq.LJFF = entranceParams.LJFF;
        c21167917lq.LIZLLL = entranceParams.LIZJ;
        c21167917lq.LJII = entranceParams.LIZLLL;
        c21167917lq.LJIIL = new HashMap<>(entranceParams.LIZ);
        c21167917lq.LJIILIIL = entranceParams.LJIIIIZZ;
        InterfaceC20938116ps interfaceC20938116ps = (InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class);
        c21167917lq.LJIJI = interfaceC20938116ps.getLiveTypeForLog();
        c21167917lq.LJIJJ = interfaceC20938116ps.getFunctionTypeForLog();
        int i2 = entranceParams.LJI;
        if (i2 == -1) {
            i2 = 0;
        }
        c21167917lq.LJIIIZ = i2;
        c21167917lq.LJIIIIZZ = entranceParams.LJII;
        String strLIZLLL = entranceParams.LIZ.LIZLLL();
        if (TextUtils.equals("my_profile", strLIZLLL)) {
            c21167917lq.LJIIIZ = 1;
        } else if (TextUtils.equals("fire", strLIZLLL)) {
            c21167917lq.LJIIIZ = 7;
        } else if (TextUtils.equals("renqibao", strLIZLLL)) {
            c21167917lq.LJIIIZ = 16;
        } else if (TextUtils.equals("videopay", strLIZLLL)) {
            c21167917lq.LJIIIZ = 17;
        }
        if (C21160317kc.LJ(C21163017l3.LIZIZ()).LJJIIJZLJL()) {
            z2 = true;
        } else {
            z2 = false;
        }
        c21167917lq.LJIJJLI = z2;
        this.a.getClass();
        c15979067i.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM2 != null && (room = interfaceC1642330sjM2.getRoom()) != null && (owner = room.getOwner()) != null && (iMainUser = (IMainUser) owner.castToOrNull(IMainUser.class)) != null) {
            id = iMainUser.getId();
        }
        c21167917lq.LIZIZ = id;
        c21167917lq.LJIL = deal.LJFF();
        if (C1427630n94.LIZ() && IsNotNullOrEmptyKt.isNotNullOrEmpty(deal.LJFF())) {
            z3 = true;
        }
        c21167917lq.LJJ = z3;
        c21167917lq.LJJI = entranceParams.LIZIZ;
        c21167917lq.LJJIFFI = entranceParams.LJIIIZ.getValue();
        c21167917lq.LJJII = entranceParams.LJIIJ;
        c21167917lq.LJJIII = entranceParams.LJIIJJI;
        c21167917lq.LJI = i;
        DetailChargeDeal detailChargeDealLIZ = c21167917lq.LIZ();
        Intrinsics.checkNotNull(detailChargeDealLIZ);
        InterfaceC21154717ji interfaceC21154717jiLIZIZ = C21163017l3.LIZIZ();
        Intrinsics.checkNotNullParameter(interfaceC21154717jiLIZIZ, "<this>");
        InterfaceC21182717oE interfaceC21182717oE = (InterfaceC21182717oE) interfaceC21154717jiLIZIZ.LJIIIZ(Reflection.getOrCreateKotlinClass(InterfaceC21182717oE.class));
        C21160917ki c21160917ki = this.a;
        c21160917ki.getClass();
        c15979067i.getClass();
        InterfaceC1636450sZs interfaceC1636450sZs = (InterfaceC1636450sZs) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1636450sZs != null) {
            context = interfaceC1636450sZs.getContext();
        }
        if ((!(context instanceof Activity) || (activity = (Activity) context) == null) && (activity = c21160917ki.a.get()) == null) {
            "activity is null".toString();
            throw new IllegalStateException("activity is null");
        }
        interfaceC21182717oE.LJJLIIIJJIZ(activity, new InterfaceC21187917p4() { // from class: X.17mP
            @Override // X.InterfaceC21187917p4
            public final void LIZ(int i3) {
                PayService.PayProgress payProgress;
                InterfaceC21186117om interfaceC21186117om = callback;
                this.getClass();
                if (i3 != 1) {
                    if (i3 != 2) {
                        payProgress = PayService.PayProgress.UNKNOWN;
                    } else {
                        payProgress = PayService.PayProgress.SHOW_CASHIER;
                    }
                } else {
                    payProgress = PayService.PayProgress.QUERY_ORDER;
                }
                interfaceC21186117om.LIZ(payProgress);
            }

            /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
            @Override // X.InterfaceC21187917p4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(X.C21182417oB r9) {
                /*
                    r8 = this;
                    X.17om r4 = r1
                    com.bytedance.android.live.recharge.platform.service.PayService r0 = r2
                    r0.getClass()
                    java.lang.String r3 = r9.LIZIZ
                    java.lang.String r7 = ""
                    if (r3 != 0) goto Le
                    r3 = r7
                Le:
                    int r0 = r9.LIZ
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
                    r2 = 0
                    if (r5 == 0) goto L31
                    int r0 = r5.intValue()
                    r1 = 1
                    if (r0 != r1) goto L31
                    X.17mI r5 = new X.17mI
                    X.17nf r0 = r9.LJ
                    if (r0 == 0) goto L28
                    X.17mJ r2 = com.bytedance.android.live.recharge.platform.service.PayService.LIZIZ(r0)
                L28:
                    boolean r0 = r9.LIZLLL
                    r5.<init>(r1, r3, r2, r0)
                L2d:
                    r4.LIZIZ(r5)
                    return
                L31:
                    r6 = 0
                    if (r5 == 0) goto L73
                    int r0 = r5.intValue()
                    r1 = 2
                    if (r0 != r1) goto L49
                    X.17mI r5 = new X.17mI
                    X.17nf r0 = r9.LJ
                    if (r0 == 0) goto L45
                    X.17mJ r2 = com.bytedance.android.live.recharge.platform.service.PayService.LIZIZ(r0)
                L45:
                    r5.<init>(r1, r3, r2, r6)
                    goto L2d
                L49:
                    int r0 = r5.intValue()
                    r1 = 3
                    if (r0 != r1) goto L5e
                    X.17mI r5 = new X.17mI
                    X.17nf r0 = r9.LJ
                    if (r0 == 0) goto L5a
                    X.17mJ r2 = com.bytedance.android.live.recharge.platform.service.PayService.LIZIZ(r0)
                L5a:
                    r5.<init>(r1, r3, r2, r6)
                    goto L2d
                L5e:
                    int r0 = r5.intValue()
                    r1 = 6
                    if (r0 != r1) goto L73
                    X.17mI r5 = new X.17mI
                    X.17nf r0 = r9.LJ
                    if (r0 == 0) goto L6f
                    X.17mJ r2 = com.bytedance.android.live.recharge.platform.service.PayService.LIZIZ(r0)
                L6f:
                    r5.<init>(r1, r3, r2, r6)
                    goto L2d
                L73:
                    X.17mI r5 = new X.17mI
                    r0 = -1
                    r5.<init>(r0, r7, r2, r6)
                    goto L2d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21171417mP.LIZIZ(X.17oB):void");
            }
        }, detailChargeDealLIZ);
    }
}
