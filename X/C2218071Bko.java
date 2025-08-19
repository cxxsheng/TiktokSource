package X;

import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2218071Bko {
    public static final SearchSynthesisBulletActivity LIZLLL(WeakReference<FragmentActivity> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "<this>");
        FragmentActivity fragmentActivity = weakReference.get();
        if (fragmentActivity == null || !(fragmentActivity instanceof SearchSynthesisBulletActivity)) {
            return null;
        }
        return (SearchSynthesisBulletActivity) fragmentActivity;
    }

    public static final String LJFF(Response response) {
        InputStream inputStreamProvideInputStream;
        Intrinsics.checkNotNullParameter(response, "<this>");
        if (!response.isSucceed() || (inputStreamProvideInputStream = response.provideInputStream()) == null) {
            return null;
        }
        return C1217340hft.LIZ(inputStreamProvideInputStream);
    }

    public static final WebView LJI(BulletContainerView bulletContainerView) {
        View viewRealView;
        Intrinsics.checkNotNullParameter(bulletContainerView, "<this>");
        IKitViewService kitView = bulletContainerView.getKitView();
        if (kitView != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if (!(viewRealView instanceof WebView)) {
            return null;
        }
        return (WebView) viewRealView;
    }

    public static final String LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            Uri uri = Uri.parse(str);
            return new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).fragment(uri.getFragment()).build().toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.TranscodeExtensionKt", "remq", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final void LIZ(WebView webView, String js) {
        Intrinsics.checkNotNullParameter(webView, "<this>");
        Intrinsics.checkNotNullParameter(js, "js");
        webView.evaluateJavascript(js, null);
    }

    public static final void LIZIZ(WebView webView, Function1<? super C2217561Bjz, Unit> callback) {
        Intrinsics.checkNotNullParameter(webView, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.invoke(new C2217561Bjz(webView));
    }

    public static final C2218011Bki LJ(View view, boolean z) {
        C2218011Bki c2218011Bki;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object tag = view.getTag();
        if ((tag instanceof C2218011Bki) && (c2218011Bki = (C2218011Bki) tag) != null) {
            return c2218011Bki;
        }
        if (!z) {
            return null;
        }
        view.setTag(new C2218011Bki());
        Object tag2 = view.getTag();
        if (!(tag2 instanceof C2218011Bki)) {
            return null;
        }
        return (C2218011Bki) tag2;
    }
}
