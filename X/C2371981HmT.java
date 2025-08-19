package X;

import android.ss.com.vboost.CapabilityType;
import android.ss.com.vboost.CoreCluster;
import android.ss.com.vboost.CustomRequest;
import android.ss.com.vboost.CustomScene;
import android.ss.com.vboost.FrequencyLevel;
import android.ss.com.vboost.b;
import android.ss.com.vboost.d;
import android.ss.com.vboost.request.c;
import android.ss.com.vboost.request.g;
import android.ss.com.vboost.request.i;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HmT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2371981HmT implements Comparable {
    public static final String u = C2371981HmT.class.getSimpleName();
    public final CapabilityType a;
    public FrequencyLevel b;
    public long c;
    public int d;
    public int e;
    public CoreCluster f;
    public CustomScene g;
    public d h;
    public b i;
    public boolean j;
    public boolean k;
    public g l;

    /* renamed from: m, reason: collision with root package name */
    public c f4995m;
    public final long n;
    public i o;
    public C2372171Hmm p;
    public long q;
    public CallableC2372071Hmc r;
    public CustomRequest s;

    /* renamed from: t, reason: collision with root package name */
    public C2372091Hme f4996t;

    public final long LIZIZ() {
        long j = this.c - (this.q - this.n);
        String str = u;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("real timeout:");
        sb.append(j);
        StringBuilderCache.release(sb);
        C2371831HmE.LIZ(str);
        return j;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Request{type=");
        sb.append(this.a);
        sb.append(", level=");
        sb.append(this.b);
        sb.append(", timeout=");
        sb.append(this.c);
        sb.append(", tid=");
        sb.append(this.d);
        sb.append(", priority=");
        sb.append(this.e);
        sb.append(", cluster=");
        sb.append(this.f);
        sb.append(", timeoutStrategy=");
        sb.append(this.l);
        sb.append(", createTime=");
        sb.append(this.n);
        sb.append(", updateStrategy=");
        sb.append(this.o);
        sb.append(", info=");
        sb.append(this.p);
        sb.append(", commitTime=");
        sb.append(this.q);
        sb.append(", task=");
        sb.append(this.r);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2371981HmT(android.ss.com.vboost.CapabilityType r3) {
        /*
            r2 = this;
            r2.<init>()
            r2.a = r3
            int[] r1 = X.C2372021HmX.LIZ
            int r0 = r3.ordinal()
            r0 = r1[r0]
            switch(r0) {
                case 1: goto L2d;
                case 2: goto L2d;
                case 3: goto L2d;
                case 4: goto L2d;
                case 5: goto L2d;
                case 6: goto L2d;
                case 7: goto L2d;
                case 8: goto L30;
                case 9: goto L30;
                case 10: goto L30;
                case 11: goto L30;
                case 12: goto L30;
                case 13: goto L33;
                case 14: goto L33;
                case 15: goto L33;
                case 16: goto L33;
                case 17: goto L33;
                case 18: goto L2d;
                default: goto L10;
            }
        L10:
            int r0 = r3.ordinal()
            r0 = r1[r0]
            switch(r0) {
                case 1: goto L22;
                case 2: goto L22;
                case 3: goto L25;
                case 4: goto L25;
                case 5: goto L25;
                case 6: goto L25;
                case 7: goto L25;
                case 8: goto L28;
                case 9: goto L28;
                case 10: goto L28;
                case 11: goto L28;
                case 12: goto L28;
                case 13: goto L28;
                case 14: goto L28;
                case 15: goto L28;
                case 16: goto L28;
                case 17: goto L28;
                default: goto L19;
            }
        L19:
            long r0 = java.lang.System.currentTimeMillis()
            r2.q = r0
            r2.n = r0
            return
        L22:
            android.ss.com.vboost.request.g r0 = android.ss.com.vboost.request.g.ONE_TIME
            goto L2a
        L25:
            android.ss.com.vboost.request.g r0 = android.ss.com.vboost.request.g.USER_CANCEL
            goto L2a
        L28:
            android.ss.com.vboost.request.g r0 = android.ss.com.vboost.request.g.USE_OURS
        L2a:
            r2.l = r0
            goto L19
        L2d:
            android.ss.com.vboost.request.i r0 = android.ss.com.vboost.request.i.FIFO
            goto L35
        L30:
            android.ss.com.vboost.request.i r0 = android.ss.com.vboost.request.i.SMALL
            goto L35
        L33:
            android.ss.com.vboost.request.i r0 = android.ss.com.vboost.request.i.LAGER
        L35:
            r2.o = r0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2371981HmT.<init>(android.ss.com.vboost.CapabilityType):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ac  */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compareTo(java.lang.Object r8) {
        /*
            r7 = this;
            X.1HmT r8 = (X.C2371981HmT) r8
            int[] r1 = X.C2372021HmX.LIZIZ
            android.ss.com.vboost.request.i r0 = r8.o
            int r0 = r0.ordinal()
            r1 = r1[r0]
            java.lang.String r6 = X.C2371981HmT.u
            r5 = 0
            r0 = 1
            if (r1 == r0) goto L70
            r0 = 2
            if (r1 == r0) goto L45
            r0 = 3
            if (r1 == r0) goto L37
            r0 = 4
            if (r1 == r0) goto L2c
            X.C2371831HmE.LJ(r6)
            long r3 = r7.n
            long r1 = r8.n
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto Lac
            if (r0 != 0) goto La9
        L28:
            X.C2371831HmE.LIZ(r6)
            return r5
        L2c:
            long r3 = r7.n
            long r1 = r8.n
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto Lac
            if (r0 != 0) goto La9
            goto L28
        L37:
            long r3 = r7.n
            long r1 = r8.n
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L41
            r5 = 1
            goto L28
        L41:
            if (r0 == 0) goto La9
            r5 = -1
            goto L28
        L45:
            android.ss.com.vboost.FrequencyLevel r0 = r7.b
            int r1 = r0.ordinal()
            android.ss.com.vboost.FrequencyLevel r0 = r8.b
            int r0 = r0.ordinal()
            if (r1 <= r0) goto L55
            r5 = 1
            goto L28
        L55:
            android.ss.com.vboost.FrequencyLevel r0 = r7.b
            int r1 = r0.ordinal()
            android.ss.com.vboost.FrequencyLevel r0 = r8.b
            int r0 = r0.ordinal()
            if (r1 != r0) goto L6e
            long r3 = r7.n
            long r1 = r8.n
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto Lac
            if (r0 != 0) goto La9
            goto L28
        L6e:
            r5 = -1
            goto L28
        L70:
            android.ss.com.vboost.FrequencyLevel r1 = r7.b
            if (r1 == 0) goto Lb5
            android.ss.com.vboost.FrequencyLevel r0 = r8.b
            if (r0 == 0) goto Lb5
            int r1 = r1.ordinal()
            android.ss.com.vboost.FrequencyLevel r0 = r8.b
            int r0 = r0.ordinal()
            if (r1 < r0) goto Lb5
            android.ss.com.vboost.FrequencyLevel r0 = r7.b
            int r1 = r0.ordinal()
            android.ss.com.vboost.FrequencyLevel r0 = r8.b
            int r0 = r0.ordinal()
            if (r1 != r0) goto Lb2
            long r3 = r7.c
            long r1 = r8.c
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L9c
            r5 = 1
            goto L28
        L9c:
            if (r0 != 0) goto Laf
            long r3 = r7.n
            long r1 = r8.n
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto Lac
            if (r0 != 0) goto La9
            goto L28
        La9:
            r5 = -1
            goto L28
        Lac:
            r5 = 1
            goto L28
        Laf:
            r5 = -1
            goto L28
        Lb2:
            r5 = -1
            goto L28
        Lb5:
            r5 = 1
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2371981HmT.compareTo(java.lang.Object):int");
    }
}
