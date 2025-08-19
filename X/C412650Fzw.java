package X;

import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.profile.survey.v2.SurveyV2Api;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412650Fzw {
    public static final /* synthetic */ C412650Fzw LIZ = new C412650Fzw();
    public static final SurveyV2Api LIZIZ;

    static {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(SurveyV2Api.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (SurveyV2Api) objCreate;
    }
}
