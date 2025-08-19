package X;

import com.ss.android.ugc.aweme.following.ui.moreOption.MoreOptionPopType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19457310xc extends AbstractC19457410xd {
    public final Function1<User, List<Class<? extends AbstractViewOnClickListenerC19455010xF>>> LIZIZ;
    public final Function1<User, List<Class<? extends AbstractViewOnClickListenerC19455010xF>>> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19457310xc) {
            return CheckNpe.checkEqual(((C19457310xc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BottomDialogOption:%s,%s", LIZ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C19457310xc(Function1<? super User, ? extends List<? extends Class<? extends AbstractViewOnClickListenerC19455010xF>>> getCardItems, Function1<? super User, ? extends List<? extends Class<? extends AbstractViewOnClickListenerC19455010xF>>> getListItems) {
        super(MoreOptionPopType.DIALOG);
        Intrinsics.checkNotNullParameter(getCardItems, "getCardItems");
        Intrinsics.checkNotNullParameter(getListItems, "getListItems");
        this.LIZIZ = getCardItems;
        this.LIZJ = getListItems;
    }
}
