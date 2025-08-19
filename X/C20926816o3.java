package X;

/* renamed from: X.16o3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20926816o3 extends C1627510sLS {
    public final C20926216nx b;
    public final C20915516mE c;
    public final C20939916qA d;
    public final C20900016jj e;
    public final InterfaceC20912116lg f;
    public final InterfaceC20908616l7 g;
    public final C20920816n5 h;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(X.C20927216o7 r18, final X.InterfaceC20929516oU r19) {
        /*
            r17 = this;
            java.lang.String r0 = "data"
            r1 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2 = r17
            X.16nx r0 = r2.b
            if (r0 == 0) goto L10
            r0.LIZIZ()
        L10:
            long r7 = r1.LIZIZ
            X.16o8 r0 = r1.LIZJ
            if (r0 == 0) goto L1a
            com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode r10 = r0.LIZ
            if (r10 != 0) goto L1c
        L1a:
            com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode r10 = com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode.PERSONAL_PK
        L1c:
            r12 = 0
            if (r0 == 0) goto Lc2
            java.util.List<java.lang.String> r14 = r0.LIZJ
        L21:
            X.16mE r0 = r2.c
            if (r0 == 0) goto L31
            X.0vkG r0 = r1.LIZLLL
            if (r0 == 0) goto Lbf
            int r0 = r0.LIZIZ
        L2b:
            com.bytedance.android.live.revlink.impl.mergepk.params.BattleInviteType r11 = X.C20915516mE.LIZLLL(r0)
            if (r11 != 0) goto L33
        L31:
            com.bytedance.android.live.revlink.impl.mergepk.params.BattleInviteType r11 = com.bytedance.android.live.revlink.impl.mergepk.params.BattleInviteType.UNKNOWN
        L33:
            X.16o6 r6 = new X.16o6
            r9 = 7
            r16 = 432(0x1b0, float:6.05E-43)
            r13 = r12
            r15 = r12
            r6.<init>(r7, r9, r10, r11, r12, r13, r14, r15, r16)
            X.16oE r0 = r1.LJFF
            r5 = 7
            if (r0 == 0) goto L6b
            X.16o2 r4 = new X.16o2
            X.16md r3 = new X.16md
            com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode r1 = r6.LIZJ
            if (r1 != 0) goto L4c
            com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode r1 = com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode.PERSONAL_PK
        L4c:
            com.bytedance.android.livesdk.link.model.ICustomConfig r0 = r0.LIZ
            r3.<init>(r5, r1, r0)
            java.lang.String r0 = "CustomPlay"
            r4.<init>(r6, r3, r0)
        L56:
            X.16lg r0 = r2.f
            if (r0 == 0) goto L6a
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher r1 = r0.zk1()
            if (r1 == 0) goto L6a
            X.16o4 r0 = new X.16o4
            r3 = r19
            r0.<init>()
            r1.LJ(r4, r0, r12)
        L6a:
            return
        L6b:
            com.bytedance.android.livesdk.link.model.IBattleShellConfig r3 = r1.LJI
            if (r3 == 0) goto L82
            X.16o2 r4 = new X.16o2
            X.16me r1 = new X.16me
            com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode r0 = r6.LIZJ
            if (r0 != 0) goto L79
            com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode r0 = com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode.PERSONAL_PK
        L79:
            r1.<init>(r5, r0, r3)
            java.lang.String r0 = "ShellPk"
            r4.<init>(r6, r1, r0)
            goto L56
        L82:
            X.16oC r0 = r1.LJ
            if (r0 == 0) goto L95
            X.16o2 r4 = new X.16o2
            X.16mh r1 = new X.16mh
            com.bytedance.android.livesdk.link.model.IVoteSetting r0 = r0.LIZ
            r1.<init>(r9, r0)
            java.lang.String r0 = "Vote"
            r4.<init>(r6, r1, r0)
            goto L56
        L95:
            com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig r3 = r1.LJII
            if (r3 == 0) goto Lac
            X.16o2 r4 = new X.16o2
            X.16mg r1 = new X.16mg
            com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode r0 = r6.LIZJ
            if (r0 != 0) goto La3
            com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode r0 = com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode.PERSONAL_PK
        La3:
            r1.<init>(r5, r0, r3)
            java.lang.String r0 = "SpecifyGiftPk"
            r4.<init>(r6, r1, r0)
            goto L56
        Lac:
            X.16o2 r4 = new X.16o2
            X.16ml r1 = new X.16ml
            com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode r0 = r6.LIZJ
            if (r0 != 0) goto Lb6
            com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode r0 = com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode.PERSONAL_PK
        Lb6:
            r1.<init>(r9, r0)
            java.lang.String r0 = "NormalPk"
            r4.<init>(r6, r1, r0)
            goto L56
        Lbf:
            r0 = 0
            goto L2b
        Lc2:
            r14 = r12
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20926816o3.al1(X.16o7, X.16oU):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1(X.C20927216o7 r27, final X.InterfaceC20929516oU r28) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20926816o3.Zk1(X.16o7, X.16oU):void");
    }

    public C20926816o3(C20926216nx c20926216nx, C20915516mE c20915516mE, C20939916qA c20939916qA, C20900016jj c20900016jj, InterfaceC20912116lg interfaceC20912116lg, InterfaceC20908616l7 interfaceC20908616l7, C20920816n5 c20920816n5) {
        this.b = c20926216nx;
        this.c = c20915516mE;
        this.d = c20939916qA;
        this.e = c20900016jj;
        this.f = interfaceC20912116lg;
        this.g = interfaceC20908616l7;
        this.h = c20920816n5;
    }
}
