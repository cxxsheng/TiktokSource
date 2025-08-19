package com.bytedance.android.live.browser.jsbridge.protobuf;

import X.C1482060oYr;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistribution;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Charsets;

/* loaded from: classes.dex */
public final class FileContentUtilKt {
    public static final Map<String, BufferedReader> LIZ(final String relativePath) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        List<String> DOUYIN_CHANNEL_LIST = C1482060oYr.LIZ;
        Intrinsics.checkNotNullExpressionValue(DOUYIN_CHANNEL_LIST, "DOUYIN_CHANNEL_LIST");
        return MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(DOUYIN_CHANNEL_LIST), new Function1<String, Pair<? extends String, ? extends BufferedReader>>() { // from class: com.bytedance.android.live.browser.jsbridge.protobuf.FileContentUtilKt$readerMapFromAllChannels$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends BufferedReader> invoke(String str) {
                String str2 = str;
                LiveResourcesDistribution liveResourcesDistribution = LiveResourcesDistribution.INSTANCE;
                String str3 = relativePath;
                Intrinsics.checkNotNull(str2);
                InputStream prefetchDataForPath = liveResourcesDistribution.getPrefetchDataForPath(str3, str2);
                if (prefetchDataForPath != null) {
                    Reader inputStreamReader = new InputStreamReader(prefetchDataForPath, Charsets.UTF_8);
                    if (!(inputStreamReader instanceof BufferedReader)) {
                        inputStreamReader = new BufferedReader(inputStreamReader, 8192);
                    }
                    return new Pair<>(str2, inputStreamReader);
                }
                return null;
            }
        }));
    }
}
