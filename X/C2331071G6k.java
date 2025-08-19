package X;

import android.text.TextUtils;
import com.bytedance.hotfix.runtime.PatchedClassInfo;
import java.io.File;
import java.util.List;

/* renamed from: X.1G6k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331071G6k extends C2331151G6s {
    public final File LIZJ;
    public final String LIZLLL;
    public String LJ;
    public List<PatchedClassInfo> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2331071G6k)) {
            return false;
        }
        C2331071G6k c2331071G6k = (C2331071G6k) obj;
        if (TextUtils.equals(this.LIZJ.getAbsolutePath(), c2331071G6k.LIZJ.getAbsolutePath()) && TextUtils.equals(this.LIZLLL, c2331071G6k.LIZLLL) && TextUtils.equals(this.LJ, c2331071G6k.LJ)) {
            return true;
        }
        return false;
    }

    public C2331071G6k(File file, String str) {
        this.LIZJ = file;
        this.LIZLLL = str;
    }
}
