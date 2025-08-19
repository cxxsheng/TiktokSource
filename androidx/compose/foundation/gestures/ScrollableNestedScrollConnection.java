package androidx.compose.foundation.gestures;

import X.C0EYM;
import X.C371510Eag;
import X.InterfaceC371170Ea8;
import X.InterfaceC372020EbV;
import kotlin.coroutines.Continuation;

/* loaded from: classes54.dex */
public final class ScrollableNestedScrollConnection implements InterfaceC372020EbV {
    public final ScrollingLogic a;
    public boolean b;

    public ScrollableNestedScrollConnection(ScrollingLogic scrollingLogic, boolean z) {
        this.a = scrollingLogic;
        this.b = z;
    }

    @Override // X.InterfaceC372020EbV
    public final Object LJLIL(long j, Continuation continuation) {
        return new C371510Eag(C371510Eag.LIZIZ);
    }

    @Override // X.InterfaceC372020EbV
    public final long LJJLIIIJL(int i, long j) {
        if (i == 2) {
            this.a.LJI.setValue(Boolean.TRUE);
        }
        return C0EYM.LIZIZ;
    }

    @Override // X.InterfaceC372020EbV
    public final long LJJLIIIJLLLLLLLZ(int i, long j, long j2) {
        float fLJ;
        if (this.b) {
            ScrollingLogic scrollingLogic = this.a;
            if (scrollingLogic.LIZ.LIZIZ()) {
                return C0EYM.LIZIZ;
            }
            InterfaceC371170Ea8 interfaceC371170Ea8 = scrollingLogic.LIZ;
            if (scrollingLogic.LIZIZ == Orientation.Horizontal) {
                fLJ = C0EYM.LIZLLL(j2);
            } else {
                fLJ = C0EYM.LJ(j2);
            }
            if (scrollingLogic.LIZLLL) {
                fLJ *= -1;
            }
            float fLIZLLL = interfaceC371170Ea8.LIZLLL(fLJ);
            if (scrollingLogic.LIZLLL) {
                fLIZLLL *= -1;
            }
            return scrollingLogic.LIZLLL(fLIZLLL);
        }
        return C0EYM.LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    @Override // X.InterfaceC372020EbV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJLJJL(long r6, long r8, kotlin.coroutines.Continuation<? super X.C371510Eag> r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1
            if (r0 == 0) goto L5b
            r3 = r10
            androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1 r3 = (androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L5b
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r4 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r1 = 1
            if (r0 == 0) goto L3f
            if (r0 != r1) goto L61
            long r8 = r3.J$0
            java.lang.Object r3 = r3.L$0
            androidx.compose.foundation.gestures.ScrollableNestedScrollConnection r3 = (androidx.compose.foundation.gestures.ScrollableNestedScrollConnection) r3
            kotlin.ResultKt.throwOnFailure(r4)
        L28:
            X.0Eag r4 = (X.C371510Eag) r4
            long r0 = r4.LIZ
            long r0 = X.C371510Eag.LIZLLL(r8, r0)
        L30:
            X.0Eag r2 = new X.0Eag
            r2.<init>(r0)
            androidx.compose.foundation.gestures.ScrollingLogic r0 = r3.a
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = r0.LJI
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            return r2
        L3f:
            kotlin.ResultKt.throwOnFailure(r4)
            boolean r0 = r5.b
            if (r0 == 0) goto L57
            androidx.compose.foundation.gestures.ScrollingLogic r0 = r5.a
            r3.L$0 = r5
            r3.J$0 = r8
            r3.label = r1
            java.lang.Object r4 = r0.LIZIZ(r8, r3)
            if (r4 != r2) goto L55
            return r2
        L55:
            r3 = r5
            goto L28
        L57:
            long r0 = X.C371510Eag.LIZIZ
            r3 = r5
            goto L30
        L5b:
            androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1 r3 = new androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1
            r3.<init>(r5, r10)
            goto L12
        L61:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollableNestedScrollConnection.LJLJJL(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
