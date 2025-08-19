package Y;

import X.AbstractC20956016sl;
import X.C1639270seQ;
import X.C1639510seo;
import X.C20956216sn;
import X.C20956916su;
import X.C20957516t0;
import X.C20957816t3;
import X.C20958516tA;
import X.C20958816tD;
import X.C20960016tP;
import X.C20960216tR;
import X.C20962016tj;
import X.C212572180p;
import X.C909860Zfx;
import X.C969720bEV;
import X.InterfaceC1162704Zy;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes39.dex */
public class AObjectS465S0200000_43 implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS465S0200000_43(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public AObjectS465S0200000_43(C20956916su c20956916su, C909860Zfx.a aVar, int i) {
        this.$t = i;
        switch (i) {
            case 0:
            case 4:
                this.l0 = aVar;
                this.l1 = c20956916su;
                break;
            case 1:
            case 2:
            case 3:
            default:
                this.l0 = c20956916su;
                this.l1 = aVar;
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$5(Y.AObjectS465S0200000_43 r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            java.lang.Object r2 = r3.l0
            X.16vs r2 = (X.AbstractC20975316vs) r2
            java.lang.Object r1 = r3.l1
            com.bytedance.android.live.revlink.link.core.layoutstatus.AnchorPositionSnapShot r1 = (com.bytedance.android.live.revlink.link.core.layoutstatus.AnchorPositionSnapShot) r1
            java.lang.String r0 = X.C20976016vz.LIZIZ(r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L3c
            java.lang.String r0 = X.C20976016vz.LIZIZ(r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L3a
            X.16vm r0 = r1.c
            java.lang.String r0 = r0.Y5()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L3c
            X.16vm r0 = r1.c
            java.lang.String r0 = r0.Y5()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto L3a
            r0 = 0
        L35:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L3a:
            r0 = 1
            goto L35
        L3c:
            r0 = -1
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS465S0200000_43.invoke$5(Y.AObjectS465S0200000_43, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static final Object invoke$6(AObjectS465S0200000_43 aObjectS465S0200000_43, Object jsData, Object obj) {
        InterfaceC1162704Zy<C969720bEV> interfaceC1162704ZyZk1;
        C212572180p c212572180p = (C212572180p) aObjectS465S0200000_43.l0;
        C969720bEV c969720bEV = (C969720bEV) aObjectS465S0200000_43.l1;
        Pair<String, String> consumingMessageInfo = (Pair) obj;
        Intrinsics.checkNotNullParameter(jsData, "jsData");
        Intrinsics.checkNotNullParameter(consumingMessageInfo, "consumingMessageInfo");
        C1639510seo c1639510seoRa1 = c212572180p.d.ra1();
        if (c1639510seoRa1 != null && (interfaceC1162704ZyZk1 = c1639510seoRa1.Zk1()) != null) {
            interfaceC1162704ZyZk1.setValue(c969720bEV);
        }
        c212572180p.c.sendJsEvent("H5_webcastNotification", jsData);
        c212572180p.i = consumingMessageInfo;
        c212572180p.LIZIZ(c212572180p.c);
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS465S0200000_43 aObjectS465S0200000_43, Object obj, Object obj2) {
        IRoom iRoom;
        IBaseUser owner;
        String strLIZ;
        C909860Zfx.a aVar = (C909860Zfx.a) aObjectS465S0200000_43.l0;
        C20956916su c20956916su = (C20956916su) aObjectS465S0200000_43.l1;
        AbstractC20956016sl on = (AbstractC20956016sl) obj;
        C20957516t0 it = (C20957516t0) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        long channelId = ((ILinkInviteResult) it.LIZLLL.castTo(ILinkInviteResult.class)).getChannelId();
        if (channelId != 0 && channelId == on.LIZ && !it.LIZJ.LIZ() && (iRoom = it.LIZJ.LJII) != null && (owner = iRoom.getOwner()) != null && (strLIZ = C1639270seQ.LIZ(owner)) != null) {
            c20956916su.LIZ.add(strLIZ);
        }
        C20960016tP c20960016tP = new C20960016tP(on);
        aVar.getClass();
        return C909860Zfx.a.LIZIZ(on, on, c20960016tP);
    }

    public static final Object invoke$1(AObjectS465S0200000_43 aObjectS465S0200000_43, Object obj, Object obj2) {
        C20956916su c20956916su = (C20956916su) aObjectS465S0200000_43.l0;
        C909860Zfx.a aVar = (C909860Zfx.a) aObjectS465S0200000_43.l1;
        AbstractC20956016sl on = (AbstractC20956016sl) obj;
        C20957816t3 it = (C20957816t3) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        C20962016tj c20962016tj = it.LIZLLL;
        if (c20962016tj != null) {
            ArrayList<String> arrayList = c20956916su.LIZ;
            TypeIntrinsics.asMutableCollection(arrayList).remove(c20962016tj.LIZLLL);
            if (c20956916su.LIZ.size() == 0) {
                C20956216sn c20956216sn = new C20956216sn(0);
                C20958516tA c20958516tA = new C20958516tA(c20956216sn, on);
                aVar.getClass();
                return C909860Zfx.a.LIZIZ(on, c20956216sn, c20958516tA);
            }
            C20960016tP c20960016tP = new C20960016tP(on);
            aVar.getClass();
            return C909860Zfx.a.LIZIZ(on, on, c20960016tP);
        }
        C20960016tP c20960016tP2 = new C20960016tP(on);
        aVar.getClass();
        return C909860Zfx.a.LIZIZ(on, on, c20960016tP2);
    }

    public static final Object invoke$3(AObjectS465S0200000_43 aObjectS465S0200000_43, Object obj, Object obj2) {
        C20956916su c20956916su = (C20956916su) aObjectS465S0200000_43.l0;
        C909860Zfx.a aVar = (C909860Zfx.a) aObjectS465S0200000_43.l1;
        AbstractC20956016sl on = (AbstractC20956016sl) obj;
        C20960216tR it = (C20960216tR) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList<String> arrayList = c20956916su.LIZ;
        TypeIntrinsics.asMutableCollection(arrayList).remove(it.LIZJ.LIZ);
        if (c20956916su.LIZ.size() == 0) {
            C20956216sn c20956216sn = new C20956216sn(0);
            C20958516tA c20958516tA = new C20958516tA(c20956216sn, on);
            aVar.getClass();
            return C909860Zfx.a.LIZIZ(on, c20956216sn, c20958516tA);
        }
        C20960016tP c20960016tP = new C20960016tP(on);
        aVar.getClass();
        return C909860Zfx.a.LIZIZ(on, on, c20960016tP);
    }

    public static final Object invoke$4(AObjectS465S0200000_43 aObjectS465S0200000_43, Object obj, Object obj2) {
        IBaseUser owner;
        String strLIZ;
        C909860Zfx.a aVar = (C909860Zfx.a) aObjectS465S0200000_43.l0;
        C20956916su c20956916su = (C20956916su) aObjectS465S0200000_43.l1;
        C20956216sn on = (C20956216sn) obj;
        C20957516t0 it = (C20957516t0) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        ILinkInviteResult iLinkInviteResult = (ILinkInviteResult) it.LIZLLL.castTo(ILinkInviteResult.class);
        final long channelId = iLinkInviteResult.getChannelId();
        final int i = it.LIZJ.LIZ;
        final String linkMicIdStr = iLinkInviteResult.getLinkMicIdStr();
        final String str = "";
        if (linkMicIdStr == null) {
            linkMicIdStr = "";
        }
        String rtcExtInfo = iLinkInviteResult.getRtcExtInfo();
        if (rtcExtInfo != null) {
            str = rtcExtInfo;
        }
        if (channelId != 0 && !it.LIZJ.LIZ()) {
            c20956916su.LIZ.clear();
            IRoom iRoom = it.LIZJ.LJII;
            if (iRoom != null && (owner = iRoom.getOwner()) != null && (strLIZ = C1639270seQ.LIZ(owner)) != null) {
                c20956916su.LIZ.add(strLIZ);
            }
            final int i2 = it.LIZJ.LJIIIIZZ;
            AbstractC20956016sl abstractC20956016sl = new AbstractC20956016sl(channelId, i, i2, linkMicIdStr, str) { // from class: X.16rs
                {
                    Intrinsics.checkNotNullParameter(linkMicIdStr, "linkMicId");
                    Intrinsics.checkNotNullParameter(str, "rtcInfo");
                }
            };
            C20958816tD c20958816tD = new C20958816tD(on, abstractC20956016sl);
            aVar.getClass();
            return C909860Zfx.a.LIZIZ(on, abstractC20956016sl, c20958816tD);
        }
        C20956216sn c20956216sn = new C20956216sn(0);
        C20960016tP c20960016tP = new C20960016tP(on);
        aVar.getClass();
        return C909860Zfx.a.LIZIZ(on, c20956216sn, c20960016tP);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$2(Y.AObjectS465S0200000_43 r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS465S0200000_43.invoke$2(Y.AObjectS465S0200000_43, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
