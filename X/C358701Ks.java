package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.01Ks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C358701Ks {

    @SerializedName("welcome_words_show_status")
    public Integer LIZ;

    @SerializedName("enter_greet")
    public Long LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{welcomeWordsShowStatus ");
        sb.append(this.LIZ);
        sb.append(", enterGreetTimeStamp ");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
