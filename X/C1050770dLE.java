package X;

import com.ss.android.ugc.aweme.comment.CommentActionParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dLE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050770dLE implements InterfaceC1050780dLF {
    public InterfaceC1050780dLF LIZ;

    public C1050770dLE() {
        this(0);
    }

    public C1050770dLE(int i) {
        this.LIZ = null;
    }

    @Override // X.InterfaceC1050780dLF
    public final void LIZ(CommentActionParams actionParams, InterfaceC1050680dL5 interfaceC1050680dL5) {
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        if (this.LIZ == null) {
            this.LIZ = new InterfaceC1050780dLF() { // from class: X.0dhB
                public static final /* synthetic */ int LIZIZ = 0;
                public CommentActionParams LIZ;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:78:0x0223  */
                /* JADX WARN: Type inference failed for: r0v43, types: [T, kotlin.Unit] */
                @Override // X.InterfaceC1050780dLF
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(com.ss.android.ugc.aweme.comment.CommentActionParams r18, X.InterfaceC1050680dL5 r19) {
                    /*
                        Method dump skipped, instructions count: 576
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1064380dhB.LIZ(com.ss.android.ugc.aweme.comment.CommentActionParams, X.0dL5):void");
                }
            };
        }
        InterfaceC1050780dLF interfaceC1050780dLF = this.LIZ;
        Intrinsics.checkNotNull(interfaceC1050780dLF);
        interfaceC1050780dLF.LIZ(actionParams, interfaceC1050680dL5);
    }
}
