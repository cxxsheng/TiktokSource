package X;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.io.IOException;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* renamed from: X.12Ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19774312Ig {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    public static boolean LIZIZ(Uri uri, final String tag, final boolean z, final boolean z2) {
        Uri uri2;
        boolean z3;
        Intrinsics.checkNotNullParameter(tag, "tag");
        boolean z4 = false;
        if (uri == null) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter != null && queryParameter.length() != 0) {
            uri2 = Uri.parse(queryParameter);
            Intrinsics.checkNotNull(uri2);
        } else {
            uri2 = uri;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = uri.getQueryParameter("adinfo_log_extra");
        boolean zEquals = TextUtils.equals(uri2.getQueryParameter("isAds"), ProfileManager.VERSION);
        boolean zEquals2 = TextUtils.equals(uri2.getQueryParameter("is_short_link"), ProfileManager.VERSION);
        final boolean zEquals3 = TextUtils.equals(uri2.getQueryParameter("should_post_click_event"), ProfileManager.VERSION);
        if (!zEquals) {
            return false;
        }
        if (zEquals2) {
            Request.Builder builder = new Request.Builder();
            builder.url(uri2.toString());
            builder.head();
            new OkHttpClient().newCall(builder.build()).enqueue(new Callback() { // from class: X.0it4
                public final /* synthetic */ String LJFF = "qrcode";

                @Override // okhttp3.Callback
                public final void onFailure(Call call, IOException e) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.String] */
                /* JADX WARN: Type inference failed for: r0v30, types: [T, java.lang.String] */
                @Override // okhttp3.Callback
                public final void onResponse(Call call, Response response) {
                    boolean z5;
                    boolean z6;
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    String string = response.request().url().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    Uri uri3 = Uri.parse(string);
                    String str = objectRef.element;
                    boolean z7 = false;
                    if (str != null && str.length() != 0) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (z5) {
                        objectRef.element = uri3.getQueryParameter("adinfo_log_extra");
                    }
                    String queryParameter2 = uri3.getQueryParameter("adinfo_cid");
                    String str2 = objectRef.element;
                    if (str2 == null || str2.length() == 0) {
                        try {
                            String queryParameter3 = uri3.getQueryParameter("schema");
                            if (queryParameter3 != null && queryParameter3.length() != 0) {
                                Uri uri4 = Uri.parse(uri3.getQueryParameter("schema"));
                                objectRef.element = uri4.getQueryParameter("adinfo_log_extra");
                                queryParameter2 = uri4.getQueryParameter("adinfo_cid");
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.add17.AdDeeplinkHelper$handleXianshiguangUri$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    if (z) {
                        String str3 = objectRef.element;
                        if (zEquals3 && z2) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        C19774312Ig.LIZ(queryParameter2, str3, string, z6, true);
                    }
                    if (zEquals3 && z2) {
                        z7 = true;
                    }
                    C19774312Ig.LIZJ(queryParameter2, objectRef.element, tag, this.LJFF, z7);
                }
            });
            return true;
        }
        CharSequence charSequence = (CharSequence) objectRef.element;
        if (charSequence == null || charSequence.length() == 0) {
            objectRef.element = uri2.getQueryParameter("adinfo_log_extra");
        }
        String queryParameter2 = uri2.getQueryParameter("adinfo_cid");
        if (z) {
            String str = (String) objectRef.element;
            String string = uri2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (zEquals3 && z2) {
                z3 = true;
            } else {
                z3 = false;
            }
            LIZ(queryParameter2, str, string, z3, false);
        }
        if (zEquals3 && z2) {
            z4 = true;
        }
        LIZJ(queryParameter2, (String) objectRef.element, tag, "qrcode", z4);
        return true;
    }

    public static void LIZJ(String str, String str2, String str3, String str4, boolean z) {
        if (z && str != null) {
            C19818112Zc c19818112ZcLIZJ = C19818012Zb.LIZJ(str3, "click", str, str2, null, null, Boolean.FALSE, null);
            c19818112ZcLIZJ.LIZLLL(str4, "refer");
            c19818112ZcLIZJ.LJIIIZ();
        }
    }

    public static void LIZ(String str, String str2, String str3, boolean z, boolean z2) {
        Uri uri = Uri.parse(str3);
        Bundle bundle = new Bundle();
        bundle.putString("ad_id", str);
        bundle.putString("bundle_download_app_log_extra", str2);
        bundle.putBoolean("should_post_click_event", z);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNull(queryParameterNames);
        for (String str4 : queryParameterNames) {
            if (!str4.equals("adinfo_log_extra") && !str4.equals("schema")) {
                builderClearQuery.appendQueryParameter(str4, uri.getQueryParameter(str4));
            }
            if (str4.equals("schema")) {
                try {
                    Uri uri2 = Uri.parse(uri.getQueryParameter(str4));
                    Set<String> queryParameterNames2 = uri2.getQueryParameterNames();
                    Uri.Builder builderClearQuery2 = uri2.buildUpon().clearQuery();
                    Intrinsics.checkNotNull(queryParameterNames2);
                    for (String str5 : queryParameterNames2) {
                        if (!str5.equals("adinfo_log_extra")) {
                            builderClearQuery2.appendQueryParameter(str5, uri2.getQueryParameter(str5));
                        }
                    }
                    builderClearQuery.appendQueryParameter(str4, builderClearQuery2.toString());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.add17.add18", "hlonur", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        String string = builderClearQuery.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1550360qL1 c1550360qL1 = new C1550360qL1(AppContextManager.INSTANCE.getApplicationContext());
        c1550360qL1.LIZIZ = string;
        c1550360qL1.LIZJ = bundle;
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ != null) {
            iAdContainerServiceLIZIZ.LJIJJLI(c1550360qL1);
        }
        if (z2) {
            String string2 = bundle.getString("ad_id");
            String string3 = bundle.getString("bundle_download_app_log_extra");
            C1007470cDO c1007470cDO = new C1007470cDO();
            c1007470cDO.LJFF("cid", string2);
            c1007470cDO.LJFF("log_extra", string3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("short_url_to_long", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.commercialize.addeeplink.AdDeeplinkHelper", "com.ss.android.ugc.aweme.commercialize.addeeplink.AdDeeplinkHelper", "sendShortUrlToLongEvent", "(Landroid/os/Bundle;)V", "0");
        }
    }
}
