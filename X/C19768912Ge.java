package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.api.Api;

/* renamed from: X.12Ge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19768912Ge {
    public static final String LIZ;
    public static final String[] LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        String str = Api.LIZIZ;
        sb.append(str);
        sb.append("/check_version/v6/");
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("/check_version/v7/");
        LIZ = StringBuilderCache.release(sb2);
        LIZIZ = new String[]{"wo", "SAMSUNG", "google", "91dingzhi", "playback_simulator_test"};
    }
}
