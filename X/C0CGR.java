package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0CGR, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CGR {
    public final int LIZ;
    public final int LIZIZ;

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvatarAction(desc=");
        int i = this.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                str = "未知动作";
                            } else {
                                str = "放下麦克风";
                            }
                        } else {
                            str = "高潮唱歌";
                        }
                    } else {
                        str = "正常唱歌";
                    }
                } else {
                    str = "拿起麦克风";
                }
            } else {
                str = "打招呼";
            }
        } else {
            str = "null";
        }
        sb.append(str);
        sb.append(", action=");
        sb.append(this.LIZ);
        sb.append(", playCount=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CGR(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
