package com.bytedance.android.live.base.model.message;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes27.dex */
public interface ISceneConfig {
    public static final Companion Companion = Companion.LIZ;

    Long getAggregateNum();

    IText getAggregateText();

    Boolean getNeedAggregate();

    Long getPriority();

    String getScene();

    String getSubScene();

    long getValidTime();

    void setAggregateNum(Long l);

    void setNeedAggregate(Boolean bool);

    void setPriority(Long l);

    void setScene(String str);

    void setSubScene(String str);

    void setValidTime(long j);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"livehead_enter_prompt_goods_ab1", "livehead_enter_prompt_goods_ab2"});
        public static final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"game_cp_user_multi_download", "game_cp_user_single_download"});
        public static final List<String> LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"auction_bid_notify", "auction_end_notify"});

        public final List<String> getSCENE_GAME_CP_USER_DOWNLOAD() {
            return LIZJ;
        }

        public final List<String> getSCENE_LIVEHEAD_ENTER_PROMPT_GOODS() {
            return LIZIZ;
        }
    }
}
