package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0PYS, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PYS {
    public static boolean LJ;
    public boolean LIZ;
    public Boolean LIZIZ;
    public Boolean LIZJ;
    public Boolean LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LyricStateRecord(mId=");
        sb.append(0L);
        sb.append(", emptyViewVisible=");
        sb.append(this.LIZ);
        sb.append(", emptyViewState=");
        sb.append(0);
        sb.append(", singingDuration=");
        sb.append((Object) null);
        sb.append(", singingStartTime=");
        sb.append((Object) null);
        sb.append(", isLyricVisible=");
        sb.append(this.LIZIZ);
        sb.append(", isLyricInfoPrepare=");
        sb.append(this.LIZJ);
        sb.append(", showState=");
        sb.append((Object) null);
        sb.append(", haveUrl=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
