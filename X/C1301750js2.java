package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.video.VideoApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0js2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301750js2 {
    public static final /* synthetic */ C1301750js2 LIZ = new C1301750js2();
    public static final VideoApi LIZIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com/").build().create(VideoApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (VideoApi) objCreate;
    }
}
