package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import java.util.List;

/* renamed from: X.16EX, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16EX {
    public final int LIZ;
    public final int LIZIZ;
    public final Object LIZJ;
    public Object LIZLLL;
    public final String LJ;
    public boolean LJFF;
    public CreateBaseAwemeResponse LJI;
    public List<User> LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public boolean LJIILL;
    public int LJIILLIIL;
    public AwemeDraft LJIIZILJ;
    public Boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;

    public C16EX() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishStatus{status=");
        sb.append(this.LIZ);
        sb.append(", progress=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C16EX(int i) {
        this.LJIILLIIL = -1;
        this.LJIJI = false;
        this.LJIJJ = false;
        this.LJIJJLI = false;
        this.LIZ = i;
    }

    public C16EX(int i, int i2, String str, Object obj) {
        this.LJIILLIIL = -1;
        this.LJIJI = false;
        this.LJIJJ = false;
        this.LJIJJLI = false;
        this.LIZJ = obj;
        this.LIZIZ = i2;
        this.LIZ = i;
        this.LJ = str;
    }
}
