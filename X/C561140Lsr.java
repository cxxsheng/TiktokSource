package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.ApplyStatusCode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Lsr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C561140Lsr {
    public IMUser LIZ;
    public String LIZIZ;
    public Conversation LIZJ;
    public String LIZLLL;
    public long LJ;
    public ApplyStatusCode LJFF = ApplyStatusCode.INVALID;
    public long LJI;
    public ArrayList<String> LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public List<String> LJIIL;
    public boolean LJIILIIL;
    public Function0<Unit> LJIILJJIL;
    public String LJIILL;
    public IMUser LJIILLIIL;
    public String LJIIZILJ;
    public int LJIJ;
    public Map<String, String> LJIJI;

    public final void LIZ() {
        Function0<Unit> function0;
        if (this.LIZ != null && this.LIZJ != null && (function0 = this.LJIILJJIL) != null) {
            function0.invoke();
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplyModel(userId=");
        sb.append(this.LIZIZ);
        sb.append(", applyStatus=");
        sb.append(this.LJFF);
        sb.append(", createTime=");
        sb.append(this.LJI);
        sb.append(", applyTagType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
