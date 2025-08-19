package X;

import com.ss.android.ugc.aweme.story.api.model.AwemeWithComment;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kRB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323540kRB {
    public static final Set<InterfaceC1323550kRC> LIZ = new LinkedHashSet();

    public static void LIZ(AwemeWithComment awemeWithComment) {
        Intrinsics.checkNotNullParameter(awemeWithComment, "awemeWithComment");
        Iterator<InterfaceC1323550kRC> it = LIZ.iterator();
        while (it.hasNext()) {
            it.next().W1(awemeWithComment);
        }
    }
}
