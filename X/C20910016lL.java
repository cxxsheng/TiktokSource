package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.liveinteract.model.IChorusInfo;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IBattleSelfData;
import com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate;
import com.bytedance.android.livesdk.link.model.IBreakthroughConfig;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16lL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20910016lL {
    public final InterfaceC20901816k1 LIZ;
    public final boolean LIZIZ;
    public final InterfaceC20897816jN LIZJ;
    public final IRoom LIZLLL;
    public final C20903816kL LJ = LJIIIIZZ();
    public final IPKLinkBizDataService LJFF;

    /* JADX WARN: Removed duplicated region for block: B:113:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0603 A[PHI: r11
      0x0603: PHI (r11v11 int) = (r11v1 int), (r11v13 int) binds: [B:500:0x094d, B:319:0x05fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0766 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x076f  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x07da  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x07e3  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x08b4  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x08f2  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x090a  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0912  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0918  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x092c  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x092f  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x093b  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0942  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0951 A[PHI: r11
      0x0951: PHI (r11v2 int) = (r11v1 int), (r11v11 int) binds: [B:500:0x094d, B:321:0x0606] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:510:0x096f  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0973  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0977  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x099e  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x09b5  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x09bb  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0a09  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0a19  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext r47, X.InterfaceC20905916kg r48, boolean r49, boolean r50) {
        /*
            Method dump skipped, instructions count: 2593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20910016lL.LJJ(com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext, X.16kg, boolean, boolean):void");
    }

    public final InterfaceC20914916m8 LJII() {
        InterfaceC20901816k1 interfaceC20901816k1;
        C20884616hF c20884616hFLJIILJJIL = LJIILJJIL();
        if (c20884616hFLJIILJJIL == null || (interfaceC20901816k1 = c20884616hFLJIILJJIL.LIZ) == null) {
            return null;
        }
        return interfaceC20901816k1.LLJJJIL();
    }

    public final C20903816kL LJIIIIZZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.N();
        }
        return null;
    }

    public final C20926216nx LJIIIZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLIILIL();
        }
        return null;
    }

    public final InterfaceC20887716hk LJIIJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.O();
        }
        return null;
    }

    public final InterfaceC20946916rI LJIIJJI() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.Z0();
        }
        return null;
    }

    public final C20884516hE LJIIL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLJZIJLIL();
        }
        return null;
    }

    public final InterfaceC20912116lg LJIILIIL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.U1();
        }
        return null;
    }

    public final C20884616hF LJIILJJIL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.u();
        }
        return null;
    }

    public final C20903316kG LJIILL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLIIII();
        }
        return null;
    }

    public final C20905416kb LJIILLIIL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.h();
        }
        return null;
    }

    public final C20900016jj LJIIZILJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.s0();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            Method dump skipped, instructions count: 723
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20910016lL.LJ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ() {
        /*
            Method dump skipped, instructions count: 890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20910016lL.LJIJJ():void");
    }

    public static void LIZ(Map map) {
        map.put("audience_connect_cnt", String.valueOf(C20905316ka.LIZIZ()));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C20935816pV r4) {
        /*
            r3 = this;
            X.16kG r0 = r3.LJIILL()
            if (r0 == 0) goto L34
            boolean r1 = r0.LJFF()
            r0 = 1
            if (r1 != r0) goto L34
        Ld:
            java.lang.String r2 = ""
            r1 = 0
            if (r0 == 0) goto L36
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r3.LIZLLL
            if (r0 == 0) goto L23
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getOwner()
            if (r0 == 0) goto L23
            java.lang.String r0 = r0.getIdString()
            if (r0 == 0) goto L23
            r2 = r0
        L23:
            r4.LJFF(r2)
            X.16kG r0 = r3.LJIILL()
            if (r0 == 0) goto L30
            java.lang.String r1 = r0.LIZLLL()
        L30:
            r4.LJ(r1)
            return
        L34:
            r0 = 0
            goto Ld
        L36:
            X.16kG r0 = r3.LJIILL()
            if (r0 == 0) goto L40
            java.lang.String r1 = r0.LIZLLL()
        L40:
            r4.LJFF(r1)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r3.LIZLLL
            if (r0 == 0) goto L54
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getOwner()
            if (r0 == 0) goto L54
            java.lang.String r0 = r0.getIdString()
            if (r0 == 0) goto L54
            r2 = r0
        L54:
            r4.LJ(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20910016lL.LJFF(X.16pV):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.util.Map<java.lang.String, java.lang.String> r9) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20910016lL.LIZLLL(java.util.Map):void");
    }

    public final void LIZIZ(Map<String, String> map, InterfaceC20912116lg interfaceC20912116lg) {
        String mvpAnchorId;
        int size;
        C20896316j8 c20896316j8LIZ;
        InterfaceC20899116ja interfaceC20899116ja;
        String string;
        String string2;
        IBreakthroughConfig breakthroughConfig;
        List<IBreakthroughConfig.IStage> stages;
        IBreakthroughConfig.IStage iStage;
        IBreakthroughConfig breakthroughConfig2;
        List<IBreakthroughConfig.IStage> stages2;
        IBreakthroughConfig breakthroughConfig3;
        List<IBreakthroughConfig.IStage> stages3;
        boolean z;
        String mvpAnchorId2;
        String str;
        IBaseUser owner;
        IBreakthroughInfo iBreakthroughInfoXW0 = interfaceC20912116lg.XW0();
        String idString = null;
        if (iBreakthroughInfoXW0 != null) {
            mvpAnchorId = iBreakthroughInfoXW0.getMvpAnchorId();
        } else {
            mvpAnchorId = null;
        }
        String str2 = ProfileManager.VERSION;
        if (mvpAnchorId != null) {
            IBreakthroughInfo iBreakthroughInfoXW02 = interfaceC20912116lg.XW0();
            if (iBreakthroughInfoXW02 != null) {
                mvpAnchorId2 = iBreakthroughInfoXW02.getMvpAnchorId();
            } else {
                mvpAnchorId2 = null;
            }
            IRoom iRoom = this.LIZLLL;
            if (iRoom != null && (owner = iRoom.getOwner()) != null) {
                idString = owner.getIdString();
            }
            if (!Intrinsics.areEqual(mvpAnchorId2, idString)) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("is_mvp", str);
        }
        int size2 = 0;
        if (interfaceC20912116lg.XW0() != null) {
            IBreakthroughInfo iBreakthroughInfoXW03 = interfaceC20912116lg.XW0();
            if (iBreakthroughInfoXW03 != null && iBreakthroughInfoXW03.getState() == 1) {
                z = true;
            } else {
                z = false;
                str2 = "0";
            }
            map.put("is_finish", str2);
            if (!z) {
                map.put("finish_level", String.valueOf(interfaceC20912116lg.lM()));
            }
        }
        IBattleConfigSetting iBattleConfigSettingXr0 = interfaceC20912116lg.Xr0();
        if (iBattleConfigSettingXr0 != null && (breakthroughConfig3 = iBattleConfigSettingXr0.getBreakthroughConfig()) != null && (stages3 = breakthroughConfig3.getStages()) != null) {
            size = stages3.size();
        } else {
            size = 0;
        }
        String str3 = "";
        if (size > 0) {
            IBattleConfigSetting iBattleConfigSettingXr02 = interfaceC20912116lg.Xr0();
            if (iBattleConfigSettingXr02 != null && (breakthroughConfig2 = iBattleConfigSettingXr02.getBreakthroughConfig()) != null && (stages2 = breakthroughConfig2.getStages()) != null) {
                size2 = stages2.size();
            }
            IBattleConfigSetting iBattleConfigSettingXr03 = interfaceC20912116lg.Xr0();
            if (iBattleConfigSettingXr03 == null || (breakthroughConfig = iBattleConfigSettingXr03.getBreakthroughConfig()) == null || (stages = breakthroughConfig.getStages()) == null || (iStage = stages.get(size2 - 1)) == null || (string2 = Long.valueOf(iStage.getTargetScore()).toString()) == null) {
                string2 = "";
            }
            map.put("pve_target_value", string2);
        }
        C20884516hE c20884516hELJIIL = LJIIL();
        if (c20884516hELJIIL != null && c20884516hELJIIL.LIZ() != null) {
            C20884516hE c20884516hELJIIL2 = LJIIL();
            if (c20884516hELJIIL2 != null && (c20896316j8LIZ = c20884516hELJIIL2.LIZ()) != null && (interfaceC20899116ja = c20896316j8LIZ.LIZ) != null && (string = Long.valueOf(C20884216hB.LIZIZ(interfaceC20899116ja)).toString()) != null) {
                str3 = string;
            }
            map.put("pve_actual_value", str3);
        }
    }

    public final void LJIL(String eventName, Map map) {
        String idString;
        long jLJFF;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (map == null) {
            return;
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZIZ(map);
        InterfaceC20914916m8 interfaceC20914916m8LJII = LJII();
        String strLIZLLL = null;
        if (interfaceC20914916m8LJII != null && interfaceC20914916m8LJII.Tf0() != null) {
            C20948816rb.LJI(c1148680ft9, interfaceC20914916m8LJII.Tf0());
        }
        C20936016pX c20936016pX = new C20936016pX();
        C20903816kL c20903816kLLJIIIIZZ = LJIIIIZZ();
        if (c20903816kLLJIIIIZZ != null) {
            c20903816kLLJIIIIZZ.LJIIL(c20936016pX);
        }
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        C20924216nd c20924216nd = new C20924216nd(c1611370rvQYP0);
        c20924216nd.LIZ("live");
        c20924216nd.LIZJ("other");
        c20924216nd.LIZIZ("live_detail");
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
        C20935816pV c20935816pV = new C20935816pV(c210257179oQR);
        IRoom iRoom = this.LIZLLL;
        if (iRoom == null || (owner = iRoom.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        c20935816pV.LJFF(idString);
        C20903316kG c20903316kGLJIILL = LJIILL();
        if (c20903316kGLJIILL != null) {
            strLIZLLL = c20903316kGLJIILL.LIZLLL();
        }
        c20935816pV.LJ(strLIZLLL);
        String title = AnonymousClass1768.LJIIJ();
        Intrinsics.checkNotNullParameter(title, "title");
        c20935816pV.LIZ.LIZ(title);
        c20935816pV.LIZIZ(AnonymousClass1768.LJII());
        C20903816kL c20903816kL = this.LJ;
        if (c20903816kL != null) {
            jLJFF = c20903816kL.LJFF();
        } else {
            jLJFF = 0;
        }
        c20935816pV.LIZLLL(jLJFF);
        c20935816pV.LIZ.LJ();
        ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(eventName, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJIJ(long j, boolean z) {
        C20905716ke pkService;
        String inviteMode;
        int iLJFF;
        String str;
        String str2;
        String str3;
        long chorusId;
        IChorusInfo iChorusInfoLIZJ;
        C20900116jk c20900116jkI;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("anchor_connect_status", "2");
        InterfaceC20897816jN interfaceC20897816jN = this.LIZJ;
        if (interfaceC20897816jN != null) {
            pkService = interfaceC20897816jN.getPkService();
        } else {
            pkService = null;
        }
        if (pkService != null && pkService.getInviteMode().length() > 0) {
            inviteMode = pkService.getInviteMode();
        } else {
            inviteMode = "routine_pk";
        }
        linkedHashMap.put("invite_mode", inviteMode);
        C20903816kL c20903816kL = this.LJ;
        if (c20903816kL != null) {
            iLJFF = c20903816kL.LJFF();
        } else {
            iLJFF = 0;
        }
        linkedHashMap.put("invitee_list", UserListInviteType.LIZ(iLJFF, null));
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20900116jkI = interfaceC20901816k1.i()) != null && c20900116jkI.LIZJ()) {
            str = "pk";
        } else {
            str = "connection";
        }
        linkedHashMap.put("room_status", str);
        C670470QBm chorusService = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
        if (chorusService != null) {
            if (chorusService.LIZLLL() == 1) {
                str2 = "leader";
            } else {
                str2 = "follower";
            }
        } else {
            str2 = "";
        }
        linkedHashMap.put("role_type", str2);
        linkedHashMap.put("over_type", "disconnect");
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        linkedHashMap.put("if_active", str3);
        linkedHashMap.put("chorus_time", String.valueOf(j));
        if (chorusService != null && chorusService.LIZJ() != null && (iChorusInfoLIZJ = chorusService.LIZJ()) != null) {
            chorusId = iChorusInfoLIZJ.getChorusId();
        } else {
            chorusId = 0;
        }
        linkedHashMap.put("chorus_id", String.valueOf(chorusId));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C20903816kL c20903816kLLJIIIIZZ = LJIIIIZZ();
        if (c20903816kLLJIIIIZZ != null) {
            c20903816kLLJIIIIZZ.LJIIL(c20936016pX);
        }
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_chorus_over", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0282  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(boolean r18, boolean r19, java.util.Map r20) {
        /*
            Method dump skipped, instructions count: 1005
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20910016lL.LJI(boolean, boolean, java.util.Map):void");
    }

    public final void LJIJI(String str, IBattleAttachedInfo iBattleAttachedInfo, String str2) {
        boolean z;
        String strLIZLLL;
        String idString;
        IBaseUser owner;
        int iLIZ;
        C20903816kL c20903816kL;
        String str3;
        String str4;
        InterfaceC20905916kg interfaceC20905916kgLJII;
        boolean z2;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ;
        String str5;
        String strLIZJ;
        C20905716ke pkService;
        String flexActivityId;
        boolean z3;
        Object obj;
        boolean z4;
        Map<String, String> mapLIZ;
        InterfaceC20912116lg interfaceC20912116lgLJ;
        IBattleConfigSetting iBattleConfigSettingXr0;
        String str6;
        C20903316kG c20903316kGLJIILL;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ2;
        C20881816gn c20881816gnBf;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ3;
        C20881816gn c20881816gnBf2;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ4;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ5;
        C20881816gn c20881816gnBf3;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ6;
        C20881816gn c20881816gnBf4;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ7;
        String theme;
        InterfaceC20946916rI interfaceC20946916rILJIIJJI;
        InterfaceC20946916rI interfaceC20946916rILJIIJJI2;
        C20982116wy c20982116wyLIZIZ;
        String inviteMode;
        String voteDes;
        String string;
        C20903316kG c20903316kGLJIILL2;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ8;
        String strLJIILJJIL;
        String str7;
        String string2;
        IBaseUser owner2;
        if (this.LIZIZ) {
            C20903316kG c20903316kGLJIILL3 = LJIILL();
            if (c20903316kGLJIILL3 != null && c20903316kGLJIILL3.LJFF()) {
                z = true;
            } else {
                z = false;
            }
            String str8 = "";
            if (z) {
                IRoom iRoom = this.LIZLLL;
                if (iRoom == null || (owner2 = iRoom.getOwner()) == null || (strLIZLLL = owner2.getIdString()) == null) {
                    strLIZLLL = "";
                }
                C20903316kG c20903316kGLJIILL4 = LJIILL();
                if (c20903316kGLJIILL4 != null) {
                    idString = c20903316kGLJIILL4.LIZLLL();
                } else {
                    idString = null;
                }
            } else {
                C20903316kG c20903316kGLJIILL5 = LJIILL();
                if (c20903316kGLJIILL5 != null) {
                    strLIZLLL = c20903316kGLJIILL5.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                IRoom iRoom2 = this.LIZLLL;
                if (iRoom2 == null || (owner = iRoom2.getOwner()) == null || (idString = owner.getIdString()) == null) {
                    idString = "";
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C20903316kG c20903316kGLJIILL6 = LJIILL();
            if (c20903316kGLJIILL6 != null) {
                iLIZ = c20903316kGLJIILL6.LIZ();
            } else {
                iLIZ = 0;
            }
            long jLJFF = 0;
            if ((iLIZ <= 0 && !C1641000shD.LIZ()) || (c20903816kL = this.LJ) == null || c20903816kL.LJIIIIZZ() != 0) {
                str3 = "";
            } else {
                C20903816kL c20903816kLLJIIIIZZ = LJIIIIZZ();
                if (c20903816kLLJIIIIZZ != null) {
                    jLJFF = c20903816kLLJIIIIZZ.LJFF();
                }
                str3 = "pk";
            }
            C20926216nx c20926216nxLJIIIZ = LJIIIZ();
            if (c20926216nxLJIIIZ == null || (str4 = c20926216nxLJIIIZ.LIZLLL) == null) {
                str4 = "";
            }
            linkedHashMap.put("source", str4);
            C20905416kb c20905416kbLJIILLIIL = LJIILLIIL();
            if (c20905416kbLJIILLIIL != null) {
                interfaceC20905916kgLJII = c20905416kbLJIILLIIL.LJII();
            } else {
                interfaceC20905916kgLJII = null;
            }
            InterfaceC20912116lg interfaceC20912116lgLJIILIIL = LJIILIIL();
            if (interfaceC20912116lgLJIILIIL != null && interfaceC20905916kgLJII != null) {
                if (interfaceC20912116lgLJIILIIL.getBattleSettings() != null) {
                    InterfaceC20910516lQ battleSettings = interfaceC20912116lgLJIILIIL.getBattleSettings();
                    if (battleSettings == null || (string2 = Long.valueOf(battleSettings.getDuration()).toString()) == null) {
                        string2 = "";
                    }
                    linkedHashMap.put("pk_time", string2);
                }
                C20900016jj c20900016jjLJIIZILJ = LJIIZILJ();
                if (c20900016jjLJIIZILJ == null || (strLJIILJJIL = c20900016jjLJIIZILJ.LJIILJJIL(interfaceC20905916kgLJII.getInviteType())) == null) {
                    strLJIILJJIL = "";
                }
                linkedHashMap.put("invitee_list", strLJIILJJIL);
                if (interfaceC20905916kgLJII.gi0()) {
                    str7 = "inviter";
                } else {
                    str7 = "invitee";
                }
                linkedHashMap.put("anchor_type", str7);
            }
            linkedHashMap.put("is_recommend_list", "0");
            C20903316kG c20903316kGLJIILL7 = LJIILL();
            if (c20903316kGLJIILL7 != null && c20903316kGLJIILL7.LJIJJLI()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                linkedHashMap.put("is_transform", ProfileManager.VERSION);
            } else {
                linkedHashMap.put("is_transform", "0");
            }
            linkedHashMap.put("pk_anchor_cnt", "2");
            linkedHashMap.put("connection_anchor_cnt", "2");
            linkedHashMap.put("anchor_connect_status", "2");
            C20903316kG c20903316kGLJIILL8 = LJIILL();
            if (c20903316kGLJIILL8 != null) {
                iPKLinkBizDataServiceLJIIIZ = c20903316kGLJIILL8.LJIIIZ();
            } else {
                iPKLinkBizDataServiceLJIIIZ = null;
            }
            if (iPKLinkBizDataServiceLJIIIZ != null && (c20903316kGLJIILL2 = LJIILL()) != null && (iPKLinkBizDataServiceLJIIIZ8 = c20903316kGLJIILL2.LJIIIZ()) != null && iPKLinkBizDataServiceLJIIIZ8.m6()) {
                linkedHashMap.put("from_room_status", "audience_connection");
            } else {
                C20903316kG c20903316kGLJIILL9 = LJIILL();
                if (c20903316kGLJIILL9 == null || !c20903316kGLJIILL9.LJIJJLI()) {
                    str5 = "live";
                } else {
                    str5 = "connection";
                }
                linkedHashMap.put("from_room_status", str5);
            }
            linkedHashMap.put("pk_description", "routine");
            if (LJIIJ() != null) {
                InterfaceC20887716hk interfaceC20887716hkLJIIJ = LJIIJ();
                if (interfaceC20887716hkLJIIJ == null || (string = Integer.valueOf(interfaceC20887716hkLJIIJ.j7()).toString()) == null) {
                    string = "";
                }
                linkedHashMap.put("audience_num", string);
            }
            linkedHashMap.put("room_status", str);
            C20900016jj c20900016jjLJIIZILJ2 = LJIIZILJ();
            if (c20900016jjLJIIZILJ2 == null) {
                strLIZJ = "";
            } else {
                strLIZJ = c20900016jjLJIIZILJ2.LIZJ();
            }
            linkedHashMap.put("connection_type", strLIZJ);
            linkedHashMap.put("connection_sub_type", "");
            linkedHashMap.put("invitee_connection_status", "pk");
            linkedHashMap.put("npk_link_type", "single");
            linkedHashMap.put("anchor_connection_type", "invite");
            linkedHashMap.put("invite_mode", "routine_pk");
            if (interfaceC20912116lgLJIILIIL != null && interfaceC20912116lgLJIILIIL.pB0() == PkBaseDataContext.PKModType.Vote) {
                linkedHashMap.put("invite_mode", "vote");
                if (interfaceC20912116lgLJIILIIL.getVoteSetting() != null) {
                    IVoteSetting voteSetting = interfaceC20912116lgLJIILIIL.getVoteSetting();
                    if (voteSetting == null || (voteDes = voteSetting.getVoteDes()) == null) {
                        voteDes = "";
                    }
                    linkedHashMap.put("theme", voteDes);
                }
            }
            InterfaceC20897816jN interfaceC20897816jN = this.LIZJ;
            if (interfaceC20897816jN != null) {
                pkService = interfaceC20897816jN.getPkService();
                if (pkService != null && (inviteMode = pkService.getInviteMode()) != null && inviteMode.length() > 0) {
                    linkedHashMap.put("invite_mode", inviteMode);
                }
            } else {
                pkService = null;
            }
            if (LJIIJJI() != null && (interfaceC20946916rILJIIJJI = LJIIJJI()) != null && interfaceC20946916rILJIIJJI.LIZIZ() != null && (interfaceC20946916rILJIIJJI2 = LJIIJJI()) != null && (c20982116wyLIZIZ = interfaceC20946916rILJIIJJI2.LIZIZ()) != null) {
                c20982116wyLIZIZ.LIZ(linkedHashMap);
            }
            IPKLinkBizDataService iPKLinkBizDataService = this.LJFF;
            if (iPKLinkBizDataService != null) {
                C268340AWv c268340AWv = IBattleRivalTag.Companion;
                ArrayList<IBattleRivalTag> arrayListLl = iPKLinkBizDataService.ll();
                c268340AWv.getClass();
                C268340AWv.LIZIZ(arrayListLl, linkedHashMap);
            }
            if (pkService != null) {
                String strLIZ = pkService.LIZ();
                if (strLIZ != null && strLIZ.length() > 0) {
                    linkedHashMap.put("transform_reason", strLIZ);
                }
                if (pkService != null && (theme = pkService.getTheme()) != null && theme.length() > 0) {
                    linkedHashMap.put("theme", theme);
                }
            }
            LIZ(linkedHashMap);
            C20903316kG c20903316kGLJIILL10 = LJIILL();
            if (c20903316kGLJIILL10 == null || (iPKLinkBizDataServiceLJIIIZ7 = c20903316kGLJIILL10.LJIIIZ()) == null || (flexActivityId = iPKLinkBizDataServiceLJIIIZ7.getFlexActivityId()) == null) {
                flexActivityId = "";
            }
            if (flexActivityId.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                linkedHashMap.put("pk_activity_type", flexActivityId);
                linkedHashMap.put("invite_mode", "activity_pk");
                C20903316kG c20903316kGLJIILL11 = LJIILL();
                if (c20903316kGLJIILL11 != null && (iPKLinkBizDataServiceLJIIIZ6 = c20903316kGLJIILL11.LJIIIZ()) != null && (c20881816gnBf4 = iPKLinkBizDataServiceLJIIIZ6.Bf()) != null && c20881816gnBf4.LIZ == 3) {
                    linkedHashMap.put("source", "");
                }
            }
            linkedHashMap.put("is_random_match", "0");
            C20903316kG c20903316kGLJIILL12 = LJIILL();
            if (c20903316kGLJIILL12 != null && c20903316kGLJIILL12.LJIIIZ() != null) {
                C20903316kG c20903316kGLJIILL13 = LJIILL();
                if (c20903316kGLJIILL13 != null && (iPKLinkBizDataServiceLJIIIZ5 = c20903316kGLJIILL13.LJIIIZ()) != null && (c20881816gnBf3 = iPKLinkBizDataServiceLJIIIZ5.Bf()) != null && c20881816gnBf3.LIZ == 1) {
                    linkedHashMap.put("anchor_connection_type", "");
                }
                C20903316kG c20903316kGLJIILL14 = LJIILL();
                if (c20903316kGLJIILL14 != null && (iPKLinkBizDataServiceLJIIIZ4 = c20903316kGLJIILL14.LJIIIZ()) != null && iPKLinkBizDataServiceLJIIIZ4.g11()) {
                    linkedHashMap.put("is_rematch", ProfileManager.VERSION);
                }
                C20903316kG c20903316kGLJIILL15 = LJIILL();
                if ((c20903316kGLJIILL15 != null && (iPKLinkBizDataServiceLJIIIZ3 = c20903316kGLJIILL15.LJIIIZ()) != null && (c20881816gnBf2 = iPKLinkBizDataServiceLJIIIZ3.Bf()) != null && c20881816gnBf2.LIZIZ == 102) || ((c20903316kGLJIILL = LJIILL()) != null && (iPKLinkBizDataServiceLJIIIZ2 = c20903316kGLJIILL.LJIIIZ()) != null && (c20881816gnBf = iPKLinkBizDataServiceLJIIIZ2.Bf()) != null && c20881816gnBf.LIZIZ == 101)) {
                    linkedHashMap.put("is_random_match", ProfileManager.VERSION);
                }
            }
            C20903316kG c20903316kGLJIILL16 = LJIILL();
            if (c20903316kGLJIILL16 == null || !c20903316kGLJIILL16.LJFF()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_manager", obj);
            InterfaceC20912116lg interfaceC20912116lgLJIILIIL2 = LJIILIIL();
            if (interfaceC20912116lgLJIILIIL2 != null) {
                if (interfaceC20912116lgLJIILIIL2.ZS()) {
                    linkedHashMap.put("invite_mode", "compete");
                }
                if (interfaceC20912116lgLJIILIIL2.xf1()) {
                    linkedHashMap.put("invite_mode", "focus_gift");
                    IBattleConfigSetting iBattleConfigSettingXr02 = interfaceC20912116lgLJIILIIL2.Xr0();
                    if (iBattleConfigSettingXr02 != null && iBattleConfigSettingXr02.getSpecifyGiftConfig() != null) {
                        C268240AWl.LIZ(iBattleConfigSettingXr02.getSpecifyGiftConfig(), linkedHashMap);
                    }
                }
            }
            C20905416kb c20905416kbLJIILLIIL2 = LJIILLIIL();
            if (c20905416kbLJIILLIIL2 != null && (interfaceC20912116lgLJ = c20905416kbLJIILLIIL2.LJ()) != null && (iBattleConfigSettingXr0 = interfaceC20912116lgLJ.Xr0()) != null && iBattleConfigSettingXr0.getActivityMode() == IBattleConfigSetting.BattleActivityMode.ActivityMode_Season.ordinal()) {
                C20926216nx c20926216nxLJIIIZ2 = LJIIIZ();
                if (c20926216nxLJIIIZ2 != null && (str6 = c20926216nxLJIIIZ2.LJ) != null) {
                    str8 = str6;
                }
                linkedHashMap.put("pk_activity_type", str8);
            }
            if (interfaceC20905916kgLJII != null && interfaceC20905916kgLJII.getInviteType() == 13) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                linkedHashMap.put("if_strategy_invite", ProfileManager.VERSION);
            } else {
                linkedHashMap.put("if_strategy_invite", "0");
            }
            if (str2 != null && (mapLIZ = C0Q6H.LIZ(str2)) != null) {
                linkedHashMap.putAll(mapLIZ);
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
            c1148680ft9.LIZIZ(linkedHashMap);
            C20948816rb.LJI(c1148680ft9, iBattleAttachedInfo);
            C20936016pX c20936016pX = new C20936016pX();
            C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
            C20924216nd c20924216nd = new C20924216nd(c1611370rvQYP0);
            c20924216nd.LIZIZ("live_detail");
            c20924216nd.LIZJ("other");
            c20924216nd.LIZ("live");
            ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
            C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
            C20935816pV c20935816pV = new C20935816pV(c210257179oQR);
            c20935816pV.LJFF(strLIZLLL);
            c20935816pV.LJ(idString);
            c20935816pV.LIZLLL(jLJFF);
            c20935816pV.LJI(str3);
            c20935816pV.LIZ.LJ();
            ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
            C20903816kL c20903816kLLJIIIIZZ2 = LJIIIIZZ();
            if (c20903816kLLJIIIIZZ2 != null) {
                c20903816kLLJIIIIZZ2.LJIIL(c20936016pX);
            }
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_success", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public C20910016lL(InterfaceC20901816k1 interfaceC20901816k1, boolean z, IRoom iRoom, InterfaceC20897816jN interfaceC20897816jN) {
        IPKLinkBizDataService iPKLinkBizDataServiceM;
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = z;
        this.LIZJ = interfaceC20897816jN;
        this.LIZLLL = iRoom;
        if (interfaceC20901816k1 != null) {
            iPKLinkBizDataServiceM = interfaceC20901816k1.m();
        } else {
            iPKLinkBizDataServiceM = null;
        }
        this.LJFF = iPKLinkBizDataServiceM;
    }

    public final void LIZJ(Map<String, String> map, int i, IBattleSelfData iBattleSelfData, IBattleSelfSettingRate iBattleSelfSettingRate) {
        Integer numValueOf;
        if (i > 0 && i < 100 && iBattleSelfData != null) {
            C20903316kG c20903316kGLJIILL = LJIILL();
            if (c20903316kGLJIILL != null) {
                numValueOf = Integer.valueOf(c20903316kGLJIILL.LIZ());
            } else {
                numValueOf = null;
            }
            map.put("pk_time", String.valueOf(numValueOf));
            map.put("customize_pk_type", String.valueOf(i));
            map.put("like_exchange_rate", String.valueOf(iBattleSelfData.getPkLikeLevel()));
            map.put("giftvalue_exchange_rate", String.valueOf(iBattleSelfData.getPkGiftValueLevel()));
            map.put("giftuv_exchange_rate", String.valueOf(iBattleSelfData.getPkUVLevel()));
            map.put("ticket_exchange_rate", String.valueOf(iBattleSelfData.getPkTicketLevel()));
            if (iBattleSelfSettingRate != null) {
                map.put("membership_exchange_rate", String.valueOf(iBattleSelfSettingRate.getPkVIPRate()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map LJIJJLI(int r13, com.bytedance.android.livesdk.link.model.IBattleConfigSetting r14, long r15, long r17, X.C20926616o1 r19) {
        /*
            Method dump skipped, instructions count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20910016lL.LJIJJLI(int, com.bytedance.android.livesdk.link.model.IBattleConfigSetting, long, long, X.16o1):java.util.Map");
    }
}
