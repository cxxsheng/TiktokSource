package X;

import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iC3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237280iC3 {
    public static final File LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String channelPath = GeckoUtils.getChannelPath("offlineX", C1532150pre.LJ.LIZ(), "pns_ruler");
        if (channelPath != null) {
            return new File(channelPath, name);
        }
        return null;
    }
}
