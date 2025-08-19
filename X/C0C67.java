package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0C67, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C67 {
    public static final String LJ;

    @SerializedName("enable")
    public boolean LIZ = true;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean LIZ() {
        return this.LIZ;
    }

    static {
        boolean z = LiveFlavorUtils.isDouyin;
        LJ = "lf1-webcastcdn-tos.douyinstatic.com";
    }

    public C0C67() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        String str = LJ;
        sb.append(str);
        sb.append("/obj/live-android/anchor_leave_tip.webp");
        this.LIZIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(str);
        sb2.append("/obj/live-android/link_toolbar_icon_matching.webp");
        StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append(str);
        sb3.append("/obj/live-android/link_toolbar_icon_waiting.webp");
        StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("https://");
        sb4.append(str);
        sb4.append("/obj/live-android/link_toolbar_icon_matching_38px.webp");
        this.LIZJ = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("https://");
        sb5.append(str);
        sb5.append("/obj/live-android/link_toolbar_icon_waiting_38px.webp");
        this.LIZLLL = StringBuilderCache.release(sb5);
    }
}
