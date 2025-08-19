package com.bytedance.android.live.revlink.impl.mergepk.pkdouble;

import X.AbstractC20915216mB;
import X.AbstractC20930516oe;
import X.AnonymousClass1743;
import X.C0QCX;
import X.C1627510sLS;
import X.C173U;
import X.C20889616i3;
import X.C20892516iW;
import X.C20900016jj;
import X.C20900116jk;
import X.C20903316kG;
import X.C20905416kb;
import X.C20910016lL;
import X.C20914416m3;
import X.C20915316mC;
import X.C20915516mE;
import X.C20916116mK;
import X.C20918016md;
import X.C20918316mg;
import X.C20918416mh;
import X.C20924616nh;
import X.C20926616o1;
import X.C20926716o2;
import X.C20927116o6;
import X.C20939916qA;
import X.C20982316x0;
import X.C21223317um;
import X.C21244217y9;
import X.InterfaceC1638720sdX;
import X.InterfaceC20889516i2;
import X.InterfaceC20900716jq;
import X.InterfaceC20901816k1;
import X.InterfaceC20910516lQ;
import X.InterfaceC20912416lj;
import X.InterfaceC20914916m8;
import X.InterfaceC20915016m9;
import X.InterfaceC20919616mt;
import X.InterfaceC20920916n6;
import X.InterfaceC20938316pu;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.revlink.impl.mergepk.params.BattleInviteType;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ICustomConfig;
import com.bytedance.android.livesdk.link.model.ILinkerLinkedListChangeContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PkDoubleAnchorDataContext extends C1627510sLS implements InterfaceC20912416lj, InterfaceC20914916m8, InterfaceC20889516i2 {
    public final C20892516iW b;
    public final InterfaceC20901816k1 c;
    public final InterfaceC20900716jq d;
    public final CompositeDisposable e;
    public final PkDoubleDataContext f;
    public boolean g;
    public final boolean h;
    public final boolean i;
    public boolean j;
    public boolean k;

    public static final PkDoubleDataContext bl1(PkDoubleDataContext pkDoubleDataContext) {
        return pkDoubleDataContext;
    }

    public static /* synthetic */ PkDoubleDataContext pl1(PkDoubleDataContext pkDoubleDataContext) {
        bl1(pkDoubleDataContext);
        return pkDoubleDataContext;
    }

    public void LIZIZ() {
    }

    public void lC() {
    }

    public final PkDoubleDataContext el1() {
        return this.f;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public InterfaceC20900716jq getContext() {
        return this.d;
    }

    public final C20892516iW jl1() {
        return this.b;
    }

    private final AbstractC20915216mB cl1() {
        return this.f.l.f6074Y;
    }

    private final InterfaceC20920916n6 kl1() {
        return this.f.l.l;
    }

    private final LiveData<AbstractC20930516oe> n61() {
        return this.f.l.y;
    }

    @Override // X.InterfaceC20873516fS
    public InterfaceC20901816k1 getLinkInstanceService() {
        return getContext();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes36.dex */
    public static final class BattleOpenSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BattleOpenSource[] $VALUES;
        public static final BattleOpenSource FirstFrame;
        public static final BattleOpenSource JoinChannel;
        public static final BattleOpenSource ReplySEI;

        public static EnumEntries<BattleOpenSource> getEntries() {
            return $ENTRIES;
        }

        public static BattleOpenSource[] values() {
            return (BattleOpenSource[]) $VALUES.clone();
        }

        static {
            BattleOpenSource battleOpenSource = new BattleOpenSource("JoinChannel", 0);
            JoinChannel = battleOpenSource;
            BattleOpenSource battleOpenSource2 = new BattleOpenSource("FirstFrame", 1);
            FirstFrame = battleOpenSource2;
            BattleOpenSource battleOpenSource3 = new BattleOpenSource("ReplySEI", 2);
            ReplySEI = battleOpenSource3;
            BattleOpenSource[] battleOpenSourceArr = {battleOpenSource, battleOpenSource2, battleOpenSource3};
            $VALUES = battleOpenSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(battleOpenSourceArr);
        }

        public static BattleOpenSource valueOf(String str) {
            return (BattleOpenSource) Enum.valueOf(BattleOpenSource.class, str);
        }

        public BattleOpenSource(String str, int i) {
        }
    }

    private final C20924616nh A() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.A();
        }
        return null;
    }

    private final InterfaceC20938316pu LLILIL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLILIL();
        }
        return null;
    }

    private final C20903316kG LLLIIII() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLIIII();
        }
        return null;
    }

    private final C173U LLLLZI() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLLZI();
        }
        return null;
    }

    private final C20939916qA R1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.R1();
        }
        return null;
    }

    private final C20982316x0 b0() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.b0();
        }
        return null;
    }

    private final C20915516mE c1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.c1();
        }
        return null;
    }

    private final InterfaceC20919616mt gl1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.g();
        }
        return null;
    }

    private final C20905416kb h() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.h();
        }
        return null;
    }

    private final IPKLinkBizDataService hl1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.m();
        }
        return null;
    }

    private final C20900116jk i() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.i();
        }
        return null;
    }

    private final InterfaceC20915016m9 il1() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.L();
        }
        return null;
    }

    private final C20900016jj s0() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.s0();
        }
        return null;
    }

    @Override // X.InterfaceC20914916m8
    public IBattleAttachedInfo Tf0() {
        C20892516iW c20892516iW = this.b;
        if (c20892516iW != null) {
            return c20892516iW.LJ;
        }
        return null;
    }

    @Override // X.InterfaceC20912416lj
    public void a7() {
        IPKLinkBizDataService iPKLinkBizDataServiceHl1 = hl1();
        if (iPKLinkBizDataServiceHl1 != null) {
            iPKLinkBizDataServiceHl1.a7();
        }
    }

    private final int dl1() {
        InterfaceC20910516lQ interfaceC20910516lQBl1 = this.f.l.bl1();
        if (interfaceC20910516lQBl1 != null) {
            return (int) interfaceC20910516lQBl1.getDuration();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ql1() {
        String strLJIL;
        C20892516iW c20892516iWJl1;
        IBattleAttachedInfo iBattleAttachedInfo;
        PkDoubleAnchorDataContext pkDoubleAnchorDataContext;
        PkDoubleDataContext pkDoubleDataContext = this.f;
        if (pkDoubleDataContext.s) {
            C20903316kG c20903316kGLLLIIII = pkDoubleDataContext.LLLIIII();
            String str = null;
            if (c20903316kGLLLIIII != null && (strLJIL = c20903316kGLLLIIII.LJIL()) != null && strLJIL.length() != 0) {
                if ((pkDoubleDataContext instanceof PkDoubleAnchorDataContext) && (pkDoubleAnchorDataContext = (PkDoubleAnchorDataContext) pkDoubleDataContext) != null) {
                    c20892516iWJl1 = pkDoubleAnchorDataContext.jl1();
                } else {
                    c20892516iWJl1 = null;
                }
                C20910016lL c20910016lL = pkDoubleDataContext.u;
                if (c20892516iWJl1 != null) {
                    iBattleAttachedInfo = c20892516iWJl1.LJ;
                } else {
                    iBattleAttachedInfo = null;
                }
                PkBaseDataContext pkBaseDataContext = pkDoubleDataContext.l;
                if (pkBaseDataContext != null) {
                    str = pkBaseDataContext.f6071J;
                }
                c20910016lL.LJIJI("game", iBattleAttachedInfo, str);
                pkDoubleDataContext.s = false;
            }
        }
    }

    private final String ll1() {
        Long lValueOf;
        if (C0QCX.LIZ.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            InterfaceC20938316pu interfaceC20938316puLLILIL = LLILIL();
            Integer numValueOf = null;
            if (interfaceC20938316puLLILIL != null) {
                lValueOf = Long.valueOf(interfaceC20938316puLLILIL.getChannelId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            C20903316kG c20903316kGLLLIIII = LLLIIII();
            if (c20903316kGLLLIIII != null) {
                numValueOf = Integer.valueOf(c20903316kGLLLIIII.LIZ());
            }
            sb.append(numValueOf);
            sb.append('0');
            sb.append(this.f.n);
            return C21244217y9.LIZ(StringBuilderCache.release(sb));
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void tl1() {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAnchorDataContext.tl1():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void ul1() {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAnchorDataContext.ul1():void");
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAnchorDataContext$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, PkDoubleAnchorDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            ((PkDoubleAnchorDataContext) this.receiver).sl1(interfaceC1638720sdX);
        }
    }

    public static final void Zk1(PkDoubleAnchorDataContext pkDoubleAnchorDataContext) {
        pkDoubleAnchorDataContext.e.dispose();
    }

    public String fl1(String str) {
        return C20889616i3.LIZ(this, str);
    }

    public String ml1(String str) {
        return C20889616i3.LIZIZ(this, str);
    }

    public final void sl1(InterfaceC1638720sdX interfaceC1638720sdX) {
        if (interfaceC1638720sdX != null && (interfaceC1638720sdX instanceof ILinkerMessageBridge)) {
            rl1((ILinkerMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkerMessage.class));
        }
    }

    public void vl1(BattleOpenSource requestSource) {
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        if (!this.g) {
            if (this.i || this.h) {
                tl1();
                this.g = true;
            }
        }
    }

    private final void rl1(ILinkerMessage iLinkerMessage) {
        Boolean boolValueOf;
        int size;
        List<IAnchorLinkUserBridge> linkUsers;
        List<IAnchorLinkUserBridge> linkUsers2;
        int size2;
        List<IAnchorLinkUser> linkUsers3;
        List<IAnchorLinkUser> linkUsers4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive link message isStarter=");
        C20903316kG c20903316kGLLLIIII = LLLIIII();
        if (c20903316kGLLLIIII != null) {
            boolValueOf = Boolean.valueOf(c20903316kGLLLIIII.LJFF());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C21223317um.LIZJ(4, "ttlive_PkDoubleAnchorDataContext", StringBuilderCache.release(sb), null);
        C20903316kG c20903316kGLLLIIII2 = LLLIIII();
        if (c20903316kGLLLIIII2 != null && c20903316kGLLLIIII2.LJFF()) {
            return;
        }
        Intrinsics.checkNotNullParameter(iLinkerMessage, "<this>");
        int type = (int) iLinkerMessage.getType();
        if (type != 6) {
            if (type != 11) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("receive list change message userSize=");
            ILinkerLinkedListChangeContent linkedListChange = iLinkerMessage.getLinkedListChange();
            if (linkedListChange != null && (linkUsers4 = linkedListChange.getLinkUsers()) != null) {
                size2 = linkUsers4.size();
            } else {
                size2 = 0;
            }
            sb2.append(size2);
            C21223317um.LIZJ(4, "ttlive_PkDoubleAnchorDataContext", StringBuilderCache.release(sb2), null);
            ILinkerLinkedListChangeContent linkedListChange2 = iLinkerMessage.getLinkedListChange();
            if (linkedListChange2 == null || (linkUsers3 = linkedListChange2.getLinkUsers()) == null || linkUsers3.size() < 2) {
                return;
            }
            wl1(BattleOpenSource.JoinChannel);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("receive enter message userSize=");
        ILinkerEnterContentBridge enter = iLinkerMessage.getEnter();
        if (enter != null && (linkUsers2 = enter.getLinkUsers()) != null) {
            size = linkUsers2.size();
        } else {
            size = 0;
        }
        sb3.append(size);
        C21223317um.LIZJ(4, "ttlive_PkDoubleAnchorDataContext", StringBuilderCache.release(sb3), null);
        ILinkerEnterContentBridge enter2 = iLinkerMessage.getEnter();
        if (enter2 == null || (linkUsers = enter2.getLinkUsers()) == null || linkUsers.size() < 2) {
            return;
        }
        wl1(BattleOpenSource.JoinChannel);
    }

    @Override // X.InterfaceC20914916m8
    public void JB(C20914416m3 battleInviteParam) {
        boolean z;
        String strLJIILL;
        Intrinsics.checkNotNullParameter(battleInviteParam, "battleInviteParam");
        ISpecifyGiftConfig specifyGiftConfig = battleInviteParam.LIZ.getSpecifyGiftConfig();
        if (specifyGiftConfig != null) {
            AbstractC20930516oe value = n61().getValue();
            if (value != null && value.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C20926616o1 c20926616o1 = new C20926616o1(new C20916116mK(BattleInviteType.AGAIN, battleInviteParam.LIZIZ, 0, false, battleInviteParam.LIZLLL, battleInviteParam.LJ, 76), new C20918316mg(1, PlayMode.PERSONAL_PK, specifyGiftConfig), "SpecifyGiftPk");
                InterfaceC20920916n6 interfaceC20920916n6Kl1 = kl1();
                if (interfaceC20920916n6Kl1 != null) {
                    interfaceC20920916n6Kl1.LJII(c20926616o1, null);
                    return;
                }
                return;
            }
            String strLl1 = ll1();
            long j = battleInviteParam.LIZIZ;
            C20903316kG c20903316kGLLLIIII = LLLIIII();
            if (c20903316kGLLLIIII != null) {
                strLJIILL = c20903316kGLLLIIII.LJIILL();
            } else {
                strLJIILL = "";
            }
            C20926716o2 c20926716o2 = new C20926716o2(new C20927116o6(j, 1, null, null, strLJIILL, strLl1, null, null, 460), new C20918316mg(1, PlayMode.PERSONAL_PK, specifyGiftConfig), "SpecifyGiftPk");
            InterfaceC20920916n6 interfaceC20920916n6Kl12 = kl1();
            if (interfaceC20920916n6Kl12 == null) {
                return;
            }
            interfaceC20920916n6Kl12.LJ(c20926716o2, null, null);
        }
    }

    public void wl1(BattleOpenSource requestSource) {
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        if (requestSource == BattleOpenSource.FirstFrame) {
            this.j = true;
        } else if (requestSource == BattleOpenSource.JoinChannel) {
            this.k = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pkOptOpenBattle mAllJoinChannel=");
        sb.append(this.k);
        sb.append(" mFirstRemoteFrameRender=");
        sb.append(this.j);
        sb.append(" mHasOpenBattle=");
        sb.append(this.g);
        sb.append(" canStartPkByDefault=");
        sb.append(this.i);
        sb.append(" isToVoteInPeak=");
        sb.append(this.h);
        C21223317um.LIZJ(4, "ttlive_PkDoubleAnchorDataContext", StringBuilderCache.release(sb), null);
        if (this.k && this.j) {
            if (!this.g && (this.i || this.h)) {
                C20924616nh c20924616nhA = A();
                if (c20924616nhA != null) {
                    String source = IPKLinkBizDataService.OpenBattleSource.JoinChannel.getSource();
                    Intrinsics.checkNotNullParameter(source, "<set-?>");
                    c20924616nhA.k = source;
                }
                tl1();
                this.g = true;
            }
            this.j = false;
            this.k = false;
        }
    }

    public static final void al1(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public void xl1(boolean z, long j, AnonymousClass1743 pageSource) {
        boolean z2;
        IClientAttachedInfo iClientAttachedInfoLIZIZ;
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        AbstractC20930516oe value = n61().getValue();
        if (value != null && value.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String strLJIILL = "";
        if (z2) {
            BattleInviteType battleInviteType = BattleInviteType.UNKNOWN;
            C20939916qA c20939916qAR1 = R1();
            if (c20939916qAR1 != null) {
                C20900016jj c20900016jjS0 = s0();
                if (c20900016jjS0 != null) {
                    strLJIILL = c20900016jjS0.LJIIZILJ();
                }
                iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qAR1, pageSource, "cooperation", null, null, strLJIILL, "2", 28);
            } else {
                iClientAttachedInfoLIZIZ = null;
            }
            C20926616o1 c20926616o1 = new C20926616o1(new C20916116mK(battleInviteType, 0L, 0, false, j, iClientAttachedInfoLIZIZ, 76), new C20915316mC(1, null), "BreakThrough");
            InterfaceC20920916n6 interfaceC20920916n6Kl1 = kl1();
            if (interfaceC20920916n6Kl1 != null) {
                interfaceC20920916n6Kl1.LJII(c20926616o1, null);
                return;
            }
            return;
        }
        String strLl1 = ll1();
        C20903316kG c20903316kGLLLIIII = LLLIIII();
        if (c20903316kGLLLIIII != null) {
            strLJIILL = c20903316kGLLLIIII.LJIILL();
        }
        C20926716o2 c20926716o2 = new C20926716o2(new C20927116o6(0L, 1, null, null, strLJIILL, strLl1, null, null, 460), new C20915316mC(1, null), "BreakThrough");
        InterfaceC20920916n6 interfaceC20920916n6Kl12 = kl1();
        if (interfaceC20920916n6Kl12 == null) {
            return;
        }
        interfaceC20920916n6Kl12.LJ(c20926716o2, null, null);
    }

    public void yl1(ICustomConfig iCustomConfig, long j, AnonymousClass1743 pageSource) {
        boolean z;
        IClientAttachedInfo iClientAttachedInfoLIZIZ;
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        if (iCustomConfig != null) {
            AbstractC20930516oe value = n61().getValue();
            if (value != null && value.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            String strLJIILL = "";
            if (z) {
                BattleInviteType battleInviteType = BattleInviteType.AGAIN;
                long duration = iCustomConfig.getDuration();
                C20939916qA c20939916qAR1 = R1();
                if (c20939916qAR1 != null) {
                    C20900016jj c20900016jjS0 = s0();
                    if (c20900016jjS0 != null) {
                        strLJIILL = c20900016jjS0.LJIIZILJ();
                    }
                    iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qAR1, pageSource, "customize_pk", null, null, strLJIILL, "2", 28);
                } else {
                    iClientAttachedInfoLIZIZ = null;
                }
                C20926616o1 c20926616o1 = new C20926616o1(new C20916116mK(battleInviteType, duration, 0, false, j, iClientAttachedInfoLIZIZ, 76), new C20918016md(1, PlayMode.PERSONAL_PK, iCustomConfig), "CustomPlay");
                InterfaceC20920916n6 interfaceC20920916n6Kl1 = kl1();
                if (interfaceC20920916n6Kl1 != null) {
                    interfaceC20920916n6Kl1.LJII(c20926616o1, null);
                    return;
                }
                return;
            }
            String strLl1 = ll1();
            long duration2 = iCustomConfig.getDuration();
            C20903316kG c20903316kGLLLIIII = LLLIIII();
            if (c20903316kGLLLIIII != null) {
                strLJIILL = c20903316kGLLLIIII.LJIILL();
            }
            C20926716o2 c20926716o2 = new C20926716o2(new C20927116o6(duration2, 1, null, null, strLJIILL, strLl1, null, null, 460), new C20918016md(1, PlayMode.PERSONAL_PK, iCustomConfig), "CustomPlay");
            InterfaceC20920916n6 interfaceC20920916n6Kl12 = kl1();
            if (interfaceC20920916n6Kl12 == null) {
                return;
            }
            interfaceC20920916n6Kl12.LJ(c20926716o2, null, null);
        }
    }

    @Override // X.InterfaceC20914916m8
    public void k80(boolean z, int i, boolean z2, boolean z3) {
        if (z2) {
            this.f.x = true;
        }
        this.f.z = z3;
        if (z) {
            C20903316kG c20903316kGLLLIIII = LLLIIII();
            if (c20903316kGLLLIIII != null && c20903316kGLLLIIII.LJFF() && LLLLZI() != null) {
                C173U.LJFF();
            }
            if (i != 8) {
                if (i != 11) {
                    this.f.l.p.LIZIZ(PkBaseStateMachine.Source.CutShort);
                    return;
                } else {
                    this.f.l.p.LIZIZ(PkBaseStateMachine.Source.RoomClose);
                    return;
                }
            }
            this.f.l.p.LIZIZ(PkBaseStateMachine.Source.RtcLinkerLeave);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a1  */
    @Override // X.InterfaceC20914916m8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void KS0(int r34, com.bytedance.android.livesdk.link.model.IBattleShellConfig r35, long r36, X.AnonymousClass1743 r38) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAnchorDataContext.KS0(int, com.bytedance.android.livesdk.link.model.IBattleShellConfig, long, X.1743):void");
    }

    @Override // X.InterfaceC20914916m8
    public void s21(long j, IVoteSetting iVoteSetting, boolean z, long j2, AnonymousClass1743 pageSource) {
        boolean z2;
        IClientAttachedInfo iClientAttachedInfoLIZIZ;
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        AbstractC20930516oe value = n61().getValue();
        if (value != null && value.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String strLJIILL = "";
        if (z2) {
            BattleInviteType battleInviteType = BattleInviteType.UNKNOWN;
            C20939916qA c20939916qAR1 = R1();
            if (c20939916qAR1 != null) {
                C20900016jj c20900016jjS0 = s0();
                if (c20900016jjS0 != null) {
                    strLJIILL = c20900016jjS0.LJIIZILJ();
                }
                iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qAR1, pageSource, "vote", null, null, strLJIILL, "2", 28);
            } else {
                iClientAttachedInfoLIZIZ = null;
            }
            C20926616o1 c20926616o1 = new C20926616o1(new C20916116mK(battleInviteType, j, 0, false, j2, iClientAttachedInfoLIZIZ, 76), new C20918416mh(1, iVoteSetting), "Vote");
            InterfaceC20920916n6 interfaceC20920916n6Kl1 = kl1();
            if (interfaceC20920916n6Kl1 != null) {
                interfaceC20920916n6Kl1.LJII(c20926616o1, null);
                return;
            }
            return;
        }
        String strLl1 = ll1();
        C20903316kG c20903316kGLLLIIII = LLLIIII();
        if (c20903316kGLLLIIII != null) {
            strLJIILL = c20903316kGLLLIIII.LJIILL();
        }
        C20926716o2 c20926716o2 = new C20926716o2(new C20927116o6(j, 1, null, null, strLJIILL, strLl1, null, null, 460), new C20918416mh(1, iVoteSetting), "Vote");
        InterfaceC20920916n6 interfaceC20920916n6Kl12 = kl1();
        if (interfaceC20920916n6Kl12 == null) {
            return;
        }
        interfaceC20920916n6Kl12.LJ(c20926716o2, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ca A[PHI: r11
      0x01ca: PHI (r11v3 boolean) = (r11v1 boolean), (r11v4 boolean) binds: [B:105:0x01c8, B:18:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkDoubleAnchorDataContext(long r21, java.lang.String r23, X.C20892516iW r24, X.InterfaceC20896516jA r25, X.InterfaceC20888916hw r26, X.InterfaceC1487320ohL r27, X.InterfaceC20901816k1 r28, X.InterfaceC1641590siA r29, X.InterfaceC1628390sMs r30, X.InterfaceC20897816jN r31, X.InterfaceC20900716jq r32, com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext r33) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAnchorDataContext.<init>(long, java.lang.String, X.16iW, X.16jA, X.16hw, X.0ohL, X.16k1, X.0siA, X.0sMs, X.16jN, X.16jq, com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext):void");
    }
}
