package androidx.compose.ui.text.font;

import X.C0EV9;
import X.C0FC8;
import X.C376360EiV;
import X.C385960Exz;
import X.C388910F6o;
import X.C390280FBv;
import X.C390310FBy;
import X.InterfaceC376330EiS;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public final class AsyncFontListLoader implements C0EV9<Object> {
    public final List<C0FC8> a;
    public final C390310FBy b;
    public final C390280FBv c;
    public final Function1<C376360EiV, Unit> d;
    public final InterfaceC376330EiS e;
    public final ParcelableSnapshotMutableState f;
    public boolean g;

    @Override // X.C0EV9
    public final Object getValue() {
        return this.f.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00aa, code lost:
    
        if (0 != 0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097 A[Catch: all -> 0x00fb, TRY_ENTER, TryCatch #2 {all -> 0x00fb, blocks: (B:36:0x00aa, B:38:0x00ae, B:33:0x0097, B:19:0x0056), top: B:55:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a7 -> B:36:0x00aa). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.AsyncFontListLoader.LJI(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILJJIL(X.C0FC8 r9, kotlin.coroutines.Continuation<java.lang.Object> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof androidx.compose.ui.text.font.AsyncFontListLoader$loadWithTimeoutOrNull$1
            if (r0 == 0) goto L23
            r7 = r10
            androidx.compose.ui.text.font.AsyncFontListLoader$loadWithTimeoutOrNull$1 r7 = (androidx.compose.ui.text.font.AsyncFontListLoader$loadWithTimeoutOrNull$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L23
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r2 = r7.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r0 = 1
            r6 = 0
            if (r1 == 0) goto L35
            if (r1 != r0) goto L2d
            java.lang.Object r9 = r7.L$0
            goto L29
        L23:
            androidx.compose.ui.text.font.AsyncFontListLoader$loadWithTimeoutOrNull$1 r7 = new androidx.compose.ui.text.font.AsyncFontListLoader$loadWithTimeoutOrNull$1
            r7.<init>(r8, r10)
            goto L12
        L29:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Exception -> L4b java.util.concurrent.CancellationException -> L77
            return r2
        L2d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L35:
            kotlin.ResultKt.throwOnFailure(r2)
            androidx.compose.ui.text.font.AsyncFontListLoader$loadWithTimeoutOrNull$2 r2 = new androidx.compose.ui.text.font.AsyncFontListLoader$loadWithTimeoutOrNull$2     // Catch: java.lang.Exception -> L4b java.util.concurrent.CancellationException -> L77
            r2.<init>(r8, r9, r6)     // Catch: java.lang.Exception -> L4b java.util.concurrent.CancellationException -> L77
            r7.L$0 = r9     // Catch: java.lang.Exception -> L4b java.util.concurrent.CancellationException -> L77
            r7.label = r0     // Catch: java.lang.Exception -> L4b java.util.concurrent.CancellationException -> L77
            r0 = 15000(0x3a98, double:7.411E-320)
            java.lang.Object r2 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r0, r2, r7)     // Catch: java.lang.Exception -> L4b java.util.concurrent.CancellationException -> L77
            if (r2 != r3) goto L4a
            return r3
        L4a:
            return r2
        L4b:
            r5 = move-exception
            kotlin.coroutines.CoroutineContext r1 = r7.getContext()
            kotlinx.coroutines.CoroutineExceptionHandler$Key r0 = kotlinx.coroutines.CoroutineExceptionHandler.Key
            kotlin.coroutines.CoroutineContext$Element r4 = r1.get(r0)
            kotlinx.coroutines.CoroutineExceptionHandler r4 = (kotlinx.coroutines.CoroutineExceptionHandler) r4
            if (r4 == 0) goto L83
            kotlin.coroutines.CoroutineContext r3 = r7.getContext()
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Unable to load font "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0, r5)
            r4.handleException(r3, r2)
            return r6
        L77:
            r1 = move-exception
            kotlin.coroutines.CoroutineContext r0 = r7.getContext()
            boolean r0 = kotlinx.coroutines.JobKt.isActive(r0)
            if (r0 != 0) goto L83
            throw r1
        L83:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.AsyncFontListLoader.LJIILJJIL(X.0FC8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AsyncFontListLoader(List<? extends C0FC8> list, Object obj, C390310FBy c390310FBy, C390280FBv c390280FBv, Function1<? super C376360EiV, Unit> function1, InterfaceC376330EiS interfaceC376330EiS) {
        this.a = list;
        this.b = c390310FBy;
        this.c = c390280FBv;
        this.d = function1;
        this.e = interfaceC376330EiS;
        C388910F6o.LJIILIIL();
        this.f = C388910F6o.LJ(obj, C385960Exz.LIZ);
        this.g = true;
    }
}
