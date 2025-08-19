package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8404039z {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(EventMapBuilder eventMapBuilder, FragmentActivity fragmentActivity) {
        Aweme awemeAl1;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (fragmentActivity != null && (awemeAl1 = C2002107m4.al1(fragmentActivity)) != null) {
            eventMapBuilder.appendParam("group_id", awemeAl1.getAid());
            eventMapBuilder.appendParam("author_id", awemeAl1.getAuthorUid());
        }
    }
}
