package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16yW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20991716yW {
    public final String LIZ;
    public Object LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public Pair<Integer, Integer> LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public Boolean LJIIJ;
    public boolean LJIIJJI;
    public Integer LJIIL;
    public String LJIILIIL;

    public C20991716yW() {
        throw null;
    }

    public final int LIZ() {
        Integer num = this.LJIIL;
        if (num != null) {
            if ((num.intValue() & 1) == 1) {
                return 1;
            }
            return 2;
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RtcUser{");
        sb.append(this.LIZ);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (this.LIZIZ != null) {
            if (!this.LIZJ) {
                sb.append("FrameNotRender,");
            }
        } else {
            sb.append("NoFirstFrame,");
        }
        if (!Intrinsics.areEqual(this.LJIIJ, Boolean.TRUE)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("renderVideo=");
            sb2.append(this.LJIIJ);
            sb2.append(',');
            sb.append(StringBuilderCache.release(sb2));
        }
        if (this.LIZLLL) {
            sb.append("remoteVideoMute,");
        }
        if (this.LJ) {
            sb.append("remoteAudioMute,");
        }
        if (this.LJFF) {
            sb.append("audioMuteBySelf,");
            if (this.LJIILIIL.length() > 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("audioMuteReason=");
                sb3.append(this.LJIILIIL);
                sb3.append(',');
                sb.append(StringBuilderCache.release(sb3));
            }
        }
        if (this.LJI) {
            sb.append("videoMuteBySelf,");
        }
        if (this.LJIIJJI) {
            sb.append("mutePlayVolume,");
        }
        if (this.LJIIIIZZ) {
            sb.append("chorusMuteBySelf,");
        }
        sb.append("videoSize=");
        sb.append(this.LJII);
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C20991716yW(String linkMicId, Object obj, boolean z, int i) {
        obj = (i & 2) != 0 ? null : obj;
        z = (i & 4) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(linkMicId, "linkMicId");
        this.LIZ = linkMicId;
        this.LIZIZ = obj;
        this.LIZJ = z;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = false;
        this.LJI = false;
        this.LJII = null;
        this.LJIIIIZZ = false;
        this.LJIIIZ = false;
        this.LJIIJ = null;
        this.LJIIJJI = false;
        this.LJIIL = null;
        this.LJIILIIL = "";
    }
}
