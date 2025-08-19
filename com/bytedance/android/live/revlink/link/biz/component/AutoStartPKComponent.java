package com.bytedance.android.live.revlink.link.biz.component;

import X.AnonymousClass1768;
import X.C0QCX;
import X.C17AR;
import X.C20523015Cf;
import X.C20894116im;
import X.C20900316jm;
import X.C20915116mA;
import X.C20915416mD;
import X.C20918116me;
import X.C20918316mg;
import X.C20918416mh;
import X.C20918816ml;
import X.C20923616nX;
import X.C20926716o2;
import X.C20927116o6;
import X.C20928616oL;
import X.C20941616qR;
import X.C21223317um;
import X.C21244217y9;
import X.C408820Ftl;
import X.InterfaceC20888816hv;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20919716mu;
import com.bytedance.android.live.revlink.impl.mergepk.params.BattleInviteType;
import com.bytedance.android.live.revlink.impl.mergepk.params.LinkmicBizType;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.link.infra.rtcbiz.RTCAdvanceManagerService;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AutoStartPKComponent implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final C20894116im b;
    public final RTCAdvanceManagerService c;
    public final InterfaceC20919716mu d;
    public final String e;
    public boolean f;
    public int g;
    public long h;
    public final CompositeDisposable i;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.e;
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
        this.i.clear();
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        boolean z;
        int iOrdinal;
        C20941616qR c20941616qRLJJIJIL = C20900316jm.LJJIJIL(this);
        if (c20941616qRLJJIJIL != null && c20941616qRLJJIJIL.LJJIIJZLJL == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C21223317um.LIZJ(4, C20523015Cf.LIZ(this), "return for peak to link", null);
            return;
        }
        C20941616qR c20941616qRLJJIJIL2 = C20900316jm.LJJIJIL(this);
        if (c20941616qRLJJIJIL2 != null && c20941616qRLJJIJIL2.LJIJJLI) {
            C21223317um.LIZJ(4, C20523015Cf.LIZ(this), "return for is starter", null);
            return;
        }
        C20941616qR c20941616qRLJJIJIL3 = C20900316jm.LJJIJIL(this);
        if (c20941616qRLJJIJIL3 != null) {
            iOrdinal = c20941616qRLJJIJIL3.LJIIIIZZ;
        } else {
            iOrdinal = BizType.None.ordinal();
        }
        this.g = iOrdinal;
        LIZ();
        DisposableKt.bind(C20900316jm.LJJIIZ(this).LJ(new AutoStartPKComponent$attach$1(this)), this.i);
        if (((CopyOnWriteArrayList) C20900316jm.LJJIIZ(this).LJ).size() >= 2 && !this.f) {
            this.f = true;
            LIZ();
        }
        DisposableKt.bind(C17AR.LJIIIIZZ(this.c.f, new AutoStartPKComponent$attach$2(this)), this.i);
    }

    public final void LIZ() {
        C20941616qR c20941616qRLJJIJIL;
        String str;
        boolean z;
        long jLJ;
        IVoteSetting iVoteSetting;
        ISpecifyGiftConfig specifyGiftConfig;
        IBattleShellConfig shellConfig;
        boolean z2;
        String str2;
        String strLIZ;
        String activityId;
        C20926716o2 c20926716o2;
        IBattleConfigSetting iBattleConfigSetting;
        Integer numValueOf;
        Integer numValueOf2;
        IBattleConfigSetting iBattleConfigSetting2;
        IBattleConfigSetting iBattleConfigSetting3;
        IBattleConfigSetting iBattleConfigSetting4;
        C20941616qR c20941616qRLJJIJIL2;
        String strLIZ2 = C20523015Cf.LIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleAutoStartBattle with bizType: ");
        sb.append(this.g);
        sb.append(",  hasAllJoinChannel: ");
        sb.append(this.f);
        sb.append(", context.channelID: ");
        sb.append(this.a.getChannelID());
        sb.append(", receivedReplyChannelID: ");
        sb.append(this.h);
        C21223317um.LIZJ(4, strLIZ2, StringBuilderCache.release(sb), null);
        int i = this.g;
        BizType bizType = BizType.PK;
        if (i != bizType.ordinal() && this.g != BizType.OpenGame.ordinal()) {
            return;
        }
        if (this.h != this.a.getChannelID() && !this.f) {
            return;
        }
        int i2 = this.g;
        if (i2 == bizType.ordinal()) {
            C20941616qR c20941616qRLJJIJIL3 = C20900316jm.LJJIJIL(this);
            if (c20941616qRLJJIJIL3 != null && c20941616qRLJJIJIL3.LJJIIJZLJL == 2) {
                z = true;
                jLJ = AnonymousClass1768.LJ();
            } else {
                z = false;
                C20941616qR c20941616qRLJJIJIL4 = C20900316jm.LJJIJIL(this);
                if (c20941616qRLJJIJIL4 != null) {
                    jLJ = c20941616qRLJJIJIL4.LJJII;
                } else {
                    jLJ = 300;
                }
            }
            if (z && (c20941616qRLJJIJIL2 = C20900316jm.LJJIJIL(this)) != null) {
                iVoteSetting = c20941616qRLJJIJIL2.LJJIIZ;
            } else {
                iVoteSetting = null;
            }
            C20941616qR c20941616qRLJJIJIL5 = C20900316jm.LJJIJIL(this);
            if (c20941616qRLJJIJIL5 != null && (iBattleConfigSetting4 = c20941616qRLJJIJIL5.LJJIL) != null) {
                specifyGiftConfig = iBattleConfigSetting4.getSpecifyGiftConfig();
            } else {
                specifyGiftConfig = null;
            }
            C20941616qR c20941616qRLJJIJIL6 = C20900316jm.LJJIJIL(this);
            if (c20941616qRLJJIJIL6 != null && (iBattleConfigSetting3 = c20941616qRLJJIJIL6.LJJIL) != null) {
                shellConfig = iBattleConfigSetting3.getShellConfig();
            } else {
                shellConfig = null;
            }
            C20941616qR c20941616qRLJJIJIL7 = C20900316jm.LJJIJIL(this);
            if (c20941616qRLJJIJIL7 != null && (iBattleConfigSetting2 = c20941616qRLJJIJIL7.LJJIL) != null && iBattleConfigSetting2.getModType() == PkBaseDataContext.PKModType.SeasonRank.getType()) {
                z2 = true;
            } else {
                z2 = false;
            }
            BattleInviteType battleInviteType = BattleInviteType.UNKNOWN;
            C20941616qR c20941616qRLJJIJIL8 = C20900316jm.LJJIJIL(this);
            if (c20941616qRLJJIJIL8 == null || (str2 = c20941616qRLJJIJIL8.LJJIII) == null) {
                str2 = "";
            }
            if (!C0QCX.LIZ.LIZ()) {
                strLIZ = "";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C20900316jm.LIZLLL(this).getChannelId());
                C20941616qR c20941616qRLJJIJIL9 = C20900316jm.LJJIJIL(this);
                if (c20941616qRLJJIJIL9 != null) {
                    numValueOf = Integer.valueOf(c20941616qRLJJIJIL9.LJJII);
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                sb2.append('0');
                C20941616qR c20941616qRLJJIJIL10 = C20900316jm.LJJIJIL(this);
                if (c20941616qRLJJIJIL10 != null) {
                    numValueOf2 = Integer.valueOf(c20941616qRLJJIJIL10.LIZLLL);
                } else {
                    numValueOf2 = null;
                }
                sb2.append(numValueOf2);
                strLIZ = C21244217y9.LIZ(StringBuilderCache.release(sb2));
            }
            C20927116o6 c20927116o6 = new C20927116o6(jLJ, 7, null, battleInviteType, str2, strLIZ, null, null, 452);
            C20941616qR c20941616qRLJJIJIL11 = C20900316jm.LJJIJIL(this);
            if (c20941616qRLJJIJIL11 == null || (iBattleConfigSetting = c20941616qRLJJIJIL11.LJJIL) == null || (activityId = iBattleConfigSetting.getActivityId()) == null) {
                activityId = "";
            }
            if (activityId.length() > 0) {
                c20926716o2 = new C20926716o2(c20927116o6, new C20915416mD(activityId), "FlexActivityPk");
            } else if (iVoteSetting != null) {
                c20926716o2 = new C20926716o2(c20927116o6, new C20918416mh(7, iVoteSetting), "Vote");
            } else if (specifyGiftConfig != null) {
                c20926716o2 = new C20926716o2(c20927116o6, new C20918316mg(7, PlayMode.PERSONAL_PK, specifyGiftConfig), "SpecifyGiftPk");
            } else if (shellConfig != null) {
                c20926716o2 = new C20926716o2(c20927116o6, new C20918116me(7, PlayMode.PERSONAL_PK, shellConfig), "ShellPk");
            } else if (z2) {
                c20926716o2 = new C20926716o2(c20927116o6, C20915116mA.LIZIZ, "SeasonRank");
            } else {
                c20926716o2 = new C20926716o2(c20927116o6, new C20918816ml(7, PlayMode.PERSONAL_PK), "NormalPk");
            }
            HashMap map = new HashMap();
            C408820Ftl c408820FtlLIZ = this.d.LIZ();
            if (c408820FtlLIZ != null && c408820FtlLIZ.LIZIZ == this.a.getChannelID()) {
                Map<String, String> mapEmptyMap = c408820FtlLIZ.LIZJ;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                map.putAll(mapEmptyMap);
            }
            PkAnchorLauncher pkAnchorLauncher = this.b.h.i.l;
            if (pkAnchorLauncher != null) {
                pkAnchorLauncher.LJ(c20926716o2, null, map);
            }
        } else if (i2 == BizType.OpenGame.ordinal() && (c20941616qRLJJIJIL = C20900316jm.LJJIJIL(this)) != null && (str = c20941616qRLJJIJIL.LJJIIZI) != null && str.length() != 0) {
            C20923616nX c20923616nX = new C20923616nX(0, LinkmicBizType.LinkmicBizTypeOpenGame, str, false, 57);
            PkAnchorLauncher pkAnchorLauncher2 = this.b.h.i.l;
            if (pkAnchorLauncher2 != null) {
                pkAnchorLauncher2.LIZJ(new C20928616oL(c20923616nX, "switch_scene_bizStart"));
            }
        }
        this.g = BizType.None.ordinal();
    }

    public AutoStartPKComponent(InterfaceC20900716jq context, C20894116im pkContextHolder, RTCAdvanceManagerService rtcAdvanceManagerService, InterfaceC20919716mu dynamicInfoService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkContextHolder, "pkContextHolder");
        Intrinsics.checkNotNullParameter(rtcAdvanceManagerService, "rtcAdvanceManagerService");
        Intrinsics.checkNotNullParameter(dynamicInfoService, "dynamicInfoService");
        this.a = context;
        this.b = pkContextHolder;
        this.c = rtcAdvanceManagerService;
        this.d = dynamicInfoService;
        this.e = "AutoStartPKComponent";
        this.g = BizType.None.ordinal();
        this.i = new CompositeDisposable();
    }
}
