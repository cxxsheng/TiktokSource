package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20905716ke implements InterfaceC20963116tu {
    public final InterfaceC20901816k1 LIZ;
    public final C20883716h6 LIZIZ;

    public final IPKLinkBizDataService LIZJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.m();
        }
        return null;
    }

    public final C20903316kG LJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLIIII();
        }
        return null;
    }

    public final IBaseUser LIZLLL() {
        C20905416kb c20905416kbH;
        InterfaceC20905916kg interfaceC20905916kgLJII;
        MutableLiveData mutableLiveDataR3;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 == null || (c20905416kbH = interfaceC20901816k1.h()) == null || (interfaceC20905916kgLJII = c20905416kbH.LJII()) == null || (mutableLiveDataR3 = interfaceC20905916kgLJII.R3()) == null) {
            return null;
        }
        return (IBaseUser) mutableLiveDataR3.getValue();
    }

    @Override // X.InterfaceC20963116tu
    public final String LIZ() {
        boolean z;
        String strA30;
        String strLIZ = C1639270seQ.LIZ(((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser());
        IPKLinkBizDataService iPKLinkBizDataServiceLIZJ = LIZJ();
        if (iPKLinkBizDataServiceLIZJ != null) {
            C20903316kG c20903316kGLJ = LJ();
            if (c20903316kGLJ != null && c20903316kGLJ.LJFF()) {
                z = true;
            } else {
                z = false;
            }
            String strLIZLLL = null;
            if (z) {
                C20903316kG c20903316kGLJ2 = LJ();
                if (c20903316kGLJ2 != null) {
                    strLIZLLL = c20903316kGLJ2.LIZLLL();
                }
                strA30 = iPKLinkBizDataServiceLIZJ.A30(strLIZLLL, strLIZ);
            } else {
                C20903316kG c20903316kGLJ3 = LJ();
                if (c20903316kGLJ3 != null) {
                    strLIZLLL = c20903316kGLJ3.LIZLLL();
                }
                strA30 = iPKLinkBizDataServiceLIZJ.A30(strLIZ, strLIZLLL);
            }
            if (strA30.length() > 0) {
                return strA30;
            }
            return "";
        }
        return "";
    }

    public final AbstractC20930616of LJFF() {
        C20905416kb c20905416kbH;
        C20884616hF c20884616hFU;
        InterfaceC20901816k1 interfaceC20901816k1;
        AbstractC20930516oe abstractC20930516oeOv0;
        InterfaceC20901816k1 interfaceC20901816k12;
        AbstractC20930616of abstractC20930616ofLJFF;
        InterfaceC20901816k1 interfaceC20901816k13 = this.LIZ;
        if (interfaceC20901816k13 != null && (c20905416kbH = interfaceC20901816k13.h()) != null) {
            InterfaceC20901816k1 interfaceC20901816k14 = c20905416kbH.LIZIZ;
            if (interfaceC20901816k14 != null && (c20884616hFU = interfaceC20901816k14.u()) != null && (interfaceC20901816k1 = c20884616hFU.LIZ) != null && interfaceC20901816k1.LLLLL() != null) {
                InterfaceC20912116lg interfaceC20912116lgLJ = c20905416kbH.LJ();
                if (interfaceC20912116lgLJ == null || (abstractC20930516oeOv0 = interfaceC20912116lgLJ.Ov0()) == null || (interfaceC20901816k12 = c20905416kbH.LIZIZ) == null || interfaceC20901816k12.c1() == null || (abstractC20930616ofLJFF = C20915516mE.LJFF(abstractC20930516oeOv0)) == null) {
                    return C20930916oi.LIZIZ;
                }
                return abstractC20930616ofLJFF;
            }
            return C20930916oi.LIZIZ;
        }
        return C20930916oi.LIZIZ;
    }

    @Override // X.InterfaceC20963116tu
    public final String getTheme() {
        Integer numValueOf;
        String voteDes;
        C20900116jk c20900116jkI;
        InterfaceC20912116lg interfaceC20912116lgU1;
        IVoteSetting voteSetting;
        String voteDes2;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        IVoteSetting iVoteSettingCb = null;
        if (interfaceC20901816k1 != null && (c20900116jkI = interfaceC20901816k1.i()) != null && c20900116jkI.LJIIIIZZ()) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
            if (interfaceC20901816k12 != null && (interfaceC20912116lgU1 = interfaceC20901816k12.U1()) != null && (voteSetting = interfaceC20912116lgU1.getVoteSetting()) != null && (voteDes2 = voteSetting.getVoteDes()) != null) {
                return voteDes2;
            }
        } else {
            IPKLinkBizDataService iPKLinkBizDataServiceLIZJ = LIZJ();
            if (iPKLinkBizDataServiceLIZJ != null) {
                numValueOf = Integer.valueOf(iPKLinkBizDataServiceLIZJ.Z2());
            } else {
                numValueOf = null;
            }
            IPKLinkBizDataService iPKLinkBizDataServiceLIZJ2 = LIZJ();
            if (iPKLinkBizDataServiceLIZJ2 != null) {
                iVoteSettingCb = iPKLinkBizDataServiceLIZJ2.Cb();
            }
            if (numValueOf != null && numValueOf.intValue() == 2 && iVoteSettingCb != null && (voteDes = iVoteSettingCb.getVoteDes()) != null) {
                return voteDes;
            }
        }
        return "";
    }

    @Override // X.InterfaceC20963116tu
    public final IRoom LIZIZ() {
        boolean z;
        C20903316kG c20903316kGLJ;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ;
        C20924716ni c20924716niVv;
        C20903316kG c20903316kGLJ2;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ2;
        C20924716ni c20924716niVv2;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ3;
        C20903316kG c20903316kGLJ3;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ4;
        C20924716ni c20924716niVv3;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ5;
        C20924716ni c20924716niVv4;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ6;
        C20903316kG c20903316kGLJ4 = LJ();
        if (c20903316kGLJ4 != null && (iPKLinkBizDataServiceLJIIIZ6 = c20903316kGLJ4.LJIIIZ()) != null && iPKLinkBizDataServiceLJIIIZ6.FF()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (c20903316kGLJ3 = LJ()) != null && (iPKLinkBizDataServiceLJIIIZ4 = c20903316kGLJ3.LJIIIZ()) != null && (c20924716niVv3 = iPKLinkBizDataServiceLJIIIZ4.Vv()) != null && c20924716niVv3.LIZLLL != null) {
            C20903316kG c20903316kGLJ5 = LJ();
            if (c20903316kGLJ5 == null || (iPKLinkBizDataServiceLJIIIZ5 = c20903316kGLJ5.LJIIIZ()) == null || (c20924716niVv4 = iPKLinkBizDataServiceLJIIIZ5.Vv()) == null) {
                return null;
            }
            return c20924716niVv4.LIZLLL;
        }
        C20903316kG c20903316kGLJ6 = LJ();
        if ((c20903316kGLJ6 != null && (iPKLinkBizDataServiceLJIIIZ3 = c20903316kGLJ6.LJIIIZ()) != null && iPKLinkBizDataServiceLJIIIZ3.FF()) || (c20903316kGLJ = LJ()) == null || (iPKLinkBizDataServiceLJIIIZ = c20903316kGLJ.LJIIIZ()) == null || (c20924716niVv = iPKLinkBizDataServiceLJIIIZ.Vv()) == null || c20924716niVv.LIZLLL == null || (c20903316kGLJ2 = LJ()) == null || (iPKLinkBizDataServiceLJIIIZ2 = c20903316kGLJ2.LJIIIZ()) == null || (c20924716niVv2 = iPKLinkBizDataServiceLJIIIZ2.Vv()) == null) {
            return null;
        }
        return c20924716niVv2.LIZLLL;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC20963116tu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getInviteMode() {
        /*
            r8 = this;
            X.16k1 r0 = r8.LIZ
            r7 = 0
            if (r0 == 0) goto Lb0
            X.16hk r0 = r0.O()
        L9:
            r3 = 0
            if (r0 == 0) goto Lad
            int r1 = r0.LIZJ()
        L10:
            r0 = 64
            boolean r0 = X.C20863616dr.LIZ(r1, r0)
            java.lang.String r2 = "connection"
            if (r0 != 0) goto L9b
            X.16k1 r0 = r8.LIZ
            if (r0 == 0) goto Laa
            X.16lg r4 = r0.U1()
        L22:
            X.16k1 r0 = r8.LIZ
            if (r0 == 0) goto L2f
            X.16jk r0 = r0.i()
            if (r0 == 0) goto L2f
            r0.LJFF()
        L2f:
            java.lang.String r6 = "vote"
            if (r4 == 0) goto La5
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r1 = r4.pB0()
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r0 = com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext.PKModType.Vote
            if (r1 != r0) goto La5
            r5 = r6
        L3c:
            boolean r0 = r4.FM()
            if (r0 != 0) goto L48
            boolean r0 = r4.Np0(r3)
            if (r0 == 0) goto L4a
        L48:
            java.lang.String r5 = "customize_pk"
        L4a:
            r3 = 1
            if (r4 == 0) goto L59
            java.lang.String r0 = r4.getFlexActivityId()
            int r0 = r0.length()
            if (r0 <= 0) goto L59
            java.lang.String r5 = "activity_pk"
        L59:
            com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService r0 = r8.LIZJ()
            if (r0 == 0) goto L67
            int r0 = r0.Z2()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
        L67:
            if (r7 == 0) goto La3
            int r1 = r7.intValue()
            r0 = 2
            if (r1 != r0) goto L9c
            r2 = r6
        L71:
            if (r4 == 0) goto L9b
            boolean r0 = r4.ZS()
            if (r0 != r3) goto L7d
            java.lang.String r2 = "compete"
            if (r4 == 0) goto L9b
        L7d:
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r1 = r4.pB0()
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r0 = com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext.PKModType.BreakThrough
            if (r1 != r0) goto L87
            java.lang.String r2 = "cooperation"
        L87:
            boolean r0 = r4.xf1()
            if (r0 != r3) goto L91
            java.lang.String r2 = "focus_gift"
            if (r4 == 0) goto L9b
        L91:
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r1 = r4.pB0()
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r0 = com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext.PKModType.SeasonRank
            if (r1 != r0) goto L9b
            java.lang.String r2 = "season_rank"
        L9b:
            return r2
        L9c:
            int r0 = r7.intValue()
            if (r0 != r3) goto La3
            goto L71
        La3:
            r2 = r5
            goto L71
        La5:
            java.lang.String r5 = "routine_pk"
            if (r4 == 0) goto L4a
            goto L3c
        Laa:
            r4 = r7
            goto L22
        Lad:
            r1 = 0
            goto L10
        Lb0:
            r0 = r7
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20905716ke.getInviteMode():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0055 A[PHI: r4
      0x0055: PHI (r4v3 java.lang.String) = (r4v1 java.lang.String), (r4v0 java.lang.String) binds: [B:82:0x00de, B:35:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c A[PHI: r5
      0x008c: PHI (r5v7 java.lang.String) = (r5v2 java.lang.String), (r5v11 java.lang.String) binds: [B:50:0x0086, B:52:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096 A[PHI: r5
      0x0096: PHI (r5v8 java.lang.String) = (r5v7 java.lang.String), (r5v10 java.lang.String) binds: [B:54:0x0090, B:56:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00db  */
    @Override // X.InterfaceC20963116tu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getInviteModeStatus() {
        /*
            r8 = this;
            X.16k1 r0 = r8.LIZ
            r7 = 0
            if (r0 == 0) goto L1d
            X.16hk r0 = r0.O()
        L9:
            r6 = 0
            if (r0 == 0) goto L1b
            int r1 = r0.LIZJ()
        L10:
            r0 = 64
            boolean r0 = X.C20863616dr.LIZ(r1, r0)
            if (r0 == 0) goto L1f
            java.lang.String r0 = ""
            return r0
        L1b:
            r1 = 0
            goto L10
        L1d:
            r0 = r7
            goto L9
        L1f:
            X.16k1 r0 = r8.LIZ
            if (r0 == 0) goto Le6
            X.16lg r3 = r0.U1()
        L27:
            X.16k1 r0 = r8.LIZ
            if (r0 == 0) goto L34
            X.16jk r0 = r0.i()
            if (r0 == 0) goto L34
            r0.LJFF()
        L34:
            java.lang.String r5 = "vote"
            if (r3 == 0) goto Le2
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r1 = r3.pB0()
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r0 = com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext.PKModType.Vote
            if (r1 != r0) goto Le2
            r1 = r5
        L41:
            java.lang.String r4 = "customize_pk"
            if (r3 == 0) goto L4c
            boolean r0 = r3.FM()
            if (r0 == 0) goto L4c
            r1 = r4
        L4c:
            r2 = 1
            if (r3 == 0) goto Ldd
            boolean r0 = r3.Np0(r6)
            if (r0 != r2) goto Ldd
        L55:
            java.lang.String r0 = r3.getFlexActivityId()
            int r0 = r0.length()
            if (r0 <= 0) goto L61
            java.lang.String r4 = "activity_pk"
        L61:
            com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService r0 = r8.LIZJ()
            if (r0 == 0) goto L6f
            int r0 = r0.Z2()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
        L6f:
            if (r7 == 0) goto Ldb
            int r1 = r7.intValue()
            r0 = 2
            if (r1 == r0) goto L80
            int r0 = r7.intValue()
            if (r0 != r2) goto Ldb
            java.lang.String r5 = "connection"
        L80:
            if (r3 == 0) goto L9e
            boolean r0 = r3.ZS()
            if (r0 != r2) goto L8c
            java.lang.String r5 = "compete"
            if (r3 == 0) goto L9e
        L8c:
            boolean r0 = r3.LJJLI()
            if (r0 != r2) goto L96
            java.lang.String r5 = "cooperation"
            if (r3 == 0) goto L9e
        L96:
            boolean r0 = r3.xf1()
            if (r0 != r2) goto L9e
            java.lang.String r5 = "focus_gift"
        L9e:
            X.16k1 r0 = r8.LIZ
            if (r0 == 0) goto Lce
            X.16hF r0 = r0.u()
            if (r0 == 0) goto Lce
            X.16k1 r0 = r0.LIZ
            if (r0 == 0) goto Lce
            X.16kg r0 = r0.LLLLL()
            if (r0 == 0) goto Lce
            int r0 = r0.DE0()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto Lce
            int r1 = r2.intValue()
            r0 = 8
            if (r1 == r0) goto Lcc
            int r1 = r2.intValue()
            r0 = 13
            if (r1 != r0) goto Lce
        Lcc:
            java.lang.String r5 = "pk_season"
        Lce:
            if (r3 == 0) goto Lda
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r1 = r3.pB0()
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r0 = com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext.PKModType.SeasonRank
            if (r1 != r0) goto Lda
            java.lang.String r5 = "season_rank"
        Lda:
            return r5
        Ldb:
            r5 = r4
            goto L80
        Ldd:
            r4 = r1
            if (r3 == 0) goto L61
            goto L55
        Le2:
            java.lang.String r1 = "routine_pk"
            goto L41
        Le6:
            r3 = r7
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20905716ke.getInviteModeStatus():java.lang.String");
    }

    public final void LJI(Observer<AbstractC20930616of> newObserver) {
        MutableLiveData<AbstractC20930616of> mutableLiveData;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        C20883716h6 c20883716h6 = this.LIZIZ;
        if (c20883716h6 != null && (mutableLiveData = c20883716h6.b) != null) {
            mutableLiveData.observeForever(newObserver);
        }
    }

    public final void LJII(Observer<AbstractC20930616of> newObserver) {
        MutableLiveData<AbstractC20930616of> mutableLiveData;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        C20883716h6 c20883716h6 = this.LIZIZ;
        if (c20883716h6 != null && (mutableLiveData = c20883716h6.b) != null) {
            mutableLiveData.removeObserver(newObserver);
        }
    }

    public C20905716ke(long j, InterfaceC20901816k1 interfaceC20901816k1, C20883716h6 c20883716h6) {
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = c20883716h6;
    }
}
