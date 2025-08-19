package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.anchorlink.network.model.AnchorApplyData;
import com.bytedance.android.live.anchorlink.network.model.AnchorPermitData;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult;
import com.bytedance.android.livesdk.link.model.IAnchorApplyData;
import com.bytedance.android.livesdk.link.model.IAnchorPermitData;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerKickOutContent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16yQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20991116yQ implements C17I8 {
    public final InterfaceC20920216mz LIZIZ;
    public final Map<InterfaceC20990816yN, InterfaceC20957316sy> LIZJ;
    public final Map<InterfaceC21047117Hu, InterfaceC20957416sz> LIZLLL;

    public final LiveData<AbstractC20956016sl> LIZIZ() {
        return this.LIZIZ.Cg();
    }

    public C20991116yQ(InterfaceC20920216mz real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZIZ = real;
        this.LIZJ = new HashMap();
        this.LIZLLL = new HashMap();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.16yI] */
    public final C20990316yI LIZJ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        final C20961716tg c20961716tgLi1 = this.LIZIZ.li1();
        return new InterfaceC21050717Je(c20961716tgLi1) { // from class: X.16yI
            public final InterfaceC20961816th LIZ;

            {
                Intrinsics.checkNotNullParameter(c20961716tgLi1, "real");
                this.LIZ = c20961716tgLi1;
            }

            @Override // X.InterfaceC21050717Je
            public final void LIZJ(C20988116xw params) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC20961816th interfaceC20961816th = this.LIZ;
                int i = params.LIZ;
                long j = params.LIZIZ;
                int i2 = params.LIZJ;
                interfaceC20961816th.LJII(new C20987816xt(i, params.LJ, j, params.LJFF, params.LIZLLL, i2, ""), null);
            }

            @Override // X.InterfaceC21050717Je
            public final void LIZ(C20990916yO params) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC20961816th interfaceC20961816th = this.LIZ;
                int i = params.LIZ;
                long j = params.LIZIZ;
                long j2 = params.LIZJ;
                String str = params.LIZLLL;
                String str2 = params.LJ;
                if (str2 == null) {
                    str2 = "";
                }
                interfaceC20961816th.LJFF(new C20962016tj(j, j2, i, str, str2, params.LJI, params.LJII, params.LJFF), null);
            }

            @Override // X.InterfaceC21050717Je
            public final void LIZLLL(C20991016yP params) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC20961816th interfaceC20961816th = this.LIZ;
                int i = params.LIZ;
                long j = params.LIZIZ;
                long j2 = params.LIZJ;
                int i2 = params.LIZLLL;
                String str = params.LJ;
                String str2 = params.LJFF;
                long j3 = params.LJI;
                Room room = params.LJII;
                Intrinsics.checkNotNull(room, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.Room");
                interfaceC20961816th.LIZIZ(new C20987616xr(i, j, j2, i2, str, str2, j3, room, params.LJIIIIZZ, params.LJIIIZ), null);
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0039 A[PHI: r0
              0x0039: PHI (r0v4 int) = (r0v3 int), (r0v5 int) binds: [B:5:0x0026, B:9:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC21050717Je
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(X.C20990616yL r14) {
                /*
                    r13 = this;
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    X.16th r2 = r13.LIZ
                    java.lang.String r1 = "<this>"
                    X.16ti r3 = new X.16ti
                    int r4 = r14.LIZ
                    long r6 = r14.LIZIZ
                    java.lang.String r5 = r14.LIZJ
                    java.lang.String r8 = r14.LIZLLL
                    java.lang.String r12 = r14.LJ
                    com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerKickOutContent$KickOutSource r0 = r14.LJFF
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                    int[] r1 = X.C0AX7.LIZ
                    int r0 = r0.ordinal()
                    r1 = r1[r0]
                    r0 = 1
                    if (r1 == r0) goto L37
                    r11 = 2
                    if (r1 == r11) goto L39
                    r0 = 3
                    if (r1 == r0) goto L3a
                    r11 = 4
                    if (r1 == r11) goto L39
                    r0 = 5
                    if (r1 == r0) goto L3a
                    kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
                    r0.<init>()
                    throw r0
                L37:
                    r11 = 0
                    goto L3a
                L39:
                    r11 = r0
                L3a:
                    long r9 = r14.LJI
                    r3.<init>(r4, r5, r6, r8, r9, r11, r12)
                    r2.LJ(r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20990316yI.LJ(X.16yL):void");
            }

            @Override // X.InterfaceC21050717Je
            public final void LIZIZ(C20990516yK params) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC20961816th interfaceC20961816th = this.LIZ;
                int i = params.LIZ;
                long j = params.LIZIZ;
                long j2 = params.LIZJ;
                int i2 = params.LIZLLL;
                String str = params.LJ;
                String str2 = params.LJFF;
                Boolean bool = params.LJI;
                Integer num = params.LJII;
                C20990416yJ c20990416yJ = params.LJIIIIZZ;
                Intrinsics.checkNotNullParameter(c20990416yJ, "<this>");
                interfaceC20961816th.LIZJ(new C20987116xm(i, 0, j, j2, i2, str, str2, bool, num, new C20941516qQ(c20990416yJ.LIZ, c20990416yJ.LIZIZ, c20990416yJ.LIZJ, c20990416yJ.LJ, c20990416yJ.LJFF, c20990416yJ.LJI, c20990416yJ.LJII, c20990416yJ.LJIIIIZZ, c20990416yJ.LJIIIZ, c20990416yJ.LJIIJ, c20990416yJ.LJIIJJI, null, 2048), null, null, null, null, 15360), null);
            }

            @Override // X.InterfaceC21050717Je
            public final void LJFF(C20990216yH params) {
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC20961816th interfaceC20961816th = this.LIZ;
                int i = params.LIZ;
                long j = params.LIZIZ;
                long j2 = params.LIZJ;
                int i2 = params.LIZLLL;
                int i3 = params.LJ;
                String str = params.LJFF;
                str.toString();
                String str2 = params.LJI;
                Room room = params.LJII;
                if (room == null) {
                    room = new Room();
                }
                interfaceC20961816th.LJIIIIZZ(new C20986916xk(i, j, j2, i2, i3, str, str2, room, 0, params.LJIIIIZZ, params.LJIIIZ, params.LJIIJ, params.LJIIJJI, params.LJIIL, params.LJIILIIL, params.LJIILJJIL, params.LJIILL, params.LJIILLIIL, params.LJIIZILJ, params.LJIJ, params.LJIJI, params.LJIJJ, params.LJIJJLI, null, params.LJIL, null, null, null, 511705088), null);
            }
        };
    }

    public final void LIZ(int i, final InterfaceC20990816yN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC20957316sy interfaceC20957316sy = new InterfaceC20957316sy(listener) { // from class: X.16yM
            public final InterfaceC20990816yN a;

            @Override // X.InterfaceC20957316sy
            public final void LLLLLLLLLL(C20961916ti params, Throwable th, long j) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            {
                Intrinsics.checkNotNullParameter(listener, "real");
                this.a = listener;
            }

            @Override // X.InterfaceC20957316sy
            public final void LLIL(C20986916xk params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.w9(C20986816xj.LIZJ(params));
            }

            @Override // X.InterfaceC20957316sy
            public final void LLILZLL(C20986916xk params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.Rb(C20986816xj.LIZJ(params));
            }

            @Override // X.InterfaceC20957316sy
            public final void LLLLLZIL(C20987116xm params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.Q8(C20986816xj.LJ(params));
            }

            @Override // X.InterfaceC20957316sy
            public final void Q(C20987616xr params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.hg(C20986816xj.LIZ(params));
            }

            @Override // X.InterfaceC20957316sy
            public final void LLLL(C20962016tj params, long j) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.B5(C20986816xj.LIZIZ(params));
            }

            @Override // X.InterfaceC20957316sy
            public final void LLJZ(C20961916ti params, long j) {
                LinkerKickOutContent.KickOutSource kickOutSource;
                Intrinsics.checkNotNullParameter(params, "params");
                InterfaceC20990816yN interfaceC20990816yN = this.a;
                int i2 = params.LIZ;
                long j2 = params.LIZIZ;
                String str = params.LIZJ;
                String str2 = params.LIZLLL;
                String str3 = params.LJ;
                int i3 = params.LJFF;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    kickOutSource = LinkerKickOutContent.KickOutSource.Unknown;
                                } else {
                                    kickOutSource = LinkerKickOutContent.KickOutSource.RTCUnLink;
                                }
                            } else {
                                kickOutSource = LinkerKickOutContent.KickOutSource.RTCLeave;
                            }
                        } else {
                            kickOutSource = LinkerKickOutContent.KickOutSource.General;
                        }
                    } else {
                        kickOutSource = LinkerKickOutContent.KickOutSource.FromOrganizer;
                    }
                } else {
                    kickOutSource = LinkerKickOutContent.KickOutSource.Unknown;
                }
                interfaceC20990816yN.U9(new C20990616yL(i2, j2, str, str2, str3, kickOutSource, params.LJI));
            }

            @Override // X.InterfaceC20957316sy
            public final void Z(C20962016tj params, long j, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.b8(C20986816xj.LIZIZ(params));
            }

            @Override // X.InterfaceC20957316sy
            public final void U2(int i2, ILinkerMessage linkerMessage, C20960016tP c20960016tP) {
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                InterfaceC20990816yN interfaceC20990816yN = this.a;
                FlexModel flexModelLIZ = C21045717Hg.LIZ(linkerMessage);
                Intrinsics.checkNotNull(flexModelLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.LinkerMessage");
                interfaceC20990816yN.e7((LinkerMessage) flexModelLIZ);
            }

            @Override // X.InterfaceC20957316sy
            public final void U3(int i2, ILinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                InterfaceC20990816yN interfaceC20990816yN = this.a;
                FlexModel flexModelLIZ = C21045717Hg.LIZ(linkerMessage);
                Intrinsics.checkNotNull(flexModelLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.LinkerMessage");
                interfaceC20990816yN.n3(i2, (LinkerMessage) flexModelLIZ, abstractC20957716t2);
            }

            @Override // X.InterfaceC20957316sy
            public final void dd(int i2, ILinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                InterfaceC20990816yN interfaceC20990816yN = this.a;
                FlexModel flexModelLIZ = C21045717Hg.LIZ(linkerMessage);
                Intrinsics.checkNotNull(flexModelLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.LinkerMessage");
                interfaceC20990816yN.Ve(i2, (LinkerMessage) flexModelLIZ);
            }

            @Override // X.InterfaceC20957316sy
            public final void xd(int i2, ILinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                InterfaceC20990816yN interfaceC20990816yN = this.a;
                FlexModel flexModelLIZ = C21045717Hg.LIZ(linkerMessage);
                Intrinsics.checkNotNull(flexModelLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.LinkerMessage");
                interfaceC20990816yN.Sd((LinkerMessage) flexModelLIZ, abstractC20957716t2);
            }

            @Override // X.InterfaceC20957316sy
            public final void Hg(C20962016tj params, Throwable th, long j, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.Gf(C20986816xj.LIZIZ(params));
            }

            @Override // X.InterfaceC20957316sy
            public final void Ub(C20986916xk params, Throwable th, long j, C20960016tP c20960016tP) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.p0(C20986816xj.LIZJ(params), th);
            }

            @Override // X.InterfaceC20957316sy
            public final void W7(C20987616xr params, Throwable th, long j, C20960016tP c20960016tP) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.E6(C20986816xj.LIZ(params), th);
            }

            @Override // X.InterfaceC20957316sy
            public final void ac(C20987816xt params, Throwable th, long j, C20960016tP c20960016tP) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.i3(C20986816xj.LIZLLL(params));
            }

            @Override // X.InterfaceC20957316sy
            public final void x0(C20987116xm params, Throwable th, long j, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.U1(C20986816xj.LJ(params), th);
            }

            @Override // X.InterfaceC20957316sy
            public final void J1(C20987116xm params, ILinkReplyResult replyResult, long j, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(replyResult, "replyResult");
                InterfaceC20990816yN interfaceC20990816yN = this.a;
                C20990516yK c20990516yKLJ = C20986816xj.LJ(params);
                FlexModel flexModelLIZ = C21045717Hg.LIZ(replyResult);
                Intrinsics.checkNotNull(flexModelLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult");
                interfaceC20990816yN.n9(c20990516yKLJ, (LinkReplyResult) flexModelLIZ, j);
            }

            @Override // X.InterfaceC20957316sy
            public final void n0(C20987816xt params, IAnchorPermitData permitData, long j, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(permitData, "permitData");
                InterfaceC20990816yN interfaceC20990816yN = this.a;
                C20988116xw c20988116xwLIZLLL = C20986816xj.LIZLLL(params);
                FlexModel flexModelLIZ = C21045717Hg.LIZ(permitData);
                Intrinsics.checkNotNull(flexModelLIZ, "null cannot be cast to non-null type com.bytedance.android.live.anchorlink.network.model.AnchorPermitData");
                interfaceC20990816yN.e6(c20988116xwLIZLLL, (AnchorPermitData) flexModelLIZ);
            }

            @Override // X.InterfaceC20957316sy
            public final void x3(C20987616xr params, IAnchorApplyData applyResult, long j, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(applyResult, "applyResult");
                InterfaceC20990816yN interfaceC20990816yN = this.a;
                C20991016yP c20991016yPLIZ = C20986816xj.LIZ(params);
                FlexModel flexModelLIZ = C21045717Hg.LIZ(applyResult);
                Intrinsics.checkNotNull(flexModelLIZ, "null cannot be cast to non-null type com.bytedance.android.live.anchorlink.network.model.AnchorApplyData");
                interfaceC20990816yN.b4(c20991016yPLIZ, (AnchorApplyData) flexModelLIZ, j);
            }

            @Override // X.InterfaceC20957316sy
            public final void S4(C20986916xk params, long j, ILinkInviteResult inviteResult, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
                InterfaceC20990816yN interfaceC20990816yN = this.a;
                C20990216yH c20990216yHLIZJ = C20986816xj.LIZJ(params);
                FlexModel flexModelLIZ = C21045717Hg.LIZ(inviteResult);
                Intrinsics.checkNotNull(flexModelLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult");
                interfaceC20990816yN.P9(c20990216yHLIZJ, j, (LinkInviteResult) flexModelLIZ, abstractC20957716t2);
            }
        };
        this.LIZIZ.gx0(i, interfaceC20957316sy);
        ((HashMap) this.LIZJ).put(listener, interfaceC20957316sy);
    }

    public final void LIZLLL(int i, InterfaceC20990816yN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC20957316sy interfaceC20957316sy = (InterfaceC20957316sy) ((HashMap) this.LIZJ).remove(listener);
        if (interfaceC20957316sy != null) {
            this.LIZIZ.tG0(i, interfaceC20957316sy);
        }
    }
}
