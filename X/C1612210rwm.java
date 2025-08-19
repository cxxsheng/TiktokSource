package X;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* renamed from: X.0rwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612210rwm extends CommonTabHolder implements Observer<KVData> {
    public static final /* synthetic */ int k = 0;
    public long h;
    public C1613010ry4 i;
    public boolean j;

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIIJ() {
        LJIILL("cumulative_audience_cnt");
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIILJJIL() {
        super.LJIILJJIL();
        this.i = null;
        this.j = false;
        this.h = 0L;
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws NumberFormatException {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 687774237 && key.equals("data_anchor_total_user_count_str")) {
                String str = (String) kVData.getData();
                if (str == null) {
                    str = "";
                }
                LJIILLIIL(str);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:4|(1:19)(1:8)|9|(6:11|(0)(1:15)|16|62|20|(1:(6:50|(1:54)|55|(1:59)|60|61)(2:48|49))(2:39|40))(12:(0)|16|62|20|(1:37)|(1:42)|50|(2:52|54)(0)|55|(2:57|59)|60|61)|13|(0)|16|62|20|(0)|(0)|50|(0)(0)|55|(0)|60|61) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003c, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, "c.b.a.l.r.nav.use1.fli.bu.hol.pv", "renpv", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.android.logsdk.format.Spm.Companion.getClass();
        r1 = X.C1614140rzt.LIZ("a100.c100.d100");
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        if (r8 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        r0 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0059, code lost:
    
        r1.anchorId(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005c, code lost:
    
        if (r8 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0064, code lost:
    
        r0 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
    
        r1.roomId(r0);
        r1.aliasAppend("render_pv_failed");
        r0 = r9.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006f, code lost:
    
        if (r0 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0071, code lost:
    
        r0 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0072, code lost:
    
        r1.reason(r0);
        r1.result(-1);
        r1.e();
        X.C1614210s00.LIZIZ(r1, "PVHolder");
        r1 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c3  */
    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(X.C1613010ry4 r12) throws java.lang.NumberFormatException {
        /*
            r11 = this;
            r11.i = r12
            boolean r0 = r11.j
            if (r0 != 0) goto L8a
            r2 = 1
            r11.j = r2
            if (r12 == 0) goto L30
            boolean r0 = r12.LIZJ
            if (r0 != r2) goto L30
            r0 = 1
        L10:
            java.lang.String r1 = "data_anchor_total_user_count_str"
            if (r0 == 0) goto L2d
            int r0 = r12.LIZLLL
            if (r0 == r2) goto L1c
        L18:
            boolean r0 = r12.LIZJ
            if (r0 != 0) goto L21
        L1c:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r11.b
            r0.observe(r1, r11)
        L21:
            java.lang.String r4 = "PVHolder"
            java.lang.String r5 = "render_pv_failed"
            java.lang.String r10 = "a100.c100.d100"
            java.lang.String r3 = ""
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r8 = r11.a
            r2 = -1
            goto L32
        L2d:
            if (r12 == 0) goto L21
            goto L18
        L30:
            r0 = 0
            goto L10
        L32:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r11.b     // Catch: java.lang.Exception -> L3b
            java.lang.Object r1 = r0.get(r1, r3)     // Catch: java.lang.Exception -> L3b
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L3b
            goto L7f
        L3b:
            r9 = move-exception
            java.lang.String r7 = "java/lang/Exception"
            java.lang.String r6 = "1"
            java.lang.String r1 = "c.b.a.l.r.nav.use1.fli.bu.hol.pv"
            java.lang.String r0 = "renpv"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r1, r0, r7, r6)
            X.0rzt r0 = com.bytedance.android.logsdk.format.Spm.Companion
            r0.getClass()
            com.bytedance.android.logsdk.format.Spm r1 = X.C1614140rzt.LIZ(r10)
            if (r8 == 0) goto L58
            java.lang.String r0 = r8.getOwnerUserIdString()
            if (r0 != 0) goto L59
        L58:
            r0 = r3
        L59:
            r1.anchorId(r0)
            if (r8 == 0) goto L64
            java.lang.String r0 = r8.getIdStr()
            if (r0 != 0) goto L65
        L64:
            r0 = r3
        L65:
            r1.roomId(r0)
            r1.aliasAppend(r5)
            java.lang.String r0 = r9.getMessage()
            if (r0 != 0) goto L72
            r0 = r3
        L72:
            r1.reason(r0)
            r1.result(r2)
            r1.e()
            X.C1614210s00.LIZIZ(r1, r4)
            r1 = r3
        L7f:
            if (r1 == 0) goto L8b
            int r0 = r1.length()
            if (r0 <= 0) goto L8b
            r11.LJIILLIIL(r1)
        L8a:
            return
        L8b:
            if (r8 == 0) goto La3
            com.bytedance.android.livesdkapi.depend.model.live.IRoomStats r0 = r8.getStats()
            if (r0 == 0) goto La3
            java.lang.String r1 = r0.getTotalUserStr()
            if (r1 == 0) goto La3
            int r0 = r1.length()
            if (r0 <= 0) goto La3
            r11.LJIILLIIL(r1)
            return
        La3:
            java.lang.String r0 = "0"
            r11.LJIILLIIL(r0)
            X.0rzt r0 = com.bytedance.android.logsdk.format.Spm.Companion
            r0.getClass()
            com.bytedance.android.logsdk.format.Spm r1 = X.C1614140rzt.LIZ(r10)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r11.a
            if (r0 == 0) goto Lbb
            java.lang.String r0 = r0.getOwnerUserIdString()
            if (r0 != 0) goto Lbc
        Lbb:
            r0 = r3
        Lbc:
            r1.anchorId(r0)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r11.a
            if (r0 == 0) goto Lca
            java.lang.String r0 = r0.getIdStr()
            if (r0 == 0) goto Lca
            r3 = r0
        Lca:
            r1.roomId(r3)
            r1.aliasAppend(r5)
            r1.result(r2)
            java.lang.String r0 = "room or datacenter is null"
            r1.reason(r0)
            r1.e()
            X.C1614210s00.LIZIZ(r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1612210rwm.LJIIIZ(X.0ry4):void");
    }

    public final void LJIILLIIL(String str) throws NumberFormatException {
        String ownerUserIdString;
        String idStr;
        boolean z;
        C1612200rwl c1612200rwlPZ;
        C1612200rwl c1612200rwlPZ2;
        C1612200rwl c1612200rwlPZ3;
        long j;
        String ownerUserIdString2;
        String idStr2;
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            Spm.Companion.getClass();
            Spm spmLIZ = C1614140rzt.LIZ("a100.c100.d100");
            IRoom iRoom = this.a;
            if (iRoom == null || (ownerUserIdString2 = iRoom.getOwnerUserIdString()) == null) {
                ownerUserIdString2 = "";
            }
            spmLIZ.anchorId(ownerUserIdString2);
            IRoom iRoom2 = this.a;
            if (iRoom2 != null && (idStr2 = iRoom2.getIdStr()) != null) {
                str2 = idStr2;
            }
            spmLIZ.roomId(str2);
            spmLIZ.aliasAppend("render_total_user_count_canceled");
            spmLIZ.result(-1);
            spmLIZ.reason("current total count string is empty");
            spmLIZ.e();
            C1614210s00.LIZIZ(spmLIZ, "PVHolder");
            return;
        }
        try {
            CharsKt.checkRadix(10);
            j = Long.parseLong(str, 10);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.fli.bu.hol.pv", "utotuscou", "java/lang/NumberFormatException", ProfileManager.VERSION);
            Spm.Companion.getClass();
            Spm spmLIZ2 = C1614140rzt.LIZ("a100.c100.d100");
            IRoom iRoom3 = this.a;
            if (iRoom3 == null || (ownerUserIdString = iRoom3.getOwnerUserIdString()) == null) {
                ownerUserIdString = "";
            }
            spmLIZ2.anchorId(ownerUserIdString);
            IRoom iRoom4 = this.a;
            if (iRoom4 == null || (idStr = iRoom4.getIdStr()) == null) {
                idStr = "";
            }
            spmLIZ2.roomId(idStr);
            spmLIZ2.aliasAppend("render_total_user_count_failed");
            spmLIZ2.result(-1);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            spmLIZ2.reason(message);
            spmLIZ2.w();
            C1614210s00.LIZIZ(spmLIZ2, "PVHolder");
        }
        if (this.h > j) {
            return;
        }
        this.h = j;
        C1613010ry4 c1613010ry4 = this.i;
        if (c1613010ry4 != null && c1613010ry4.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (c1613010ry4 != null && c1613010ry4.LIZLLL == 1) {
                InterfaceC1612580rxN interfaceC1612580rxNLIZ = C1612440rx9.LIZ();
                if (interfaceC1612580rxNLIZ != null && (c1612200rwlPZ3 = interfaceC1612580rxNLIZ.pZ()) != null) {
                    C1612200rwl.Zk1(c1612200rwlPZ3, str, null, 2);
                }
            } else {
                str = C1621630sBy.LJJIIJ(R.string.__res_0x7f11534d, "");
                InterfaceC1612580rxN interfaceC1612580rxNLIZ2 = C1612440rx9.LIZ();
                if (interfaceC1612580rxNLIZ2 != null && (c1612200rwlPZ2 = interfaceC1612580rxNLIZ2.pZ()) != null) {
                    C1612200rwl.Zk1(c1612200rwlPZ2, null, str, 1);
                }
            }
        } else {
            str = C1621630sBy.LJJIIJ(R.string.__res_0x7f11534d, str);
            InterfaceC1612580rxN interfaceC1612580rxNLIZ3 = C1612440rx9.LIZ();
            if (interfaceC1612580rxNLIZ3 != null && (c1612200rwlPZ = interfaceC1612580rxNLIZ3.pZ()) != null) {
                C1612200rwl.Zk1(c1612200rwlPZ, null, str, 1);
            }
        }
        C1613840rzP.LJ(this, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1612210rwm(DataCenter dataCenter, View itemView, IRoom iRoom) {
        super(dataCenter, itemView, iRoom);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
