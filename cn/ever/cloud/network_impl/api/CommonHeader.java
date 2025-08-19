package cn.ever.cloud.network_impl.api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.retrofit2.client.Header;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes3.dex */
public final class CommonHeader {
    public static final CommonHeader INSTANCE = new CommonHeader();

    public final List<Header> get() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Header[]{new Header("X-TT-ENV", ""), new Header("x-ttnet-enabled", ProfileManager.VERSION)});
    }
}
