package X;

import android.content.Context;

/* renamed from: X.0kCJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1314320kCJ {
    public final Context LIZ;

    public abstract int LIZIZ();

    public abstract int LIZLLL();

    public abstract int LJFF();

    public abstract C1314450kCW LJI(C1314450kCW c1314450kCW);

    public String LIZ() {
        String string;
        Context context = this.LIZ;
        if (context == null || (string = context.getString(LIZIZ())) == null) {
            return "累了吧，休息一下";
        }
        return string;
    }

    public String LIZJ() {
        String string;
        Context context = this.LIZ;
        if (context == null || (string = context.getString(LIZLLL())) == null) {
            return "已到达你设置的休息时间";
        }
        return string;
    }

    public String LJ() {
        String string;
        Context context = this.LIZ;
        if (context == null || (string = context.getString(LJFF())) == null) {
            return "设定为提醒样式";
        }
        return string;
    }

    public AbstractC1314320kCJ(Context context) {
        this.LIZ = context;
    }
}
