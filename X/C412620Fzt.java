package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.chapter.ChapterRetrofitApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412620Fzt {
    public static final /* synthetic */ C412620Fzt LIZ = new C412620Fzt();

    public static ChapterRetrofitApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(ChapterRetrofitApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (ChapterRetrofitApi) objCreate;
    }
}
