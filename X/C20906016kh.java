package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS33S1300000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBreakthroughConfig;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16kh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20906016kh implements InterfaceC20873516fS {
    public final InterfaceC20901816k1 a;
    public final InterfaceC1487320ohL b;
    public Disposable c;

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    public final C20906116ki LJ() {
        InterfaceC1162704Zy<? extends C20906116ki> interfaceC1162704ZyLJLLLL;
        InterfaceC20893416if interfaceC20893416ifLLLLLLZZ = this.a.LLLLLLZZ();
        if (interfaceC20893416ifLLLLLLZZ != null && (interfaceC1162704ZyLJLLLL = interfaceC20893416ifLLLLLLZZ.LJLLLL()) != null) {
            return interfaceC1162704ZyLJLLLL.getValue();
        }
        return null;
    }

    public final void LIZLLL(Map<String, String> logMap) {
        boolean z;
        String str;
        String mvpAnchorId;
        String string;
        IBreakthroughConfig breakthroughConfig;
        List<IBreakthroughConfig.IStage> stages;
        int size;
        String string2;
        IBreakthroughConfig breakthroughConfig2;
        List<IBreakthroughConfig.IStage> stages2;
        IBreakthroughConfig.IStage iStage;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL != null && interfaceC20912116lgLJJL.XW0() != null) {
            IBreakthroughInfo iBreakthroughInfoXW0 = interfaceC20912116lgLJJL.XW0();
            if (iBreakthroughInfoXW0 != null && iBreakthroughInfoXW0.getState() == 1) {
                z = true;
            } else {
                z = false;
            }
            String str2 = ProfileManager.VERSION;
            String str3 = "0";
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            logMap.put("is_finish", str);
            if (!z) {
                logMap.put("finish_level", String.valueOf(interfaceC20912116lgLJJL.lM()));
            } else {
                IBreakthroughInfo iBreakthroughInfoXW02 = interfaceC20912116lgLJJL.XW0();
                String idString = null;
                if (iBreakthroughInfoXW02 != null) {
                    mvpAnchorId = iBreakthroughInfoXW02.getMvpAnchorId();
                } else {
                    mvpAnchorId = null;
                }
                IBaseUser owner = this.b.getRoomContext().sF0().getOwner();
                if (owner != null) {
                    idString = owner.getIdString();
                }
                if (!Intrinsics.areEqual(mvpAnchorId, idString)) {
                    str2 = "0";
                }
                logMap.put("is_mvp", str2);
            }
            IBattleConfigSetting iBattleConfigSettingXr0 = interfaceC20912116lgLJJL.Xr0();
            if (iBattleConfigSettingXr0 != null && (breakthroughConfig = iBattleConfigSettingXr0.getBreakthroughConfig()) != null && (stages = breakthroughConfig.getStages()) != null && (size = stages.size()) > 0) {
                IBattleConfigSetting iBattleConfigSettingXr02 = interfaceC20912116lgLJJL.Xr0();
                if (iBattleConfigSettingXr02 == null || (breakthroughConfig2 = iBattleConfigSettingXr02.getBreakthroughConfig()) == null || (stages2 = breakthroughConfig2.getStages()) == null || (iStage = stages2.get(size - 1)) == null || (string2 = Long.valueOf(iStage.getTargetScore()).toString()) == null) {
                    string2 = "0";
                }
                logMap.put("pve_target_value", string2);
            }
            IBreakthroughInfo iBreakthroughInfoXW03 = interfaceC20912116lgLJJL.XW0();
            if (iBreakthroughInfoXW03 != null && (string = Long.valueOf(iBreakthroughInfoXW03.getTotalScore()).toString()) != null) {
                str3 = string;
            }
            logMap.put("pve_actual_value", str3);
        }
    }

    public C20906016kh(C20900616jp linkInstanceService, InterfaceC1487320ohL roomService) {
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        this.a = linkInstanceService;
        this.b = roomService;
    }

    public final void LIZ(IBattleAttachedInfo iBattleAttachedInfo, IClientAttachedInfo iClientAttachedInfo, String str) {
        C20906116ki c20906116kiLJ = LJ();
        if (c20906116kiLJ != null) {
            if (c20906116kiLJ.LIZ() || c20906116kiLJ.LJIIIIZZ) {
                C20906116ki c20906116kiLJ2 = LJ();
                if (c20906116kiLJ2 != null && c20906116kiLJ2.LIZ()) {
                    Scheduler schedulerComputation = Schedulers.computation();
                    Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
                    Observable<Long> observableTimer = Observable.timer(2, TimeUnit.MILLISECONDS, schedulerComputation);
                    Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    this.c = observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS33S1300000_43(this, iClientAttachedInfo, str, iBattleAttachedInfo, 1), 625));
                    return;
                }
                LJFF(iBattleAttachedInfo, iClientAttachedInfo, str);
                C20926216nx c20926216nxLJJ = C20900316jm.LJJ(this);
                c20926216nxLJJ.getClass();
                c20926216nxLJJ.LIZLLL = "";
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x02bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.android.livesdk.link.model.IBattleAttachedInfo r19, com.bytedance.android.livesdk.link.model.IClientAttachedInfo r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20906016kh.LJFF(com.bytedance.android.livesdk.link.model.IBattleAttachedInfo, com.bytedance.android.livesdk.link.model.IClientAttachedInfo, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(long r11, com.bytedance.android.livesdk.link.model.IMultiAnchorExtra r13, com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkMultiDataContext r14, long r15, int r17) {
        /*
            Method dump skipped, instructions count: 603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20906016kh.LJI(long, com.bytedance.android.livesdk.link.model.IMultiAnchorExtra, com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkMultiDataContext, long, int):void");
    }
}
