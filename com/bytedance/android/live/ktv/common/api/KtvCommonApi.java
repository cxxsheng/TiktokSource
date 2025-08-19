package com.bytedance.android.live.ktv.common.api;

import X.AbstractC19783912Ly;
import X.C12M5;
import com.bytedance.android.live.ktv.common.model.api.GetListenSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetTabListResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvSearchGuessResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvSearchHotWordsResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvSearchSongsResponse;
import com.bytedance.android.live.ktv.common.model.api.PromptsResult;
import com.bytedance.android.live.ktv.common.model.api.SearchFingerprintResponse;
import com.bytedance.android.live.ktv.common.model.bean.GetTuningInfoResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes51.dex */
public interface KtvCommonApi {
    public static final Companion LIZ = Companion.LIZ;

    @POST("/webcast/interact/ktv/add_favorite/")
    Observable<AbstractC19783912Ly> addFavorite(@Query("song_id") long j, @Query("song_type") int i);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/ktv/add_song/")
    Observable<C12M5<PromptsResult>> addSong(@Field("room_id") long j, @Field("linker_id") long j2, @Field("song_id") long j3, @Field("song_type") int i, @Field("add_song_source") String str, @Field("artist_ids") String str2, @Field("cold_start_song_source") String str3, @Field("song_id_list") String str4);

    @POST("/webcast/interact/ktv/del_favorite/")
    Observable<AbstractC19783912Ly> delFavorite(@Query("song_id") long j, @Query("song_type") int i);

    @GET("/webcast/interact/ktv/search/recommend/")
    Observable<C12M5<KtvSearchHotWordsResponse>> getHotWords(@Query("room_id") long j, @Query("mode") int i);

    @GET("/webcast/ktv/get_listen_song_list/")
    Observable<C12M5<GetListenSongListResponse>> getListenSongList(@Query("room_id") long j, @Query("want_listen_cursor") String str, @Query("recommend_list_cursor") long j2, @Query("query_id") String str2, @Query("is_first_call") boolean z);

    @GET("/webcast/interact/ktv/search/sug/")
    Observable<C12M5<KtvSearchGuessResponse>> getSearchSug(@Query("keyword") String str, @Query("room_id") long j, @Query("mode") int i);

    @GET("/webcast/ktv/get_song_list/")
    Observable<C12M5<GetSongListResponse>> getSongList(@Query("room_id") long j, @Query("tab_name") String str, @Query("offset") int i, @Query("count") int i2, @Query("query_id") String str2, @Query("mode") int i3, @Query("inplace_song_collection_id") long j2, @Query("top_song_id") Long l, @Query("required_song_info") String str3);

    @GET("/webcast/ktv/get_tab_list/")
    Observable<C12M5<GetTabListResponse>> getTabList(@Query("room_id") long j, @Query("first_level_tab") Integer num, @Query("mode") int i);

    @GET("/webcast/interact/ktv/get_tuning_info/")
    Observable<C12M5<GetTuningInfoResponse>> getTuningInfoList();

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/ktv/pin_song/")
    Observable<AbstractC19783912Ly> pinSong(@Field("room_id") long j, @Field("linker_id") long j2, @Field("song_id") long j3, @Field("to_user_id") long j4, @Field("to_open_id") String str, @Field("song_type") int i);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/ktv/remove_song/")
    Observable<AbstractC19783912Ly> removeSong(@Field("room_id") long j, @Field("linker_id") long j2, @Field("song_id") long j3, @Field("to_user_id") long j4, @Field("to_open_id") String str, @Field("sing_completed") boolean z, @Field("song_type") int i, @Field("remove_song_source") int i2);

    @FormUrlEncoded
    @POST("/webcast/ktv/search_fingerprint/")
    Observable<C12M5<SearchFingerprintResponse>> searchFingerprint(@Field("music_feature") String str, @Field("type") long j, @Field("source") long j2);

    @GET("/webcast/interact/ktv/search_song/")
    Observable<C12M5<KtvSearchSongsResponse>> searchSong(@Query("query") String str, @Query("anchor_id") long j, @Query("anchor_open_id") String str2, @Query("room_id") long j2, @Query("page") int i, @Query("count") int i2, @Query("mode") int i3, @Query("search_id") String str3, @Query("query_source") int i4, @Query("required_song_info") String str4);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class QuerySource {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ QuerySource[] $VALUES;
            public static final QuerySource HotWords;
            public static final QuerySource SearchHistory;
            public static final QuerySource SugWords;
            public static final QuerySource Unknown;
            public static final QuerySource UserInput;

            public static EnumEntries<QuerySource> getEntries() {
                return $ENTRIES;
            }

            public static QuerySource[] values() {
                return (QuerySource[]) $VALUES.clone();
            }

            static {
                QuerySource querySource = new QuerySource("Unknown", 0);
                Unknown = querySource;
                QuerySource querySource2 = new QuerySource("SearchHistory", 1);
                SearchHistory = querySource2;
                QuerySource querySource3 = new QuerySource("UserInput", 2);
                UserInput = querySource3;
                QuerySource querySource4 = new QuerySource("SugWords", 3);
                SugWords = querySource4;
                QuerySource querySource5 = new QuerySource("HotWords", 4);
                HotWords = querySource5;
                QuerySource[] querySourceArr = {querySource, querySource2, querySource3, querySource4, querySource5};
                $VALUES = querySourceArr;
                $ENTRIES = EnumEntriesKt.enumEntries(querySourceArr);
            }

            public static QuerySource valueOf(String str) {
                return (QuerySource) Enum.valueOf(QuerySource.class, str);
            }

            public QuerySource(String str, int i) {
            }
        }
    }
}
