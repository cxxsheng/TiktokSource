package X;

import com.bytedance.android.live.ktv.common.util.KtvCommonConfigParams;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648590PPi extends AbstractC648660PPp {
    @Override // X.AbstractC648660PPp
    public final String LIZJ() {
        return "full_track";
    }

    @Override // X.AbstractC648660PPp
    public final String LIZLLL(KtvMusic music) {
        String str;
        Intrinsics.checkNotNullParameter(music, "music");
        C268450AXg c268450AXgLJIIL = music.LJIIL();
        if (c268450AXgLJIIL == null || (str = c268450AXgLJIIL.LIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // X.AbstractC648660PPp
    public final String LIZ(KtvMusic music) {
        Intrinsics.checkNotNullParameter(music, "music");
        C268450AXg c268450AXgLJIIL = music.LJIIL();
        if (c268450AXgLJIIL != null) {
            long j = c268450AXgLJIIL.LIZJ;
            if (j > 0) {
                String str = "fullTrack_" + j;
                Intrinsics.checkNotNull(str);
                return str;
            }
            return "";
        }
        return "";
    }

    @Override // X.AbstractC648660PPp
    public final String LIZIZ(KtvMusic music) {
        String str;
        Intrinsics.checkNotNullParameter(music, "music");
        C268450AXg c268450AXgLJIIL = music.LJIIL();
        if (c268450AXgLJIIL == null || (str = c268450AXgLJIIL.LJFF) == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(KtvCommonConfigParams.LIZ());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("musicPack");
        sb.append(str2);
        sb.append(music.LJIILIIL());
        sb.append(str2);
        sb.append("fullTrack");
        sb.append(str2);
        if (str.length() > 0) {
            sb.append(str);
            sb.append(str2);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
