package X;

import com.bytedance.android.annie.Annie;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Charsets;

/* renamed from: X.02ih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C707202ih {
    public static final Map LIZ(final C1537780q0j loader, final String relativePath) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        return MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(((InterfaceC1537190pzm) Annie.LJIIIZ(InterfaceC1537190pzm.class, "host")).LJIIZILJ()), new Function1<String, Pair<? extends String, ? extends BufferedReader>>() { // from class: com.bytedance.android.annie.protobuf.FileContentUtilKt$readerMapFromPrefetchChannels$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends BufferedReader> invoke(String str) {
                String channel = str;
                Intrinsics.checkNotNullParameter(channel, "channel");
                InputStream inputStreamLIZ = loader.LIZ(relativePath, channel);
                if (inputStreamLIZ != null) {
                    Reader inputStreamReader = new InputStreamReader(inputStreamLIZ, Charsets.UTF_8);
                    if (!(inputStreamReader instanceof BufferedReader)) {
                        inputStreamReader = new BufferedReader(inputStreamReader, 8192);
                    }
                    return new Pair<>(channel, inputStreamReader);
                }
                return null;
            }
        }));
    }
}
