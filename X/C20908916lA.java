package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16lA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20908916lA implements InterfaceC20523115Cg, InterfaceC20950116ro {
    public final InterfaceC20901616jz a;
    public final String b;
    public final InterfaceC1487320ohL c;
    public final InterfaceC20951616s3 d;
    public final RevLinkDomainAnchorService e;
    public final String f;
    public final CompositeDisposable g;
    public final C20909016lB h;
    public boolean i;
    public boolean j;
    public final C20888316hq k;

    @Override // X.InterfaceC20950116ro
    public final void LIZ() {
    }

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.g.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        DisposableKt.bind(this.d.LIZLLL(this), this.g);
        this.h.g = C20900316jm.LJJIIZ(this).getGuestInfo(this.b, null);
    }

    public final void LJFF() {
        String linkMicIdStr;
        IBaseUser user;
        String nickName;
        InterfaceC20951616s3 interfaceC20951616s3;
        IBaseUser user2;
        IBaseUser user3;
        IBaseUser user4;
        String nickName2;
        RevLinkDomainAnchorService revLinkDomainAnchorService = this.e;
        String strLIZ = null;
        IAnchorLinkUser guestInfo = C20900316jm.LJJIIZ(this).getGuestInfo(this.b, null);
        String str = "";
        if (guestInfo == null || (linkMicIdStr = guestInfo.getLinkMicIdStr()) == null) {
            linkMicIdStr = "";
        }
        if (revLinkDomainAnchorService.LIZIZ(linkMicIdStr)) {
            C20888316hq c20888316hq = this.k;
            IAnchorLinkUser guestInfo2 = C20900316jm.LJJIIZ(this).getGuestInfo(this.b, null);
            if (guestInfo2 != null && (user4 = guestInfo2.getUser()) != null && (nickName2 = user4.getNickName()) != null) {
                str = nickName2;
            }
            c20888316hq.getClass();
            C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f11ac69, C20888316hq.LIZ(str)), 0);
            return;
        }
        C20909016lB c20909016lB = this.h;
        boolean z = this.i;
        boolean z2 = this.j;
        if (c20909016lB.d) {
            if (z) {
                C20900316jm.LJJIL(c20909016lB).LJJIIJ(c20909016lB.f);
                InterfaceC20951616s3 interfaceC20951616s32 = c20909016lB.c;
                if (interfaceC20951616s32 != null) {
                    IAnchorLinkUser iAnchorLinkUser = c20909016lB.g;
                    if (iAnchorLinkUser != null && (user3 = iAnchorLinkUser.getUser()) != null) {
                        strLIZ = C1639270seQ.LIZ(user3);
                    }
                    interfaceC20951616s32.LJIIL(strLIZ, !c20909016lB.f, false, c20909016lB.e, z2);
                    return;
                }
                return;
            }
            boolean z3 = c20909016lB.e;
            C20900316jm.LJJIL(c20909016lB).LJJIIJ(z3);
            if (!c20909016lB.d || C20900316jm.LJI(c20909016lB).LIZ(7) || (interfaceC20951616s3 = c20909016lB.c) == null) {
                return;
            }
            IAnchorLinkUser iAnchorLinkUser2 = c20909016lB.g;
            if (iAnchorLinkUser2 != null && (user2 = iAnchorLinkUser2.getUser()) != null) {
                strLIZ = C1639270seQ.LIZ(user2);
            }
            interfaceC20951616s3.LJFF(strLIZ, null, !z3, new AbstractC20909216lD() { // from class: X.16lC
            }, false);
            return;
        }
        C20888316hq c20888316hq2 = c20909016lB.h;
        IAnchorLinkUser iAnchorLinkUser3 = c20909016lB.g;
        if (iAnchorLinkUser3 != null && (user = iAnchorLinkUser3.getUser()) != null && (nickName = user.getNickName()) != null) {
            str = nickName;
        }
        c20888316hq2.getClass();
        C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f119aab, C20888316hq.LIZ(str)), 0);
    }

    @Override // X.InterfaceC20950116ro
    public final void LIZLLL(boolean z, boolean z2) {
        this.i = z;
        this.j = z2;
    }

    @Override // X.InterfaceC20950116ro
    public final void LJ(String str, boolean z, C20909316lE source) {
        IBaseUser user;
        Intrinsics.checkNotNullParameter(source, "source");
        if (!Intrinsics.areEqual(str, this.b)) {
            return;
        }
        C20909016lB c20909016lB = this.h;
        IAnchorLinkUser guestInfo = C20900316jm.LJJIIZ(this).getGuestInfo(str, null);
        if (guestInfo != null && (user = guestInfo.getUser()) != null) {
            user.getNickName();
        }
        if (z) {
            c20909016lB.e = true;
        } else {
            c20909016lB.e = false;
        }
    }

    public C20908916lA(InterfaceC20901616jz context, String uid, InterfaceC1487320ohL roomService, InterfaceC20951616s3 muteManager, RevLinkDomainAnchorService domainService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(muteManager, "muteManager");
        Intrinsics.checkNotNullParameter(domainService, "domainService");
        this.a = context;
        this.b = uid;
        this.c = roomService;
        this.d = muteManager;
        this.e = domainService;
        this.f = "WindowBizImpl";
        this.g = new CompositeDisposable();
        this.h = new C20909016lB(roomService, context, muteManager);
        this.k = new C20888316hq();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    @Override // X.InterfaceC20950116ro
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r7, java.lang.String r8, boolean r9, boolean r10, boolean r11, boolean r12) {
        /*
            r6 = this;
            java.lang.String r0 = "interactID"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = r6.b
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 != 0) goto Le
            return
        Le:
            X.16lB r5 = r6.h
            boolean r0 = r5.f
            if (r0 == r9) goto L47
            r5.f = r9
            X.16lg r1 = X.C20900316jm.LJJL(r5)
            r4 = 1
            r2 = 0
            if (r1 == 0) goto L76
            com.bytedance.android.livesdk.link.model.IAnchorLinkUser r0 = r5.g
            if (r0 == 0) goto L28
            java.lang.String r0 = r0.getLinkMicIdStr()
            if (r0 != 0) goto L2a
        L28:
            java.lang.String r0 = ""
        L2a:
            boolean r0 = r1.OJ0(r0)
            if (r0 != r4) goto L76
            java.lang.String r3 = "2"
        L32:
            X.16vI r1 = X.C20900316jm.LJJLIIIJ(r5)
            if (r1 == 0) goto L3d
            java.lang.String r0 = "double_mute_status"
            r1.LIZ(r0, r3)
        L3d:
            if (r12 != 0) goto L48
            if (r10 != 0) goto L47
            r0 = 2131864167(0x7f11aa67, float:1.9362284E38)
            X.C21198317qk.LIZ(r0, r2)
        L47:
            return
        L48:
            if (r9 == 0) goto L47
            if (r10 == 0) goto L68
            com.bytedance.tools.kcp.spongepreference.runtime.Preference r3 = X.AnonymousClass1768.LJJIL
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.AnonymousClass1768.LIZ
            r0 = 37
            r1 = r1[r0]
            r0 = 0
            java.lang.Object r0 = r3.getValue(r0, r1)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 > r4) goto L87
            r0 = 2131864164(0x7f11aa64, float:1.9362278E38)
            X.C21198317qk.LIZ(r0, r2)
            return
        L68:
            int r1 = X.AnonymousClass1768.LJIIL()
            r0 = 3
            if (r1 > r0) goto L47
            r0 = 2131864165(0x7f11aa65, float:1.936228E38)
            X.C21198317qk.LIZ(r0, r2)
            return
        L76:
            if (r12 != 0) goto L81
            if (r9 != 0) goto L84
            boolean r0 = r5.e
            if (r0 == 0) goto L84
        L7e:
            java.lang.String r3 = "1"
            goto L32
        L81:
            if (r9 == 0) goto L84
            goto L7e
        L84:
            java.lang.String r3 = "0"
            goto L32
        L87:
            r0 = 2131864166(0x7f11aa66, float:1.9362282E38)
            X.C21198317qk.LIZ(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20908916lA.LIZJ(java.lang.String, java.lang.String, boolean, boolean, boolean, boolean):void");
    }
}
