package com.bytedance.android.live.broadcast.bgbroadcast.game.audioplayback;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AudioPlayBackCaptureStrategy {
    public static final Lazy<List<String>> LIZ = LazyKt__LazyJVMKt.lazy((AudioPlayBackCaptureStrategy$settings$1) new Function0<List<? extends String>>() { // from class: com.bytedance.android.live.broadcast.bgbroadcast.game.audioplayback.AudioPlayBackCaptureStrategy$settings$1
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            return new SSettingKey<List<? extends String>>() { // from class: X.01jL
                {
                    new ArrayList();
                    new ArrayList();
                }
            }.getValue();
        }
    });

    public static boolean LIZ(String brand) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setting = ");
        Lazy<List<String>> lazy = LIZ;
        sb.append(lazy.getValue());
        ALogger.i("AudioPlayBackCaptureStrategy", StringBuilderCache.release(sb));
        List<String> value = lazy.getValue();
        if (value != null) {
            return value.contains(brand);
        }
        return false;
    }
}
