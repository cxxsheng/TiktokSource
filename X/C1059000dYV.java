package X;

import com.ss.android.ugc.aweme.comment.CommentActionParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dYV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059000dYV implements InterfaceC1050680dL5 {
    public final C1058970dYS LIZ;

    @Override // X.InterfaceC1050680dL5
    public final InterfaceC1064850dhw LIZ() {
        return new InterfaceC1064850dhw() { // from class: X.0dYT
            @Override // X.InterfaceC1064850dhw
            public final void LIZ(CommentActionParams commentActionParams) {
                Function1<? super CommentActionParams, Unit> function1 = this.LIZ.LIZ.LIZJ;
                if (function1 != null) {
                    function1.invoke(commentActionParams);
                }
            }

            @Override // X.InterfaceC1064850dhw
            public final void LIZIZ(CommentActionParams commentActionParams) {
                Function1<? super CommentActionParams, Unit> function1 = this.LIZ.LIZ.LIZLLL;
                if (function1 != null) {
                    function1.invoke(commentActionParams);
                }
            }
        };
    }

    public C1059000dYV(C1058970dYS longPanelObserver) {
        Intrinsics.checkNotNullParameter(longPanelObserver, "longPanelObserver");
        this.LIZ = longPanelObserver;
    }

    @Override // X.InterfaceC1050680dL5
    public final InterfaceC1050660dL3 LIZIZ(final String tag, final String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new InterfaceC1050660dL3() { // from class: X.0dYU
            @Override // X.InterfaceC1050660dL3
            public final void LIZ(int i, CommentActionParams actionParams) {
                Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                Function4<? super String, ? super String, ? super Integer, ? super CommentActionParams, Unit> function4 = this.LIZ.LIZ.LIZIZ;
                if (function4 != null) {
                    function4.invoke(tag, str, Integer.valueOf(i), actionParams);
                }
            }
        };
    }
}
