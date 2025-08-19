package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19624211jR extends C19624411jT {
    public final String LIZIZ;
    public final int LIZJ;
    public final C19619111ic LIZLLL;
    public final C19630611kT LJ;
    public final C19626811jr LJFF;
    public final Float LJI;

    @Override // X.C19624411jT, com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // X.C19624411jT, com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19624211jR(String ID, int i, C19619111ic c19619111ic, C19630611kT c19630611kT, C19626811jr c19626811jr, Float f) {
        super(1);
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZIZ = ID;
        this.LIZJ = i;
        this.LIZLLL = c19619111ic;
        this.LJ = c19630611kT;
        this.LJFF = c19626811jr;
        this.LJI = f;
    }
}
