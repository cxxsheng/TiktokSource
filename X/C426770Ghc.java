package X;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketDefaultSettings;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ghc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426770Ghc {
    public static final String LIZ(int i) throws Resources.NotFoundException {
        Resources resources = C2268221DjV.LIZIZ().getResources();
        RedPacketDefaultSettings redPacketDefaultSettings = RedPacketSettings.LIZ;
        String string = resources.getString(i, RedPacketSettings.LIZJ.getValue());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
