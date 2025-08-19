package X;

import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0638, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class AnonymousClass0638 implements OnMessageListener {
    public final Set<Integer> a;
    public final Set<String> b;
    public final C1916907Wa c;

    public AnonymousClass0638(Set<Integer> messageTypes, Set<String> messageMethods, C1916907Wa replayConfig) {
        Intrinsics.checkNotNullParameter(messageTypes, "messageTypes");
        Intrinsics.checkNotNullParameter(messageMethods, "messageMethods");
        Intrinsics.checkNotNullParameter(replayConfig, "replayConfig");
        this.a = messageTypes;
        this.b = messageMethods;
        this.c = replayConfig;
    }

    public /* synthetic */ AnonymousClass0638(Set set, Set set2, int i) {
        C1916907Wa c1916907Wa;
        set2 = (i & 2) != 0 ? SetsKt__SetsKt.emptySet() : set2;
        if ((i & 4) != 0) {
            c1916907Wa = new C1916907Wa(0);
        } else {
            c1916907Wa = null;
        }
        this((Set<Integer>) set, (Set<String>) set2, c1916907Wa);
    }
}
