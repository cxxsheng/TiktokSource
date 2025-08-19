package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.friend_video_share.net.IFriendVideoShareFeedApi;
import com.ss.android.ugc.aweme.friend_video_share.net.IFriendVideoShareVisitApi;

/* renamed from: X.0ffi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140350ffi {
    public static final IFriendVideoShareFeedApi LIZ;
    public static final IFriendVideoShareVisitApi LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = (IFriendVideoShareFeedApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb)).build().create(IFriendVideoShareFeedApi.class);
        LIZIZ = (IFriendVideoShareVisitApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://polaris.zijieapi.com").build().create(IFriendVideoShareVisitApi.class);
    }
}
