package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.ParameterList;
import com.bytedance.bdp.bdpbase.ipc.Request;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1DmP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270021DmP {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final boolean LJI;
    public final byte[] LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final String LJIIJ;
    public final boolean LJIIJJI;
    public final Class<?> LJIIL;

    public C2270021DmP(C2270031DmQ c2270031DmQ) {
        boolean z;
        this.LIZ = c2270031DmQ.LIZLLL;
        this.LIZIZ = c2270031DmQ.LJ;
        this.LJI = c2270031DmQ.LJFF;
        this.LIZJ = c2270031DmQ.LJI;
        this.LIZLLL = c2270031DmQ.LJII;
        this.LJ = c2270031DmQ.LJIIIIZZ;
        this.LJFF = c2270031DmQ.LJIIJ;
        this.LJII = c2270031DmQ.LJIIJJI;
        int i = c2270031DmQ.LJIIL;
        this.LJIIIIZZ = i;
        this.LJIIJ = c2270031DmQ.LJIILIIL;
        this.LJIIL = c2270031DmQ.LJIILJJIL;
        if (i != -1) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIIZ = z;
        this.LJIIJJI = c2270031DmQ.LJIIIZ;
    }

    public static Request LIZ(C2270021DmP c2270021DmP, Object[] objArr, long j) {
        int length;
        ParameterList parameterList;
        boolean z;
        byte[] bArr = c2270021DmP.LJII;
        if (objArr != null) {
            length = objArr.length;
        } else {
            length = 0;
        }
        if (length == bArr.length) {
            boolean z2 = c2270021DmP.LJIIIZ;
            if (z2) {
                int i = c2270021DmP.LJIIIIZZ;
                String str = c2270021DmP.LJIIJ;
                parameterList = new ParameterList(length, bArr, objArr);
                Object obj = objArr[i];
                if (obj == null) {
                    z = true;
                } else {
                    z = false;
                }
                objArr[i] = new C1759950vn4(str, obj, z);
            } else {
                parameterList = new ParameterList(length, bArr, objArr);
            }
            Request request = new Request(c2270021DmP.LIZ, c2270021DmP.LIZIZ, c2270021DmP.LIZJ, parameterList, c2270021DmP.LIZLLL, c2270021DmP.LJ, c2270021DmP.LJI, z2, j);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create request: ");
            sb.append(request);
            BdpLogger.i("IPC_ServiceMethod", StringBuilderCache.release(sb));
            return request;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Argument count (");
        sb2.append(length);
        sb2.append(") doesn't match expected count (");
        sb2.append(bArr.length);
        sb2.append(")");
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }
}
