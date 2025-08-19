package X;

import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RX1, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RX1 {
    public final C0RX0 LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final MediaModel LJ;
    public final int LJFF;
    public final InterfaceC690940Qwj LJI;
    public final Function1<Boolean, Unit> LJII;
    public final Function1<Intent, Unit> LJIIIIZZ;
    public String LJIIIZ;

    public C0RX1() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RX1)) {
            return false;
        }
        C0RX1 c0rx1 = (C0RX1) obj;
        return Intrinsics.areEqual(this.LIZ, c0rx1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0rx1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0rx1.LIZJ) && this.LIZLLL == c0rx1.LIZLLL && Intrinsics.areEqual(this.LJ, c0rx1.LJ) && this.LJFF == c0rx1.LJFF && Intrinsics.areEqual(this.LJI, c0rx1.LJI) && Intrinsics.areEqual(this.LJII, c0rx1.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0rx1.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        MediaModel mediaModel = this.LJ;
        int iHashCode2 = (((iHashCode + (mediaModel == null ? 0 : mediaModel.hashCode())) * 31) + this.LJFF) * 31;
        InterfaceC690940Qwj interfaceC690940Qwj = this.LJI;
        int iHashCode3 = (iHashCode2 + (interfaceC690940Qwj == null ? 0 : interfaceC690940Qwj.hashCode())) * 31;
        Function1<Boolean, Unit> function1 = this.LJII;
        return ((iHashCode3 + (function1 != null ? function1.hashCode() : 0)) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoCanvasEnterEditParam(coreParam=");
        sb.append(this.LIZ);
        sb.append(", filePath=");
        sb.append(this.LIZIZ);
        sb.append(", originFilePath=");
        sb.append(this.LIZJ);
        sb.append(", needWaitMusic=");
        sb.append(this.LIZLLL);
        sb.append(", mediaModel=");
        sb.append(this.LJ);
        sb.append(", fromRecordType=");
        sb.append(this.LJFF);
        sb.append(", beautyApi=");
        sb.append(this.LJI);
        sb.append(", finishListener=");
        sb.append(this.LJII);
        sb.append(", launchCallback=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0RX1(C0RX0 coreParam, String filePath, String originFilePath, boolean z, MediaModel mediaModel, int i, Function1 function1, Function1 launchCallback, int i2) {
        originFilePath = (i2 & 4) != 0 ? filePath : originFilePath;
        mediaModel = (i2 & 16) != 0 ? null : mediaModel;
        Intrinsics.checkNotNullParameter(coreParam, "coreParam");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(originFilePath, "originFilePath");
        Intrinsics.checkNotNullParameter(launchCallback, "launchCallback");
        this.LIZ = coreParam;
        this.LIZIZ = filePath;
        this.LIZJ = originFilePath;
        this.LIZLLL = z;
        this.LJ = mediaModel;
        this.LJFF = i;
        this.LJI = null;
        this.LJII = function1;
        this.LJIIIIZZ = launchCallback;
    }
}
