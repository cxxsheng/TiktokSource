package X;

import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.GroupDataAccessor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dQt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054280dQt extends AbstractC1055390dSg {
    public final /* synthetic */ C1054290dQu LIZ;

    @Override // X.AbstractC1055390dSg
    public final InterfaceC1052840dOZ LIZ() {
        return null;
    }

    @Override // X.AbstractC1055390dSg
    public final String LJ() {
        this.LIZ.getClass();
        return "message";
    }

    @Override // X.AbstractC1055390dSg
    public final Integer LIZJ() {
        return Integer.valueOf(this.LIZ.LIZJ);
    }

    @Override // X.AbstractC1055390dSg
    public final Aweme LIZIZ() {
        Integer num = this.LIZ.LJII;
        if (num != null && num.intValue() != 0) {
            return null;
        }
        return this.LIZ.LIZ;
    }

    @Override // X.AbstractC1055390dSg
    public final CommentRoot<?> LIZLLL() {
        Integer num = this.LIZ.LJII;
        if (num != null && num.intValue() != 0) {
            C1054290dQu c1054290dQu = this.LIZ;
            if (Intrinsics.areEqual(String.valueOf(c1054290dQu.LJII), "1201")) {
                final C1051920dN5 c1051920dN5 = new C1051920dN5(c1054290dQu.LJI, c1054290dQu.LIZ);
                CommentRoot<?> commentRoot = new CommentRoot<>(c1051920dN5.getGroupId(), String.valueOf(c1054290dQu.LJII));
                commentRoot.setGroupData(c1051920dN5);
                commentRoot.setGroupDataAccessor(new GroupDataAccessor<C1051920dN5>(c1051920dN5) { // from class: X.0dR4
                });
                return commentRoot;
            }
            return new CommentRoot<>(String.valueOf(c1054290dQu.LJI), String.valueOf(c1054290dQu.LJII));
        }
        return super.LIZLLL();
    }

    public C1054280dQt(C1054290dQu c1054290dQu) {
        this.LIZ = c1054290dQu;
    }
}
