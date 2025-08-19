package X;

import android.text.TextUtils;
import com.ixigua.downloader.pojo.Task;

/* renamed from: X.12ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19848912ea {
    public String LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJFF;
    public int LJ = 5;
    public long LJI = 2000;

    public final Task LIZ() {
        if (!TextUtils.isEmpty(this.LIZ)) {
            if (!TextUtils.isEmpty(this.LIZIZ)) {
                return new Task(this, null);
            }
            throw new IllegalArgumentException("url is empty");
        }
        throw new IllegalArgumentException("path is empty");
    }

    public final void LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LIZ = str;
            return;
        }
        throw new IllegalArgumentException("path is empty");
    }

    public final void LIZJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LIZIZ = str;
            return;
        }
        throw new IllegalArgumentException("url is empty");
    }
}
