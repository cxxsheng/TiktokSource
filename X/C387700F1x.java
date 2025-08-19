package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0F1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387700F1x<T> implements C0F20<T> {
    public final C392820FLp<C387690F1w<T>> LIZ = new C392820FLp<>(new C387690F1w[16]);
    public int LIZIZ;
    public C387690F1w<? extends T> LIZJ;

    @Override // X.C0F20
    public final int getSize() {
        return this.LIZIZ;
    }

    @Override // X.C0F20
    public final C387690F1w<T> get(int i) {
        LIZIZ(i);
        C387690F1w<? extends T> c387690F1w = this.LIZJ;
        if (c387690F1w != null) {
            int i2 = c387690F1w.LIZ;
            if (i < c387690F1w.LIZIZ + i2 && i2 <= i) {
                return c387690F1w;
            }
        }
        C392820FLp<C387690F1w<T>> c392820FLp = this.LIZ;
        C387690F1w c387690F1w2 = (C387690F1w<? extends T>) c392820FLp.a[C0F25.LIZ(i, c392820FLp)];
        this.LIZJ = c387690F1w2;
        return c387690F1w2;
    }

    public final void LIZIZ(int i) {
        if (i >= 0 && i < this.LIZIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Index ");
        sb.append(i);
        sb.append(", size ");
        sb.append(this.LIZIZ);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    public final void LIZ(int i, C0F21 c0f21) {
        if (i >= 0) {
            if (i == 0) {
                return;
            }
            C387690F1w c387690F1w = new C387690F1w(this.LIZIZ, i, c0f21);
            this.LIZIZ += i;
            this.LIZ.LIZIZ(c387690F1w);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("size should be >=0, but was ");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public final void LIZJ(int i, int i2, Function1<? super C387690F1w<? extends T>, Unit> function1) {
        LIZIZ(i);
        LIZIZ(i2);
        if (i2 >= i) {
            int iLIZ = C0F25.LIZ(i, this.LIZ);
            int i3 = this.LIZ.a[iLIZ].LIZ;
            while (i3 <= i2) {
                C387690F1w<T> c387690F1w = this.LIZ.a[iLIZ];
                function1.invoke(c387690F1w);
                i3 += c387690F1w.LIZIZ;
                iLIZ++;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toIndex (");
        sb.append(i2);
        sb.append(") should be not smaller than fromIndex (");
        sb.append(i);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
