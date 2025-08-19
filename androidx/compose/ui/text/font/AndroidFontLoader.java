package androidx.compose.ui.text.font;

import X.AbstractC390260FBt;
import X.C0FC8;
import X.C0FCO;
import X.C0FCP;
import X.C0FCR;
import X.InterfaceC376330EiS;
import android.content.Context;
import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class AndroidFontLoader implements InterfaceC376330EiS {
    public final Context LIZ;

    @Override // X.InterfaceC376330EiS
    public final void getCacheKey() {
    }

    public AndroidFontLoader(Context context) {
        this.LIZ = context.getApplicationContext();
    }

    @Override // X.InterfaceC376330EiS
    public final Object LIZIZ(C0FC8 c0fc8) {
        boolean z;
        boolean z2;
        Object objCreateFailure;
        Typeface font;
        if (c0fc8 instanceof AbstractC390260FBt) {
            AbstractC390260FBt abstractC390260FBt = (AbstractC390260FBt) c0fc8;
            return abstractC390260FBt.LIZIZ.LIZ(this.LIZ, abstractC390260FBt);
        }
        Object obj = null;
        if (!(c0fc8 instanceof C0FCO)) {
            return null;
        }
        int iLIZIZ = c0fc8.LIZIZ();
        boolean z3 = false;
        if (iLIZIZ == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            font = ResourcesCompat.getFont(this.LIZ, 0);
            Intrinsics.checkNotNull(font);
        } else {
            if (iLIZIZ == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                try {
                    objCreateFailure = ResourcesCompat.getFont(this.LIZ, 0);
                    Intrinsics.checkNotNull(objCreateFailure);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                font = (Typeface) obj;
            } else {
                if (iLIZIZ == 2) {
                    z3 = true;
                }
                if (z3) {
                    throw new UnsupportedOperationException("Unsupported Async font load path");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown loading type ");
                sb.append((Object) C0FCR.LIZ(c0fc8.LIZIZ()));
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        return C0FCP.LIZ(font, this.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0087  */
    @Override // X.InterfaceC376330EiS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C0FC8 r8, kotlin.coroutines.Continuation<? super android.graphics.Typeface> r9) throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            boolean r0 = r9 instanceof androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1
            if (r0 == 0) goto L87
            r5 = r9
            androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1 r5 = (androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L87
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 2
            r2 = 1
            if (r0 == 0) goto L39
            if (r0 == r2) goto L95
            if (r0 != r3) goto L8d
            java.lang.Object r8 = r5.L$1
            X.0FC8 r8 = (X.C0FC8) r8
            java.lang.Object r0 = r5.L$0
            androidx.compose.ui.text.font.AndroidFontLoader r0 = (androidx.compose.ui.text.font.AndroidFontLoader) r0
            kotlin.ResultKt.throwOnFailure(r1)
        L2d:
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            r8.getClass()
            android.content.Context r0 = r0.LIZ
            android.graphics.Typeface r0 = X.C0FCP.LIZ(r1, r0)
            return r0
        L39:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = r8 instanceof X.AbstractC390260FBt
            if (r0 == 0) goto L4d
            X.0FBt r8 = (X.AbstractC390260FBt) r8
            X.0FBu r0 = r8.LIZIZ
            r5.label = r2
            java.lang.Object r1 = r0.LIZIZ()
            if (r1 != r6) goto L98
            return r6
        L4d:
            boolean r0 = r8 instanceof X.C0FCO
            if (r0 == 0) goto L99
            r1 = r8
            X.0FCO r1 = (X.C0FCO) r1
            android.content.Context r4 = r7.LIZ
            r5.L$0 = r7
            r5.L$1 = r8
            r5.label = r3
            kotlinx.coroutines.CancellableContinuationImpl r3 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r5)
            r3.<init>(r0, r2)
            r3.initCancellability()
            r1.getClass()
            X.0FCN r2 = new X.0FCN
            r2.<init>()
            r1 = 0
            r0 = 0
            androidx.core.content.res.ResourcesCompat.getFont(r4, r1, r2, r0)
            java.lang.Object r1 = r3.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L82
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L82:
            if (r1 != r6) goto L85
            return r6
        L85:
            r0 = r7
            goto L2d
        L87:
            androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1 r5 = new androidx.compose.ui.text.font.AndroidFontLoader$awaitLoad$1
            r5.<init>(r7, r9)
            goto L12
        L8d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L95:
            kotlin.ResultKt.throwOnFailure(r1)
        L98:
            return r1
        L99:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Unknown font type: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.AndroidFontLoader.LIZ(X.0FC8, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
