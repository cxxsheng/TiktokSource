package X;

import O.O;
import com.ixigua.downloader.pojo.Task;
import java.io.File;
import java.net.URI;

/* renamed from: X.12eX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19848612eX {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public Task LJII;

    public final String LIZ() {
        String strSubstring;
        new StringBuilder();
        String str = C19848712eY.LIZJ;
        String str2 = File.separator;
        String str3 = this.LIZ;
        String str4 = this.LIZIZ;
        try {
            String path = new URI(this.LIZJ).getPath();
            strSubstring = path.substring(path.lastIndexOf(47) + 1);
        } catch (Exception unused) {
            strSubstring = this.LIZJ;
        }
        return O.C(str, str2, str3, str2, str4, str2, strSubstring);
    }

    public final synchronized Task LIZIZ() {
        if (this.LJII == null) {
            C19848912ea c19848912ea = new C19848912ea();
            c19848912ea.LIZIZ(LIZ());
            c19848912ea.LIZJ(this.LIZJ);
            c19848912ea.LIZJ = this.LJFF;
            c19848912ea.LIZLLL = this.LJI;
            c19848912ea.LJFF = false;
            c19848912ea.LJ = 5;
            this.LJII = c19848912ea.LIZ();
        }
        return this.LJII;
    }

    public C19848612eX(C19848812eZ c19848812eZ) {
        this.LIZ = c19848812eZ.LIZ;
        this.LIZIZ = c19848812eZ.LIZIZ;
        this.LIZJ = c19848812eZ.LIZJ;
        this.LIZLLL = c19848812eZ.LIZLLL;
        this.LJ = c19848812eZ.LJ;
        this.LJFF = c19848812eZ.LJFF;
        this.LJI = c19848812eZ.LJI;
    }
}
