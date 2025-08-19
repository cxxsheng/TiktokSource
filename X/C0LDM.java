package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0LDM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LDM {
    public static void LIZ(FragmentActivity context, ShareDataWrapService wrap, String path, Function3 onSuccess, Function4 onError) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        wrap.LIZ.abilityService().infoService().importLegal(context, path, true, (int) wrap.LIZ.albumService().getAlbumImportConfig().getVideoMaxDuration(), (int) wrap.LIZ.albumService().getAlbumImportConfig().getVideoMinDuration(), onSuccess, onError);
    }

    public static void LIZIZ(FragmentActivity activity, ShareContext shareModel, ShareDataWrapService wrap, InterfaceC544500LGz interfaceC544500LGz, String creationId, Function1 next, Function1 failedCallback) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(shareModel, "shareModel");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(failedCallback, "failedCallback");
        C0LDI.LIZIZ(activity, wrap, shareModel, creationId, false, interfaceC544500LGz, next, failedCallback);
    }
}
