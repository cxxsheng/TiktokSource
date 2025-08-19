package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0hbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214500hbJ {
    public String LIZ;
    public String LIZIZ;
    public C1214490hbI LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SurveyResponse{msg='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", code='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", data=");
        sb.append(this.LIZJ.toString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
