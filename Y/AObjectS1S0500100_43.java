package Y;

import X.C20867316eS;
import X.C20899316jc;
import X.C20899416jd;
import X.C20916116mK;
import X.C20924616nh;
import X.C20926516o0;
import X.C20926616o1;
import X.C20929116oQ;
import X.C21000716zy;
import X.C21166817lf;
import X.C21198317qk;
import X.InterfaceC20901816k1;
import X.InterfaceC20908616l7;
import X.InterfaceC20929416oT;
import X.InterfaceC21185817oj;
import android.content.Context;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.livesdk.link.model.IBattleInviteResult;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes39.dex */
public class AObjectS1S0500100_43 implements Function1 {
    public final int $t;
    public long j5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$2(AObjectS1S0500100_43 aObjectS1S0500100_43, Object obj) {
        C21166817lf c21166817lf = (C21166817lf) aObjectS1S0500100_43.l0;
        Context context = (Context) aObjectS1S0500100_43.l1;
        ExchangeType exchangeType = (ExchangeType) aObjectS1S0500100_43.l2;
        IImageModel iImageModel = (IImageModel) aObjectS1S0500100_43.l3;
        long j = aObjectS1S0500100_43.j5;
        InterfaceC21185817oj interfaceC21185817oj = (InterfaceC21185817oj) aObjectS1S0500100_43.l4;
        Boolean bool = (Boolean) obj;
        Intrinsics.checkNotNull(bool);
        c21166817lf.LIZJ(context, exchangeType, iImageModel, j, bool.booleanValue(), MapsKt__MapsKt.emptyMap(), interfaceC21185817oj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS1S0500100_43 aObjectS1S0500100_43, Object obj) throws JSONException {
        InterfaceC20908616l7 interfaceC20908616l7Q;
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS1S0500100_43.l0;
        C20926616o1 battleInviteParams = (C20926616o1) aObjectS1S0500100_43.l1;
        C20916116mK c20916116mK = (C20916116mK) aObjectS1S0500100_43.l2;
        long j = aObjectS1S0500100_43.j5;
        InterfaceC20929416oT interfaceC20929416oT = (InterfaceC20929416oT) aObjectS1S0500100_43.l3;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS1S0500100_43.l4;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        pkAnchorLauncher.LJIIIIZZ = true;
        Disposable disposable = pkAnchorLauncher.LJIILIIL;
        if (disposable != null) {
            disposable.dispose();
        }
        pkAnchorLauncher.LJIIJ = false;
        pkAnchorLauncher.LJIILL.setValue(new C20929116oQ());
        pkAnchorLauncher.LJJI();
        C20899316jc c20899316jcLJIJI = pkAnchorLauncher.LJIJI();
        if (c20899316jcLJIJI != null) {
            c20899316jcLJIJI.LJ("linkmic/battle/invite/", new C20899416jd(0, c20916116mK.LIZ.getType(), 0, 0, null, 0, c20916116mK.LIZJ, null, null, null, null, 4029), C20867316eS.LIZ(j));
        }
        C20926516o0 c20926516o0LJIJ = pkAnchorLauncher.LJIJ();
        if (c20926516o0LJIJ != null) {
            long jLIZ = C20867316eS.LIZ(j);
            int iIntValue = pkAnchorLauncher.LIZ.invoke().intValue();
            Intrinsics.checkNotNullParameter(battleInviteParams, "battleInviteParams");
            HashMap<String, String> map = new HashMap<>();
            c20926516o0LJIJ.LIZIZ(map);
            C20926516o0.LIZ(map, battleInviteParams);
            C20924616nh c20924616nhLIZJ = c20926516o0LJIJ.LIZJ();
            if (c20924616nhLIZJ != null) {
                C20924616nh.LJIJ(c20924616nhLIZJ, "linkmic/battle/invite", jLIZ, 0, iIntValue, map, 4);
            }
        }
        IBattleInviteResult iBattleInviteResult = (IBattleInviteResult) extraResponse.LIZJ;
        String toast = null;
        if (iBattleInviteResult != null) {
            toast = iBattleInviteResult.getToast();
        }
        C21198317qk.LIZIZ(toast, 0);
        InterfaceC20901816k1 interfaceC20901816k1 = pkAnchorLauncher.LJFF;
        if (interfaceC20901816k1 != null && (interfaceC20908616l7Q = interfaceC20901816k1.Q()) != null) {
            interfaceC20908616l7Q.OF(true);
        }
        if (interfaceC20929416oT != null) {
            interfaceC20929416oT.LIZ(battleInviteParams);
        }
        if (C21000716zy.LIZ.LIZLLL()) {
            pkAnchorLauncher.LJIL(((IBattleInviteResult) extraResponse.LIZJ).getEventTrackingInfo(), "livesdk_connection_invite", (Map) objectRef.element);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$1(Y.AObjectS1S0500100_43 r26, java.lang.Object r27) throws org.json.JSONException {
        /*
            r3 = r26
            r4 = r27
            java.lang.Object r0 = r3.l0
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher r0 = (com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher) r0
            java.lang.Object r8 = r3.l1
            X.16mK r8 = (X.C20916116mK) r8
            long r5 = r3.j5
            java.lang.Object r1 = r3.l2
            X.16o1 r1 = (X.C20926616o1) r1
            java.lang.Object r2 = r3.l3
            X.16oT r2 = (X.InterfaceC20929416oT) r2
            java.lang.Object r3 = r3.l4
            kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref.ObjectRef) r3
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            io.reactivex.disposables.Disposable r7 = r0.LJIILIIL
            if (r7 == 0) goto L23
            r7.dispose()
        L23:
            r7 = 0
            r0.LJIIJ = r7
            androidx.lifecycle.MutableLiveData<X.16oP> r9 = r0.LJIILL
            X.16oR r7 = X.C20929216oR.LIZ
            r9.setValue(r7)
            X.16jc r22 = r0.LJIJI()
            if (r22 == 0) goto L5e
            java.lang.String r23 = "linkmic/battle/invite/"
            X.16jd r9 = new X.16jd
            r10 = 0
            com.bytedance.android.live.revlink.impl.mergepk.params.BattleInviteType r7 = r8.LIZ
            int r11 = r7.getType()
            r14 = 0
            int r7 = r8.LIZJ
            r21 = 4029(0xfbd, float:5.646E-42)
            r12 = r10
            r13 = r10
            r15 = r10
            r17 = r14
            r18 = r14
            r19 = r14
            r20 = r14
            r16 = r7
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            long r26 = X.C20867316eS.LIZ(r5)
            r24 = r9
            r25 = r4
            r22.LIZJ(r23, r24, r25, r26)
        L5e:
            X.16o0 r7 = r0.LJIJ()
            if (r7 == 0) goto Lbd
            long r9 = X.C20867316eS.LIZ(r5)
            kotlin.jvm.functions.Function0<java.lang.Integer> r5 = r0.LIZ
            java.lang.Object r5 = r5.invoke()
            java.lang.Number r5 = (java.lang.Number) r5
            int r12 = r5.intValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.String r5 = "battleInviteParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r5)
            java.lang.String r5 = "throwable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r7.LIZIZ(r5)
            X.C20926516o0.LIZ(r5, r1)
            X.16nh r6 = r7.LIZJ()
            if (r6 == 0) goto Lbd
            java.lang.String r7 = "linkmic/battle/invite"
            r11 = 0
            r14 = 8
            r4 = r4
            r13 = r5
            r8 = r4
            X.C20924616nh.LJIIZILJ(r6, r7, r8, r9, r11, r12, r13, r14)
        L9d:
            if (r2 == 0) goto La2
            r2.LIZIZ(r1)
        La2:
            X.C1635610sYW.LIZ(r4)
            X.C1442730nXQ.LIZLLL(r4)
            X.16zy r1 = X.C21000716zy.LIZ
            boolean r1 = r1.LIZLLL()
            if (r1 == 0) goto Lba
            T r3 = r3.element
            java.util.Map r3 = (java.util.Map) r3
            r2 = 0
            java.lang.String r1 = "livesdk_connection_invite"
            r0.LJIL(r2, r1, r3)
        Lba:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lbd:
            r4 = r4
            goto L9d
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS1S0500100_43.invoke$1(Y.AObjectS1S0500100_43, java.lang.Object):java.lang.Object");
    }

    public AObjectS1S0500100_43(C21166817lf c21166817lf, Context context, ExchangeType exchangeType, IImageModel iImageModel, long j, InterfaceC21185817oj interfaceC21185817oj, int i) {
        this.$t = i;
        this.l0 = c21166817lf;
        this.l1 = context;
        this.l2 = exchangeType;
        this.l3 = iImageModel;
        this.j5 = j;
        this.l4 = interfaceC21185817oj;
    }

    public AObjectS1S0500100_43(long j, InterfaceC20929416oT interfaceC20929416oT, C20926616o1 c20926616o1, C20916116mK c20916116mK, PkAnchorLauncher pkAnchorLauncher, Ref.ObjectRef objectRef, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = pkAnchorLauncher;
            this.l1 = c20916116mK;
            this.j5 = j;
            this.l2 = c20926616o1;
            this.l3 = interfaceC20929416oT;
            this.l4 = objectRef;
            return;
        }
        this.l0 = pkAnchorLauncher;
        this.l1 = c20926616o1;
        this.l2 = c20916116mK;
        this.j5 = j;
        this.l3 = interfaceC20929416oT;
        this.l4 = objectRef;
    }
}
