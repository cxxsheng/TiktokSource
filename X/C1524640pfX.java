package X;

import com.bytedance.lynx.service.security.LynxSecurityErrorCode;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.service.security.ILynxSecurityService;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524640pfX {
    public final WeakReference<LynxView> LIZ;
    public final String LIZIZ;
    public final byte[] LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final LynxSecurityErrorCode LJFF;
    public final long LJI;
    public final String LJII;
    public final ILynxSecurityService.LynxTasmType LJIIIIZZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxSecurityVerificationEntity(lynxView=");
        sb.append(this.LIZ);
        sb.append(", templateUrl=");
        sb.append(this.LIZIZ);
        sb.append(", originTasm=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", verified=");
        sb.append(this.LIZLLL);
        sb.append(", errorMsg=");
        sb.append(this.LJ);
        sb.append(", errorCode=");
        sb.append(this.LJFF);
        sb.append(", signId=");
        sb.append(this.LJI);
        sb.append(", extraConfig=");
        sb.append(this.LJII);
        sb.append(", tasmType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int i;
        int iHashCode2;
        String str = this.LIZIZ;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int iHashCode4 = ((iHashCode * 31) + Arrays.hashCode(this.LIZJ)) * 31;
        if (this.LIZLLL) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i2 = (iHashCode4 + i) * 31;
        String str2 = this.LJ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        long j = this.LJI;
        int i3 = (((i2 + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.LJII;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        }
        return i3 + iHashCode3;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1524640pfX.class, cls)) {
            return false;
        }
        if (obj != null) {
            C1524640pfX c1524640pfX = (C1524640pfX) obj;
            if (!Intrinsics.areEqual(this.LIZIZ, c1524640pfX.LIZIZ) || !Arrays.equals(this.LIZJ, c1524640pfX.LIZJ) || this.LIZLLL != c1524640pfX.LIZLLL || !Intrinsics.areEqual(this.LJ, c1524640pfX.LJ) || this.LJI != c1524640pfX.LJI) {
                return false;
            }
            return Intrinsics.areEqual(this.LJII, c1524640pfX.LJII);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.lynx.service.security.LynxSecurityVerificationEntity");
    }

    public C1524640pfX(WeakReference<LynxView> lynxView, String str, byte[] originTasm, boolean z, String str2, LynxSecurityErrorCode lynxSecurityErrorCode, long j, String str3, ILynxSecurityService.LynxTasmType tasmType) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(originTasm, "originTasm");
        Intrinsics.checkNotNullParameter(tasmType, "tasmType");
        this.LIZ = lynxView;
        this.LIZIZ = str;
        this.LIZJ = originTasm;
        this.LIZLLL = z;
        this.LJ = str2;
        this.LJFF = lynxSecurityErrorCode;
        this.LJI = j;
        this.LJII = str3;
        this.LJIIIIZZ = tasmType;
    }
}
