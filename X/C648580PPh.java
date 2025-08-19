package X;

import com.bytedance.android.live.ktv.common.util.KtvCommonConfigParams;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648580PPh extends AbstractC648660PPp {
    @Override // X.AbstractC648660PPp
    public final String LIZJ() {
        return "accompaniment_track";
    }

    @Override // X.AbstractC648660PPp
    public final String LIZLLL(KtvMusic music) {
        String str;
        Intrinsics.checkNotNullParameter(music, "music");
        C268450AXg c268450AXgLJIIIZ = music.LJIIIZ();
        if (c268450AXgLJIIIZ == null || (str = c268450AXgLJIIIZ.LIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // X.AbstractC648660PPp
    public final String LIZ(KtvMusic music) {
        Intrinsics.checkNotNullParameter(music, "music");
        C268450AXg c268450AXgLJIIIZ = music.LJIIIZ();
        if (c268450AXgLJIIIZ != null) {
            long j = c268450AXgLJIIIZ.LIZJ;
            if (j > 0) {
                String str = "accompaniment_" + j;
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
        C268450AXg c268450AXgLJIIIZ = music.LJIIIZ();
        if (c268450AXgLJIIIZ == null || (str = c268450AXgLJIIIZ.LJFF) == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(KtvCommonConfigParams.LIZ());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("musicPack");
        sb.append(str2);
        sb.append(music.LJIILIIL());
        sb.append(str2);
        sb.append("accompaniment");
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
