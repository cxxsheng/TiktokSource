package X;

import androidx.core.util.Consumer;
import com.ss.android.ugc.aweme.comment.list.event.CustomEventDispatcherKt;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dAK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044010dAK extends C1038850d20 {
    public final C1044040dAN g;
    public boolean h;
    public int i;
    public final InterfaceC1041790d6k j;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void Yk1() {
        C1059710dZe.LIZ(this.j.getAdapter(), C1041710d6c.class, new Consumer() { // from class: X.0dAL
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                int i;
                C1318760kJT c1318760kJT;
                C1318760kJT c1318760kJT2;
                C1044010dAK c1044010dAK = this.LIZ;
                int i2 = ((C1041710d6c) obj).LIZJ;
                if (c1044010dAK.h && (i = c1044010dAK.i) > 0 && i2 == i && c1044010dAK.g.LIZJ == 0) {
                    CommentRoot<?> commentRootLJIIJJI = c1044010dAK.j.LJIIJJI();
                    C1043750d9u c1043750d9uLJFF = c1044010dAK.j.LJFF();
                    if (AwemeRawAdExtensions.LJIILIIL(C1052020dNF.LIZIZ(commentRootLJIIJJI))) {
                        if (c1043750d9uLJFF != null && (c1318760kJT2 = c1043750d9uLJFF.D) != null) {
                            c1318760kJT2.bl1(1, "mannor_comment_ad_view_state");
                            return;
                        }
                        return;
                    }
                    if (c1043750d9uLJFF == null || (c1318760kJT = c1043750d9uLJFF.D) == null) {
                        return;
                    }
                    c1318760kJT.bl1(1, "comment_ad_view_state");
                }
            }
        });
        CustomEventDispatcherKt.LIZ(this.j.zd(), C1043360d9H.class, new Consumer() { // from class: X.0dAM
            /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
            @Override // androidx.core.util.Consumer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void accept(java.lang.Object r6) {
                /*
                    r5 = this;
                    X.0d9H r6 = (X.C1043360d9H) r6
                    X.0dAK r4 = r5.LIZ
                    com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r1 = r6.LIZ
                    r4.getClass()
                    r3 = 1
                    r2 = 0
                    if (r1 == 0) goto L43
                    boolean r0 = X.C1052020dNF.LJIILJJIL(r1)
                    if (r0 != r3) goto L43
                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = X.C1052020dNF.LIZIZ(r1)
                    if (r1 == 0) goto L21
                    boolean r0 = r1.isAd()
                    if (r0 != 0) goto L22
                    r4.i = r2
                L21:
                    return
                L22:
                    com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r1)
                    if (r0 == 0) goto L3d
                    com.ss.android.ugc.aweme.commercialize.model.CommentStruct r1 = r0.getCommentArea()
                    boolean r0 = r0.isCommentAreaSwitch()
                    if (r0 != r3) goto L3e
                L32:
                    r4.h = r3
                    if (r1 == 0) goto L40
                    int r0 = r1.getShowButtonNumber()
                    r4.i = r0
                    return
                L3d:
                    r1 = 0
                L3e:
                    r3 = 0
                    goto L32
                L40:
                    r4.i = r2
                    return
                L43:
                    r4.i = r2
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1044030dAM.accept(java.lang.Object):void");
            }
        });
    }

    public C1044010dAK(C1044040dAN rootParam) {
        Intrinsics.checkNotNullParameter(rootParam, "rootParam");
        this.g = rootParam;
        this.j = rootParam.LIZ;
    }
}
