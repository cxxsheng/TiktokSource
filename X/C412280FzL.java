package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.interaction.mention.feed.api.MentionFeedApi;
import com.ss.android.ugc.aweme.interaction.mention.feed.bean.MentionFeedResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412280FzL {
    public static final MentionFeedApi LIZ = (MentionFeedApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(MentionFeedApi.class);

    public static Observable LIZ(List list, String str, String str2, int i, Integer num, List mentionFeedMark, Integer num2) {
        String json;
        String string;
        Intrinsics.checkNotNullParameter(mentionFeedMark, "mentionFeedMark");
        String str3 = null;
        try {
            json = new Gson().toJson(mentionFeedMark);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.men2.f.api.men5", "gmenfev1li", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(e.toString());
            json = null;
        }
        MentionFeedApi mentionFeedApi = LIZ;
        if (list != null && (string = list.toString()) != null) {
            str3 = string;
        }
        Observable<MentionFeedResponse> observableObserveOn = mentionFeedApi.getMentionFeedV1(str3, str, str2, num, json, i, num2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static Observable LIZIZ(List list, String str, String str2, String str3, int i, Long l, Integer num, Integer num2) {
        String string;
        MentionFeedApi mentionFeedApi = LIZ;
        if (list == null || (string = list.toString()) == null) {
            string = null;
        }
        Observable<MentionFeedResponse> observableObserveOn = mentionFeedApi.getMentionFeedV2(string, str, str2, str3, i, l, num, num2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
