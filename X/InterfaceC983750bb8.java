package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import kotlin.Deprecated;

/* renamed from: X.0bb8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC983750bb8 {
    boolean LJIILLIIL();

    @Deprecated(message = "缓存数据已迁移到 NearbyC2FeedComponent 中，不由子 Tab 自己处理")
    void LJJIIZI(NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedData);

    boolean Nf();
}
