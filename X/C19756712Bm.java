package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.12Bm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19756712Bm {

    @SerializedName("landscape_url")
    public String LIZ;

    @SerializedName("portrait_url")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C19756712Bm() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        String str = C19704211wL.LIZ;
        String str2 = C19704211wL.LIZIZ;
        sb.append(str2);
        sb.append("/obj/live-android/gamecp_xplay_landscape_loading_bg.png");
        this.LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(str2);
        sb2.append("/obj/live-android/gamecp_xplay_portrait_loading_bg.png");
        this.LIZIZ = StringBuilderCache.release(sb2);
    }
}
