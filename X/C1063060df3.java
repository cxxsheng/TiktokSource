package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.ButtonState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0df3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063060df3 {
    public final ButtonState LIZ;
    public final List<String> LIZIZ;
    public final List<Conversation> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1063060df3() {
        this((ButtonState) null, (List) (0 == true ? 1 : 0), 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1063060df3) {
            return CheckNpe.checkEqual(((C1063060df3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Mention2GroupButtonState:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1063060df3(ButtonState buttonState, List list, int i) {
        ArrayList arrayList;
        buttonState = (i & 1) != 0 ? ButtonState.HIDE : buttonState;
        list = (i & 2) != 0 ? new ArrayList() : list;
        if ((i & 4) != 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = null;
        }
        this(buttonState, (List<String>) list, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1063060df3(ButtonState state, List<String> mentionList, List<? extends Conversation> groups) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(mentionList, "mentionList");
        Intrinsics.checkNotNullParameter(groups, "groups");
        this.LIZ = state;
        this.LIZIZ = mentionList;
        this.LIZJ = groups;
    }
}
