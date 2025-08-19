package X;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.INetworkApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.teen.recommendfeed.precache.TeenCacheHelper;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0I1X, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I1X {
    public final C0GCC LIZ = new C0GCC(CoroutineExceptionHandler.Key);

    public final void LIZ(Aweme aweme) {
        List<String> urlList;
        LinkedHashMap linkedHashMap;
        Pair<String, String> url;
        String str;
        String str2;
        VideoUrlModel playAddr;
        if (aweme != null && aweme.getVideo() != null) {
            Lazy lazy = TeenCacheHelper.LIZ;
            Video video = aweme.getVideo();
            String str3 = null;
            if (video != null && (playAddr = video.getPlayAddr()) != null) {
                urlList = playAddr.getUrlList();
            } else {
                urlList = null;
            }
            if (urlList != null) {
                List<String> urlList2 = video.getPlayAddr().getUrlList();
                Intrinsics.checkNotNull(urlList2);
                if (urlList2.size() > 0) {
                    List<String> urlList3 = video.getPlayAddr().getUrlList();
                    Intrinsics.checkNotNull(urlList3);
                    str3 = urlList3.get(0);
                }
            }
            final String aid = aweme.getAid();
            if (!TextUtils.isEmpty(str3) && (url = UrlUtils.parseUrl(str3, (linkedHashMap = new LinkedHashMap()))) != null && (str = (String) url.first) != null && (str2 = (String) url.second) != null) {
                try {
                    ((INetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str).skipCommonBusiness().build().create(INetworkApi.class)).downloadFile(false, -1, str2, linkedHashMap).enqueue(new Callback<TypedInput>() { // from class: com.ss.android.ugc.aweme.teen.recommendfeed.precache.TeenNetworkVideoDownloader$downloadVideo$1
                        @Override // com.bytedance.retrofit2.Callback
                        public final void onFailure(Call<TypedInput> call, Throwable t2) {
                            Intrinsics.checkNotNullParameter(call, "call");
                            Intrinsics.checkNotNullParameter(t2, "t");
                        }

                        @Override // com.bytedance.retrofit2.Callback
                        public final void onResponse(Call<TypedInput> call, SsResponse<TypedInput> response) {
                            Intrinsics.checkNotNullParameter(call, "call");
                            Intrinsics.checkNotNullParameter(response, "response");
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(this.a.LIZ)), null, null, new TeenNetworkVideoDownloader$downloadVideo$1$onResponse$1(this.a, response, aid, null), 3, null);
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.rec6.pre9.tee5", "dowvi", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(6, "TeenNetworkVideoDownloader", String.valueOf(e.getMessage()));
                }
            }
        }
    }
}
