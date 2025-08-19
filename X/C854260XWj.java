package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.aweme.novelapi.INovelService;
import com.bytedance.ies.ugc.aweme.novelapi.NovelServiceProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.R;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0XWj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C854260XWj extends Fragment implements SceneInterface {
    public LinearLayout c;
    public BulletContainerView d;
    public final String e;
    public String f;
    public View g;
    public long h;
    public final C854230XWg j;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/novelapi/webview/NovelChannelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NovelChannelFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        BulletContainerView bulletContainerView = this.d;
        if (bulletContainerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(bulletContainerView);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws JSONException, NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.h != 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.h;
            this.h = 0L;
            INovelService iNovelServiceLIZ = NovelServiceProxy.LIZ();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("all_time", jElapsedRealtime);
            iNovelServiceLIZ.novelChannelFragmentMonitor("novel_channel_fragment_resume_time", jSONObject, jSONObject2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0XWg] */
    public C854260XWj() throws UnsupportedEncodingException {
        String lowerCase;
        String string;
        String channelSchema = C779820Ubh.LIZ;
        Intrinsics.checkNotNullParameter(channelSchema, "channelSchema");
        this.e = "";
        this.f = "";
        this.j = new IBulletLifeCycle.Base() { // from class: X.0XWg
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                ALog.d("NovelChannelFragment", "[onLoadStart]");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onLoadFail] ");
                sb.append(uri);
                ALog.e("NovelChannelFragment", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                WebView webView;
                Intrinsics.checkNotNullParameter(uri, "uri");
                ALog.d("NovelChannelFragment", "[onLoadUriSuccess]");
                C854260XWj c854260XWj = this.a;
                View viewRealView = null;
                if (iKitViewService != null) {
                    viewRealView = iKitViewService.realView();
                }
                c854260XWj.g = viewRealView;
                View view = this.a.g;
                if ((view instanceof WebView) && (webView = (WebView) view) != null) {
                    webView.setOverScrollMode(2);
                }
            }
        };
        Uri uri = Uri.parse(channelSchema);
        String queryParameter = uri.getQueryParameter("novel_page_type");
        if (queryParameter != null && (string = StringsKt__StringsKt.trim((CharSequence) queryParameter).toString()) != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            lowerCase = string.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (Intrinsics.areEqual(lowerCase, "novel_webview") || Intrinsics.areEqual(lowerCase, "novel_lynxview")) {
            this.e = lowerCase;
        }
        String queryParameter2 = uri.getQueryParameter("url");
        String strDecode = URLDecoder.decode(queryParameter2 == null ? "" : queryParameter2, "utf-8");
        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
        this.f = strDecode;
        String queryParameter3 = uri.getQueryParameter("data_url");
        Intrinsics.checkNotNullExpressionValue(URLDecoder.decode(queryParameter3 != null ? queryParameter3 : "", "utf-8"), "decode(...)");
        NovelServiceProxy.LIZ().preLoadChannel();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.h = SystemClock.elapsedRealtime();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        boolean z;
        String strRelease;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a87, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        this.d = new BulletContainerView(context, null, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            linearLayout.addView(this.d, layoutParams);
        }
        if (this.e.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || this.f.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onError] ");
            sb.append("no url");
            ALog.e("NovelChannelFragment", StringBuilderCache.release(sb));
        }
        String strAppendStartTimeParaToUrl = NovelServiceProxy.LIZ().appendStartTimeParaToUrl(this.f);
        this.f = strAppendStartTimeParaToUrl;
        String strAddCommonParams = AppLog.addCommonParams(strAppendStartTimeParaToUrl, false);
        Intrinsics.checkNotNullExpressionValue(strAddCommonParams, "addCommonParams(...)");
        this.f = strAddCommonParams;
        String str = this.e;
        if (Intrinsics.areEqual(str, "novel_webview")) {
            String str2 = C779820Ubh.LIZ;
            String url = this.f;
            Intrinsics.checkNotNullParameter(url, "url");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sslocal://webview/?url=");
            sb2.append(URLEncoder.encode(url, "utf-8"));
            strRelease = StringBuilderCache.release(sb2);
        } else if (Intrinsics.areEqual(str, "novel_lynxview")) {
            String str3 = C779820Ubh.LIZ;
            String url2 = this.f;
            Intrinsics.checkNotNullParameter(url2, "url");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sslocal://lynxview/?url=");
            sb3.append(URLEncoder.encode(url2, "utf-8"));
            strRelease = StringBuilderCache.release(sb3);
        } else {
            strRelease = "";
        }
        if (strRelease.length() > 0) {
            BulletContainerView bulletContainerView = this.d;
            if (bulletContainerView != null) {
                Uri uri = Uri.parse(strRelease);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                bulletContainerView.loadUri(uri, null, null, this.j);
            }
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[start] failed ");
            sb4.append(this.f);
            ALog.e("NovelChannelFragment", StringBuilderCache.release(sb4));
        }
        return this.c;
    }
}
