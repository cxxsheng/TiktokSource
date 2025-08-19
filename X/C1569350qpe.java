package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LynxResourcePreload;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569350qpe implements InterfaceC1573100qvh, InterfaceC1573360qw7 {
    public static final /* synthetic */ int b = 0;
    public final C146D a;

    @Override // X.InterfaceC1573350qw6
    public final void LIZ() {
    }

    @Override // X.InterfaceC1573350qw6
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1573350qw6
    public final void onBind() {
    }

    @Override // X.InterfaceC1573350qw6
    public final void onUnBind() {
    }

    @Override // X.InterfaceC1573100qvh
    public final JSONArray LIZLLL() throws JSONException {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        LynxResourcePreload lynxResourcePreload;
        String absolutePath;
        View rootView;
        Context context;
        Aweme aweme2;
        C146D c146d = this.a;
        if (c146d == null || (aweme = c146d.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (lynxResourcePreload = awemeRawAdLIZIZ.getLynxResourcePreload()) == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        List<UrlModel> resourceUrls = lynxResourcePreload.getResourceUrls();
        if (resourceUrls != null) {
            for (UrlModel urlModel : resourceUrls) {
                StringBuilder sb = StringBuilderCache.get();
                C146D c146d2 = this.a;
                if (c146d2 != null && (rootView = c146d2.getRootView()) != null && (context = rootView.getContext()) != null) {
                    C146D c146d3 = this.a;
                    if (c146d3 != null) {
                        aweme2 = c146d3.getAweme();
                    } else {
                        aweme2 = null;
                    }
                    if (CommonAdDataBaseUtils.LJJJ(aweme2)) {
                        absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath();
                        Intrinsics.checkNotNull(absolutePath);
                    } else {
                        absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath();
                        Intrinsics.checkNotNull(absolutePath);
                    }
                } else {
                    absolutePath = "";
                }
                sb.append(absolutePath);
                sb.append("/transition/image/");
                String uri = urlModel.getUri();
                if (uri == null) {
                    uri = aweme.getAid();
                }
                sb.append(uri);
                String strRelease = StringBuilderCache.release(sb);
                if (!new File(strRelease).exists()) {
                    strRelease = null;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uri", urlModel.getUri());
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strRelease);
                jSONArray.put(jSONObject);
            }
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray;
    }

    public C1569350qpe(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = provider;
    }

    @Override // X.InterfaceC1573360qw7
    public final void LJJIIJZLJL(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = this.a.getAweme();
        if (aweme == null) {
            return;
        }
        SplashAdServices.LJI().LIZJ(this.a.getContext(), aweme, params);
    }

    @Override // X.InterfaceC1573360qw7
    public final void LJ(C1569150qpK logModel) {
        Context context;
        View rootView;
        Intrinsics.checkNotNullParameter(logModel, "logModel");
        Aweme aweme = this.a.getAweme();
        if (aweme == null || (context = this.a.getContext()) == null) {
            return;
        }
        IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
        String strLJII = logModel.LJII();
        C146D c146d = this.a;
        if (c146d != null) {
            rootView = c146d.getRootView();
        } else {
            rootView = null;
        }
        AdLynxCardManager.LIZ.LJIIJ(logModel, aweme, context, iAdOpenUtilsServiceLIZ.LJJIJL(rootView, aweme, strLJII), this.a.LIZLLL(), this.a.LJ());
    }
}
