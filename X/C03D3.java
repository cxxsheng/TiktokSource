package X;

import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03D3, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03D3 extends AbstractC8145030a {
    public static final C03D3 c = new C03D3();
    public static List<String> d = CollectionsKt__CollectionsKt.emptyList();
    public static final String e = "medium_video_back_foreground_gids";

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return e;
    }

    @Override // X.AbstractC8145030a
    public final void LJIIIZ(C030M context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a.LIZ(CollectionsKt___CollectionsKt.joinToString$default(d, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        d = CollectionsKt__CollectionsKt.emptyList();
    }
}
