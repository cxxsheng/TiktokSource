package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.music_legacy.DownloadException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kxf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343680kxf {
    public final String LIZ;
    public final MusicWaveBean LIZIZ;
    public final Integer LIZJ;
    public final DownloadException LIZLLL;
    public final Effect LJ;
    public final Integer LJFF;
    public final ExceptionResult LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C1343680kxf() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1343680kxf)) {
            return false;
        }
        C1343680kxf c1343680kxf = (C1343680kxf) obj;
        return Intrinsics.areEqual(this.LIZ, c1343680kxf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1343680kxf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1343680kxf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1343680kxf.LIZLLL) && Intrinsics.areEqual(this.LJ, c1343680kxf.LJ) && Intrinsics.areEqual(this.LJFF, c1343680kxf.LJFF) && Intrinsics.areEqual(this.LJI, c1343680kxf.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        MusicWaveBean musicWaveBean = this.LIZIZ;
        int iHashCode2 = (iHashCode + (musicWaveBean == null ? 0 : musicWaveBean.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        DownloadException downloadException = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (downloadException == null ? 0 : downloadException.hashCode())) * 31;
        Effect effect = this.LJ;
        int iHashCode5 = (iHashCode4 + (effect == null ? 0 : effect.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        ExceptionResult exceptionResult = this.LJI;
        return iHashCode6 + (exceptionResult != null ? exceptionResult.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicAndEffectResult(musicFile=");
        sb.append(this.LIZ);
        sb.append(", waveBean=");
        sb.append(this.LIZIZ);
        sb.append(", musicStatus=");
        sb.append(this.LIZJ);
        sb.append(", musicDownloadException=");
        sb.append(this.LIZLLL);
        sb.append(", effect=");
        sb.append(this.LJ);
        sb.append(", effectStatus=");
        sb.append(this.LJFF);
        sb.append(", effectExceptionResult=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1343680kxf(String str, MusicWaveBean musicWaveBean, Integer num, DownloadException downloadException, Effect effect, Integer num2, ExceptionResult exceptionResult) {
        this.LIZ = str;
        this.LIZIZ = musicWaveBean;
        this.LIZJ = num;
        this.LIZLLL = downloadException;
        this.LJ = effect;
        this.LJFF = num2;
        this.LJI = exceptionResult;
    }

    public /* synthetic */ C1343680kxf(String str, MusicWaveBean musicWaveBean, Integer num, DownloadException downloadException, Effect effect, Integer num2, ExceptionResult exceptionResult, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : musicWaveBean, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : downloadException, (i & 16) != 0 ? null : effect, (i & 32) != 0 ? null : num2, (i & 64) == 0 ? exceptionResult : null);
    }
}
