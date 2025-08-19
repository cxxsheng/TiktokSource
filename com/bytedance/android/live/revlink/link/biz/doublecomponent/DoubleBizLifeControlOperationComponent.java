package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.AbstractC20894516iq;
import X.AbstractC20930516oe;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C14R4;
import X.C17AR;
import X.C20863616dr;
import X.C20864816e3;
import X.C20887916hm;
import X.C20891616iN;
import X.C20895516j0;
import X.C20900016jj;
import X.C20900316jm;
import X.C20903816kL;
import X.C20905316ka;
import X.C20905416kb;
import X.C20910016lL;
import X.C20931516oo;
import X.C20935816pV;
import X.C20936016pX;
import X.C20939316q4;
import X.C20958016t5;
import X.C20959516tK;
import X.C20962216tl;
import X.C21000516zw;
import X.C21000716zy;
import X.C210257179o;
import X.C21198317qk;
import X.C316830CNi;
import X.C317130COm;
import X.C658270Pl8;
import X.InterfaceC1487320ohL;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import X.InterfaceC20888816hv;
import X.InterfaceC20894716is;
import X.InterfaceC20896516jA;
import X.InterfaceC20897816jN;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20905216kZ;
import X.InterfaceC20906416kl;
import X.InterfaceC20910516lQ;
import X.InterfaceC20912116lg;
import X.InterfaceC20920216mz;
import X.InterfaceC20923716nY;
import X.InterfaceC20938116ps;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAnchorDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class DoubleBizLifeControlOperationComponent implements InterfaceC20888816hv {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f6140m = 0;
    public final InterfaceC20900716jq a;
    public final InterfaceC20896516jA b;
    public final InterfaceC20923716nY c;
    public final C20891616iN d;
    public final C20895516j0 e;
    public final InterfaceC1487320ohL f;
    public final InterfaceC20897816jN g;
    public final DoublePKLaunchComponent h;
    public final DoubleRoomStateComponent i;
    public final String j;
    public final CompositeDisposable k;
    public boolean l;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.j;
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
        this.k.clear();
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        DisposableKt.bind(C17AR.LJFF(this.a.mj0().LIZ(), new DoubleBizLifeControlOperationComponent$attach$1(this)), this.k);
    }

    public final void LJ() {
        LiveData<AbstractC20930516oe> liveDataN61;
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL != null && (liveDataN61 = interfaceC20912116lgLJJL.n61()) != null && liveDataN61.getValue() != null) {
            if (this.f.getRoomContext().sF0().isLiveTypeAudio() && !C21000716zy.LIZ.LIZJ()) {
                this.a.mj0().LJIIL(new AObjectS332S0100000_43(this, 355));
                return;
            }
            InterfaceC20906416kl interfaceC20906416klLJJJ = C20900316jm.LJJJ(this);
            if (interfaceC20906416klLJJJ == null) {
                return;
            }
            interfaceC20906416klLJJJ.mf(0, -1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII() {
        /*
            r22 = this;
            r2 = r22
            X.16j0 r6 = r2.e
            com.bytedance.android.live.revlink.link.biz.doublecomponent.DoubleRoomStateComponent r9 = r2.i
            X.16iN r0 = r9.f
            com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAnchorDataContext r0 = r0.g
            com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext r10 = r0.el1()
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext r1 = r10.l
            int r0 = r10.f6083m
            r3 = 0
            r11 = 1
            if (r0 != r11) goto L9e
            X.16kG r0 = X.C20900316jm.LJJLIIIIJ(r9)
            int r0 = r0.LIZ()
            if (r0 <= 0) goto L9e
            X.16kG r0 = X.C20900316jm.LJJLIIIIJ(r9)
            int r0 = r0.LIZ()
            int r0 = r0 * 1000
            long r4 = (long) r0
            long r0 = r1.U
            long r4 = r4 + r0
            long r7 = java.lang.System.currentTimeMillis()
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r0 <= 0) goto L9c
            r1 = 1
        L37:
            boolean r0 = r10.x
            if (r0 == 0) goto L8d
            X.16j0 r0 = r9.d
            boolean r0 = r0.h
            if (r0 == 0) goto L9e
            com.bytedance.android.live.revlink.link.domain.anchorimpl.DoubleRematchType r1 = com.bytedance.android.live.revlink.link.domain.anchorimpl.DoubleRematchType.Anchor
        L43:
            r6.getClass()
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r6.i = r1
            X.16j0 r0 = r2.e
            com.bytedance.android.live.revlink.link.domain.anchorimpl.DoubleRematchType r1 = r0.i
            com.bytedance.android.live.revlink.link.domain.anchorimpl.DoubleRematchType r0 = com.bytedance.android.live.revlink.link.domain.anchorimpl.DoubleRematchType.None
            if (r1 == r0) goto L56
            r3 = 1
        L56:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r3)
            r13 = 0
            r20 = 0
            r21 = 2044(0x7fc, float:2.864E-42)
            r14 = r13
            r15 = r13
            r16 = r13
            r17 = r13
            r18 = r13
            r19 = r13
            X.17Fq r1 = X.C21041417Fp.LIZ(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            X.16jA r0 = r2.b
            com.bytedance.ies.sdk.widgets.NextLiveData r0 = r0.cm0()
            r0.setValue(r1)
            X.16jz r0 = r2.getContext()
            X.16hw r0 = r0.LLJJIJIL()
            r0.Lo(r1)
            X.16jA r0 = r2.b
            com.bytedance.ies.sdk.widgets.NextLiveData r1 = r0.pO()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.setValue(r0)
            return
        L8d:
            if (r1 == 0) goto L9e
            int r0 = X.AnonymousClass1768.LJIILJJIL()
            if (r0 == r11) goto L9e
            X.16j0 r0 = r9.d
            r0.h = r3
            com.bytedance.android.live.revlink.link.domain.anchorimpl.DoubleRematchType r1 = com.bytedance.android.live.revlink.link.domain.anchorimpl.DoubleRematchType.Guest
            goto L43
        L9c:
            r1 = 0
            goto L37
        L9e:
            com.bytedance.android.live.revlink.link.domain.anchorimpl.DoubleRematchType r1 = com.bytedance.android.live.revlink.link.domain.anchorimpl.DoubleRematchType.None
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.doublecomponent.DoubleBizLifeControlOperationComponent.LJII():void");
    }

    public final void LIZJ(final String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "cut_short_pk")) {
            this.h.k80(true, 0, false, false);
        } else {
            LJI("onCloseEvent", new AbstractC20894516iq(event) { // from class: X.16ir
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("CloseEvent", event);
                    Intrinsics.checkNotNullParameter(event, "source");
                }
            });
        }
    }

    public final void LIZ(String reqSrc) {
        C20962216tl c20962216tlEm0;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        LinkState value = this.e.a.getValue();
        LinkState linkState = LinkState.FINISH;
        if (value == linkState) {
            return;
        }
        this.e.a.setValue(linkState);
        InterfaceC20920216mz interfaceC20920216mzLJZ = this.a.LJZ();
        if (interfaceC20920216mzLJZ != null && (c20962216tlEm0 = interfaceC20920216mzLJZ.em0()) != null) {
            c20962216tlEm0.LIZJ(new C20931516oo(1, reqSrc, this.a.getChannelID(), C20863616dr.LIZ(((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getMultiInteractMode(), 2) ? 1 : 0));
        }
    }

    public final void LJFF(String reqSrc) {
        boolean zBooleanValue;
        C316830CNi c316830CNiCreateRtcData;
        C316830CNi c316830CNiCreateRtcData2;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        Boolean value = this.b.zN0().getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C317130COm c317130COmUQ0 = ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).UQ0();
        if (c317130COmUQ0 != null && c317130COmUQ0.LIZ() && zBooleanValue && !Intrinsics.areEqual(reqSrc, "rtc_start_error")) {
            C20887916hm c20887916hm = C20887916hm.LIZ;
            c20887916hm.getClass();
            ReadOnlyProperty readOnlyProperty = C20887916hm.LJII;
            KProperty<?>[] kPropertyArr = C20887916hm.LIZIZ;
            if (((Boolean) readOnlyProperty.getValue(c20887916hm, kPropertyArr[5])).booleanValue()) {
                InterfaceC20923716nY interfaceC20923716nY = this.c;
                String strLIZJ = C20900316jm.LJJLIIIIJ(this).LIZJ();
                if (!((Boolean) C20887916hm.LJIIIIZZ.getValue(c20887916hm, kPropertyArr[6])).booleanValue()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    Iterator it = ((ArrayList) this.c.LJJIFFI().LIZJ()).iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).sd0(str)) {
                            arrayList.add(str);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        C20939316q4 c20939316q4LJJJJI = C20900316jm.LJJJJI(this);
                        c20939316q4LJJJJI.getClass();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("invalid_link_ids", arrayList);
                        c20939316q4LJJJJI.LIZ(linkedHashMap);
                        c20939316q4LJJJJI.LJJJJIZL("invalid_link_ids_when_stop_pk_rtc", linkedHashMap);
                    }
                }
                interfaceC20923716nY.LJLLLLLL(true, strLIZJ, arrayList);
            }
            this.c.LLILZ();
            if (C21000516zw.LIZ.LIZ() && (c316830CNiCreateRtcData2 = this.c.createRtcData()) != null) {
                c316830CNiCreateRtcData2.LIZIZ = false;
                c316830CNiCreateRtcData2.LJ = true;
                InterfaceC20923716nY interfaceC20923716nY2 = this.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pkSkipStopEngine_");
                sb.append(reqSrc);
                interfaceC20923716nY2.LLIIZ(c316830CNiCreateRtcData2, StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        InterfaceC20923716nY interfaceC20923716nY3 = this.c;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("crossRoomStop reqSrc = ");
        sb2.append(reqSrc);
        interfaceC20923716nY3.LJZL(StringBuilderCache.release(sb2), false);
        if (!C21000516zw.LIZ.LIZ() || (c316830CNiCreateRtcData = this.c.createRtcData()) == null) {
            return;
        }
        c316830CNiCreateRtcData.LJ = false;
        InterfaceC20923716nY interfaceC20923716nY4 = this.c;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("pkStopEngine_");
        sb3.append(reqSrc);
        interfaceC20923716nY4.LLIIZ(c316830CNiCreateRtcData, StringBuilderCache.release(sb3));
    }

    public final void LIZLLL(boolean z) {
        boolean z2;
        Integer numValueOf;
        Long lValueOf;
        Map<String, String> mapKj0;
        boolean z3;
        long jLJFF;
        String strLJIIZILJ;
        String strLJFF;
        String str;
        long j;
        IBattleConfigSetting iBattleConfigSettingXr0;
        String voteDes;
        long jLIZLLL;
        C14R4 c14r4LIZJ;
        C20903816kL c20903816kLLJIIIIZZ;
        int i;
        InterfaceC20910516lQ battleSettings;
        AbstractC20930516oe abstractC20930516oeOv0;
        if (this.l) {
            return;
        }
        C20895516j0 c20895516j0 = this.e;
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL != null && (abstractC20930516oeOv0 = interfaceC20912116lgLJJL.Ov0()) != null && abstractC20930516oeOv0.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        c20895516j0.b = Boolean.valueOf(z2);
        this.e.e = this.g.getPkService().getInviteMode();
        C20895516j0 c20895516j02 = this.e;
        InterfaceC20912116lg interfaceC20912116lgLJJL2 = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL2 != null) {
            numValueOf = Integer.valueOf(interfaceC20912116lgLJJL2.ql0());
        } else {
            numValueOf = null;
        }
        c20895516j02.c = numValueOf;
        C20895516j0 c20895516j03 = this.e;
        InterfaceC20912116lg interfaceC20912116lgLJJL3 = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL3 != null && (battleSettings = interfaceC20912116lgLJJL3.getBattleSettings()) != null) {
            lValueOf = Long.valueOf(battleSettings.getDuration());
        } else {
            lValueOf = null;
        }
        c20895516j03.d = lValueOf;
        C20895516j0 c20895516j04 = this.e;
        InterfaceC20912116lg interfaceC20912116lgLJJL4 = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL4 != null) {
            mapKj0 = interfaceC20912116lgLJJL4.kj0();
        } else {
            mapKj0 = null;
        }
        c20895516j04.f = mapKj0;
        PkDoubleDataContext pkDoubleDataContextEl1 = this.d.g.el1();
        pkDoubleDataContextEl1.x = true;
        pkDoubleDataContextEl1.z = z;
        if (C20864816e3.LIZ()) {
            pkDoubleDataContextEl1.E = "active";
        }
        PkBaseDataContext pkBaseDataContext = this.d.g.el1().l;
        PkDoubleAnchorDataContext pkDoubleAnchorDataContext = this.d.g;
        AbstractC20930516oe abstractC20930516oeOv02 = pkBaseDataContext.Ov0();
        abstractC20930516oeOv02.getClass();
        if (abstractC20930516oeOv02 instanceof C20958016t5) {
            if (z) {
                i = 11;
            } else {
                i = 0;
            }
            pkDoubleAnchorDataContext.k80(true, i, false, z);
        } else {
            AbstractC20930516oe abstractC20930516oeOv03 = pkBaseDataContext.Ov0();
            abstractC20930516oeOv03.getClass();
            if (abstractC20930516oeOv03 instanceof C20959516tK) {
                C20910016lL c20910016lL = this.e.j;
                C20903816kL c20903816kLLJIIIIZZ2 = c20910016lL.LJIIIIZZ();
                if (c20903816kLLJIIIIZZ2 != null && c20903816kLLJIIIIZZ2.LJIIIIZZ() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3 && (c20903816kLLJIIIIZZ = c20910016lL.LJIIIIZZ()) != null) {
                    jLJFF = c20903816kLLJIIIIZZ.LJFF();
                } else {
                    jLJFF = 0;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C20900016jj c20900016jjLJIIZILJ = c20910016lL.LJIIZILJ();
                if (c20900016jjLJIIZILJ == null) {
                    strLJIIZILJ = "";
                } else {
                    strLJIIZILJ = c20900016jjLJIIZILJ.LJIIZILJ();
                }
                linkedHashMap.put("room_status", strLJIIZILJ);
                linkedHashMap.put("anchor_connect_status", "2");
                C20900016jj c20900016jjLJIIZILJ2 = c20910016lL.LJIIZILJ();
                if (c20900016jjLJIIZILJ2 == null) {
                    strLJFF = "";
                } else {
                    strLJFF = c20900016jjLJIIZILJ2.LJFF();
                }
                linkedHashMap.put("invite_mode", strLJFF);
                if (c20910016lL.LJIILLIIL() != null && C20905416kb.LIZIZ()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("is_with_audience", str);
                if (c20910016lL.LJIILLIIL() != null && (c14r4LIZJ = C20905316ka.LIZJ()) != null) {
                    j = c14r4LIZJ.LJ;
                } else {
                    j = 0;
                }
                if (j == 0 && c20910016lL.LJIILLIIL() != null && C20905416kb.LIZIZ()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (c20910016lL.LJIILLIIL() != null) {
                        jLIZLLL = C20905416kb.LIZLLL();
                    } else {
                        jLIZLLL = 0;
                    }
                    j = (jCurrentTimeMillis - jLIZLLL) / 1000;
                }
                linkedHashMap.put("audience_time", String.valueOf(j));
                if (pkBaseDataContext.pB0() == PkBaseDataContext.PKModType.Vote) {
                    linkedHashMap.put("invite_mode", "vote");
                    IVoteSetting voteSetting = pkBaseDataContext.getVoteSetting();
                    if (voteSetting != null && voteSetting.getVoteDes() != null) {
                        IVoteSetting voteSetting2 = pkBaseDataContext.getVoteSetting();
                        if (voteSetting2 == null || (voteDes = voteSetting2.getVoteDes()) == null) {
                            voteDes = "";
                        }
                        linkedHashMap.put("theme", voteDes);
                    }
                }
                if (pkBaseDataContext.Xr0() != null && (iBattleConfigSettingXr0 = pkBaseDataContext.Xr0()) != null && iBattleConfigSettingXr0.getModType() == PkBaseDataContext.PKModType.BreakThrough.getType()) {
                    linkedHashMap.put("room_status", "pve");
                    linkedHashMap.put("invite_mode", "cooperation");
                }
                linkedHashMap.put("connection_sub_type", "");
                String strValueOf = String.valueOf((System.currentTimeMillis() - pkBaseDataContext.V) / 1000);
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                C20936016pX c20936016pX = new C20936016pX();
                C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
                C20935816pV c20935816pV = new C20935816pV(c210257179oQR);
                c20935816pV.LIZLLL(jLJFF);
                c20935816pV.LIZJ("disconnect");
                c20935816pV.LIZ(strValueOf);
                ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
                C20903816kL c20903816kLLJIIIIZZ3 = c20910016lL.LJIIIIZZ();
                if (c20903816kLLJIIIIZZ3 != null) {
                    c20903816kLLJIIIIZZ3.LJIIL(c20936016pX);
                }
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("punish_end", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                }
            }
            LIZ("finish_pk");
            C21198317qk.LIZ(R.string.__res_0x7f119b1c, 0);
        }
        this.a.mj0().LJII();
        InterfaceC20906416kl interfaceC20906416klLJJJ = C20900316jm.LJJJ(this);
        if (interfaceC20906416klLJJJ != null) {
            interfaceC20906416klLJJJ.W1();
        }
    }

    public final void LJI(String reqSrc, AbstractC20894516iq source) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        Intrinsics.checkNotNullParameter(source, "source");
        LJFF(reqSrc);
        InterfaceC20894716is interfaceC20894716isLLLLLJLJLL = getLinkInstanceService().LLLLLJLJLL();
        if (interfaceC20894716isLLLLLJLJLL != null) {
            interfaceC20894716isLLLLLJLJLL.S81(source);
        }
        LJII();
    }

    public DoubleBizLifeControlOperationComponent(InterfaceC20900716jq context, InterfaceC20896516jA linkInternalDataSet, InterfaceC20923716nY rtcManager, C20891616iN dataContextHolder, C20895516j0 bizDataContext, InterfaceC1487320ohL roomService, InterfaceC20897816jN internalLinkService, DoublePKLaunchComponent pkLaunchComponent, DoubleRoomStateComponent roomStateComponent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(linkInternalDataSet, "linkInternalDataSet");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(dataContextHolder, "dataContextHolder");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(internalLinkService, "internalLinkService");
        Intrinsics.checkNotNullParameter(pkLaunchComponent, "pkLaunchComponent");
        Intrinsics.checkNotNullParameter(roomStateComponent, "roomStateComponent");
        this.a = context;
        this.b = linkInternalDataSet;
        this.c = rtcManager;
        this.d = dataContextHolder;
        this.e = bizDataContext;
        this.f = roomService;
        this.g = internalLinkService;
        this.h = pkLaunchComponent;
        this.i = roomStateComponent;
        this.j = "DoubleBizLifeControlOperationComponent";
        this.k = new CompositeDisposable();
    }
}
