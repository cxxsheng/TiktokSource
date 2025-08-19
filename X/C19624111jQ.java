package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19624111jQ extends C19624411jT {
    public final String LIZIZ;
    public final C19619111ic LIZJ;
    public final C19630611kT LIZLLL;
    public final C19626811jr LJ;
    public final int LJFF;

    @Override // X.C19624411jT, com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // X.C19624411jT, com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return this.LJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19624111jQ(String ID, C19619111ic c19619111ic, C19630611kT c19630611kT, C19626811jr c19626811jr, int i) {
        super(1);
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZIZ = ID;
        this.LIZJ = c19619111ic;
        this.LIZLLL = c19630611kT;
        this.LJ = c19626811jr;
        this.LJFF = i;
    }
}
