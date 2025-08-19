package X;

import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.feed.repository.api.InnerGuessULikeApi;

/* renamed from: X.0DFi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340230DFi {
    public static final /* synthetic */ C340230DFi LIZ = new C340230DFi();
    public static final InnerGuessULikeApi LIZIZ;
    public static final InnerGuessULikeApi LIZJ;

    static {
        ECNetworkService eCNetworkService = ECNetworkService.INSTANCE;
        LIZIZ = (InnerGuessULikeApi) eCNetworkService.create("https://aweme.snssdk.com", InnerGuessULikeApi.class);
        LIZJ = (InnerGuessULikeApi) eCNetworkService.create("https://ecom.snssdk.com", InnerGuessULikeApi.class);
    }
}
