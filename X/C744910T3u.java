package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C744910T3u {
    public static final void LIZ(EventMapBuilder builder, InterfaceC744940T3x dataProvider) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        builder.appendParam("source_fps", String.valueOf(dataProvider.LJIIZILJ()));
        builder.appendParam("source_resolution", dataProvider.LJII());
        InterfaceC744920T3v interfaceC744920T3vLi = dataProvider.Li();
        if (interfaceC744920T3vLi != null) {
            builder.appendParam("source_file_bitrate", String.valueOf(interfaceC744920T3vLi.LJJIIZI()));
            builder.appendParam("source_duration", String.valueOf(interfaceC744920T3vLi.LJJIIZ()));
            File file = new File(interfaceC744920T3vLi.LJJIII());
            if (file.isFile() && file.exists()) {
                String str = String.format(Locale.US, "%d", Arrays.copyOf(new Object[]{Long.valueOf(file.length() / 1024)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                builder.appendParam("source_file_size", str);
            }
        }
    }
}
