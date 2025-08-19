package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.VisualSpeechParagraph;
import java.util.List;

/* renamed from: X.0KnB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532140KnB {
    public static final /* synthetic */ int LJ = 0;

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("status_msg")
    public String LIZIZ;

    @SerializedName("paragraphs")
    public List<VisualSpeechParagraph> LIZJ;
    public Throwable LIZLLL;

    public final void LIZLLL() {
        this.LIZ = -1;
    }

    public final List<VisualSpeechParagraph> LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.LIZ == 3003006) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisualSpeechResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", paragraphs=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJ(String str) {
        this.LIZIZ = str;
    }
}
