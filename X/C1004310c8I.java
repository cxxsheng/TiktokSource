package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0c8I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004310c8I {
    public static final C1004310c8I LIZ = new C1004310c8I();
    public static final Set<String> LIZIZ = new LinkedHashSet();

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPublishMessage(C1004320c8J publishMessage) {
        String aid;
        Intrinsics.checkNotNullParameter(publishMessage, "publishMessage");
        if (publishMessage.LIZ == 2) {
            Set<String> set = LIZIZ;
            Aweme aweme = publishMessage.LIZLLL;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            set.add(aid);
        }
    }
}
