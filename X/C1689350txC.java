package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayDataType;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0txC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689350txC {
    public static final C1689350txC LIZ = new C1689350txC();

    public final C20106213ez LIZIZ(Aweme aweme, Function1 function1) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        return LIZ(aweme, aid, function1);
    }

    public final C20106213ez LIZJ(String url, Function1 function1) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strLIZ = C0HGA.LIZ(url);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "md5(...)");
        C20106213ez c20106213ez = new C20106213ez(strLIZ, DPlayDataType.URL);
        if (function1 != null) {
            function1.invoke(c20106213ez);
        }
        c20106213ez.LJIIJJI = url;
        c20106213ez.LJJLI();
        return c20106213ez;
    }

    public final C20106213ez LIZLLL(VideoUrlModel urlModel, Function1 function1) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        String sourceId = urlModel.getSourceId();
        if (sourceId == null) {
            sourceId = "";
        }
        C20106213ez c20106213ez = new C20106213ez(sourceId, DPlayDataType.URL_MODEL);
        if (function1 != null) {
            function1.invoke(c20106213ez);
        }
        c20106213ez.LJIIL = urlModel;
        c20106213ez.LJJLI();
        return c20106213ez;
    }

    public final C20106213ez LIZ(Aweme aweme, String id, Function1 function1) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C20106213ez c20106213ez = new C20106213ez(id, DPlayDataType.AWEME);
        if (function1 != null) {
            function1.invoke(c20106213ez);
        }
        c20106213ez.LJIIIZ = aweme.getVideo();
        c20106213ez.LJIILIIL = Integer.valueOf(aweme.getAwemeType());
        String requestId = aweme.getRequestId();
        if (requestId == null) {
            requestId = "";
        }
        c20106213ez.LJIILJJIL = requestId;
        c20106213ez.LJJLI();
        return c20106213ez;
    }
}
