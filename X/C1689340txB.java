package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayDataType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0txB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689340txB {
    public static final /* synthetic */ C1689340txB LIZIZ = new C1689340txB();
    public final /* synthetic */ C1689350txC LIZ = C1689350txC.LIZ;

    public final C20106213ez LIZ(Aweme aweme, String id, Function1 function1) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LIZ(aweme, id, function1);
    }

    public final C20106213ez LIZIZ(Aweme aweme, Function1 function1) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LIZIZ(aweme, function1);
    }

    public final C20106213ez LIZLLL(VideoUrlModel urlModel, Function1 function1) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        return this.LIZ.LIZLLL(urlModel, function1);
    }

    public final InterfaceC1685040tqF LIZJ(String id, Video video, Function1<? super InterfaceC1685040tqF, Unit> function1) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(video, "video");
        this.LIZ.getClass();
        C20106213ez c20106213ez = new C20106213ez(id, DPlayDataType.VIDEO);
        function1.invoke(c20106213ez);
        c20106213ez.LJIIIZ = video;
        c20106213ez.LJJLI();
        return c20106213ez;
    }
}
