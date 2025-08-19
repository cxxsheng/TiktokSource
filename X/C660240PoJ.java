package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.soloktv.view.FakeViewRoot;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PoJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660240PoJ extends AbstractC660220PoH {
    public final C653900Pe5 LIZ;
    public final FakeViewRoot LIZIZ;
    public final Bitmap LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C660240PoJ)) {
            return false;
        }
        C660240PoJ c660240PoJ = (C660240PoJ) obj;
        return Intrinsics.areEqual(this.LIZ, c660240PoJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c660240PoJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c660240PoJ.LIZJ);
    }

    public final int hashCode() {
        C653900Pe5 c653900Pe5 = this.LIZ;
        int iHashCode = (c653900Pe5 == null ? 0 : c653900Pe5.hashCode()) * 31;
        FakeViewRoot fakeViewRoot = this.LIZIZ;
        int iHashCode2 = (iHashCode + (fakeViewRoot == null ? 0 : fakeViewRoot.hashCode())) * 31;
        Bitmap bitmap = this.LIZJ;
        return iHashCode2 + (bitmap != null ? bitmap.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveToDraft(recordStore=");
        sb.append(this.LIZ);
        sb.append(", rootContainer=");
        sb.append(this.LIZIZ);
        sb.append(", bitmap=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C660240PoJ(C653900Pe5 c653900Pe5, FakeViewRoot fakeViewRoot, Bitmap bitmap) {
        this.LIZ = c653900Pe5;
        this.LIZIZ = fakeViewRoot;
        this.LIZJ = bitmap;
    }
}
