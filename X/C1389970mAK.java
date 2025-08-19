package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.util.UriUtil;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Locale;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mAK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389970mAK extends C0H54 {
    public AsyncContext _async_context;

    @Override // X.C0H54
    public final void LIZ(Uri uri) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZIZ(uri);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static void LIZIZ(Uri uri) throws Throwable {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String realPathFromUri = UriUtil.getRealPathFromUri(C2317371Fga.LIZ.getContentResolver(), uri);
        if (realPathFromUri == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseScreenOperationObserver-ScreenShotObserver, absolutePath = ");
        sb.append(realPathFromUri);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        if (AppStatusManager.getInstance().isAppForeground()) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = realPathFromUri.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "screen", false, 2, (Object) null)) {
                CreativeMonitorExperiment.LJII("flashback_screen_shot", AFLambdaS387S0000000_29.get$arr$(143));
            }
        }
    }
}
