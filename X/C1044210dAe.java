package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0dAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044210dAe extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final Set<String> a = new LinkedHashSet();
    public final Set<String> b = new LinkedHashSet();
    public final Set<String> c = new LinkedHashSet();
    public InterfaceC2377009Cz d;

    public final int Yk1() {
        int size = this.a.size();
        this.a.clear();
        return size;
    }

    public final int Zk1() {
        int size = this.b.size();
        this.b.clear();
        return size;
    }

    public final void al1(Comment comment) {
        if (comment != null) {
            if (!C1044220dAf.LIZ(comment) && comment.getCommentType() != 0) {
                if (C1044220dAf.LIZIZ(comment)) {
                    String cid = comment.getCid();
                    if (cid == null && (cid = comment.getFakeId()) == null) {
                        return;
                    }
                    this.b.add(cid);
                    this.c.add(cid);
                    return;
                }
                return;
            }
            String cid2 = comment.getCid();
            if (cid2 == null && (cid2 = comment.getFakeId()) == null) {
                return;
            }
            this.a.add(cid2);
            this.c.add(cid2);
        }
    }
}
