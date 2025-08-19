package com.bytedance.android.livesdk.announcement;

import X.C1430760nE7;
import X.C1484700od7;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.livesdk.announce.AnnouncementAnchorGetResponseV2;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announce.AnnouncementVideoList;
import com.bytedance.android.livesdk.announcement.entities.AnnouncementRandomContent;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface AnnouncementApi {
    @GET("/webcast/anchor/announcement/anchor_get/")
    Observable<C1430760nE7<AnnouncementInfo, Extra>> getAnnouncementInfo(@Query("from") int i);

    @GET("/webcast/appointment/anchor_get/")
    Observable<C1430760nE7<AnnouncementAnchorGetResponseV2, Extra>> getAnnouncementInfoListV2(@Query("from") int i, @Query("Version") int i2);

    @GET("/webcast/anchor/announcement/video_list/")
    Observable<C1430760nE7<AnnouncementVideoList, Extra>> getAnnouncementVideoList(@Query("announcement_id") long j, @Query("version") int i);

    @GET("/webcast/anchor/announcement/random_content/")
    Observable<C1430760nE7<AnnouncementRandomContent, Extra>> getRandomRecommendAnnouncementContent(@Query("current_content") String str);

    @POST("/webcast/anchor/appointment/component/publish")
    Observable<C1430760nE7<Object, Extra>> publishAnnouncement(@Query("user_id") String str);

    @POST("/webcast/anchor/appointment/component/publish")
    Observable<C1430760nE7<Object, Extra>> publishAnnouncementOpt(@Query("user_id") String str, @Query("appointment_id") long j);

    @GET("/webcast/user/announcement/query/")
    Observable<C1430760nE7<QueryAnnouncementInfoResopnse, Extra>> queryAnnouncementInfo(@Query("sec_anchor_user_id") String str, @Query("from") int i);

    @GET("/webcast/appointment/status/")
    Observable<C1430760nE7<QueryAnnouncementInfoResoponseOpt, Extra>> queryAnnouncementInfoOpt(@Query("appointment_id") long j, @Query("without_detail") boolean z, @Query("cycle") boolean z2);

    @GET("/webcast/appointment/im/share")
    Observable<C1430760nE7<C1484700od7, Extra>> sendLiveAppointment(@Query("appointment_id") long j, @Query("anchor_id") String str);

    @GET("/webcast/appointment/im/share")
    Observable<C1430760nE7<C1484700od7, Extra>> sendLiveAppointmentDirect(@Query("appointment_id") long j, @Query("anchor_id") String str, @Query("is_send_msg") boolean z, @Query("conv_short_id") long j2, @Query("source") String str2);

    @FormUrlEncoded
    @POST("/webcast/anchor/announcement/submit/")
    Observable<C1430760nE7<ResponseWithMsg, Extra>> submitAnnouncement(@Field("scheduled_time") int i, @Field("scheduled_date") int i2, @Field("scheduled_weekdays_str") String str, @Field(MiPushMessage.KEY_CONTENT) String str2, @Field("group_switch") boolean z, @Field("group_id_list") String str3, @Field("group_remind_time") long j, @Field("auto_publish_highlight") int i3, @Field("modify_bind_video") boolean z2, @Field("video_item_ids") String str4);

    @FormUrlEncoded
    @POST("/webcast/anchor/announcement/action/")
    Observable<C1430760nE7<AppointmentActionResponse, Extra>> submitAnnouncementOpt(@Field("scheduled_time") int i, @Field("scheduled_date") int i2, @Field("scheduled_weekdays_str") String str, @Field(MiPushMessage.KEY_CONTENT) String str2, @Field("group_switch") boolean z, @Field("group_id_list") String str3, @Field("group_remind_time") long j, @Field("auto_publish_highlight") int i3, @Field("modify_bind_video") boolean z2, @Field("video_item_ids") String str4, @Field("action") int i4, @Field("appointment_id") long j2, @Field("expire_time") long j3, @Field("red_packet_order_no") String str5);

    @POST("/webcast/user/announcement/subscribe/")
    Observable<C1430760nE7<Object, Extra>> subscribeAnnouncement(@Query("sec_anchor_user_id") String str, @Query("subscribed") boolean z);

    @POST("/webcast/appointment/make/")
    Observable<C1430760nE7<SubscribeRequestResponse, Extra>> subscribeAnnouncementOpt(@Query("appointment_id") Long l, @Query("enter_from_merge") String str, @Query("enter_method") String str2, @Query("source") String str3);

    @POST("/webcast/anchor/announcement/switch/")
    Observable<C1430760nE7<ResponseWithMsg, Extra>> switchAnnouncementOpenStatus(@Query("switch") boolean z);

    @POST("/webcast/anchor/appointment/component/unpublish")
    Observable<C1430760nE7<Object, Extra>> unPublishAnnouncement(@Query("user_id") String str);

    @POST("/webcast/anchor/appointment/component/unpublish")
    Observable<C1430760nE7<Object, Extra>> unPublishAnnouncementOpt(@Query("user_id") String str, @Query("appointment_id") long j);

    @POST("/webcast/appointment/cancel/")
    Observable<C1430760nE7<SubscribeRequestResponse, Extra>> unSubscribeAnnouncementOpt(@Query("appointment_id") Long l, @Query("enter_from_merge") String str, @Query("enter_method") String str2, @Query("source") String str3);

    /* loaded from: classes25.dex */
    public static final class AppointmentActionResponse {

        @SerializedName("appointment_id")
        public final Long appointmentId;

        @SerializedName("code")
        public final int code;

        @SerializedName("message")
        public final String message;

        public final Long getAppointmentId() {
            return this.appointmentId;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getMessage() {
            return this.message;
        }

        public AppointmentActionResponse() {
            this(0, "", 0L);
        }

        public AppointmentActionResponse(int i, String str, Long l) {
            this.code = i;
            this.message = str;
            this.appointmentId = l;
        }
    }

    public static final class QueryAnnouncementInfoResopnse {

        @SerializedName("has_data")
        public final int hasData;

        @SerializedName("has_subscribed")
        public final boolean hasSubscribed;

        @SerializedName("live_time_text")
        public final String timeText;

        public final int getHasData() {
            return this.hasData;
        }

        public final boolean getHasSubscribed() {
            return this.hasSubscribed;
        }

        public final String getTimeText() {
            return this.timeText;
        }

        public QueryAnnouncementInfoResopnse() {
            this(2, "", false);
        }

        public QueryAnnouncementInfoResopnse(int i, String str, boolean z) {
            this.hasData = i;
            this.timeText = str;
            this.hasSubscribed = z;
        }
    }

    public static final class QueryAnnouncementInfoResoponseOpt {

        @SerializedName("has_subscribe")
        public final boolean hasSubscribed;

        public final boolean getHasSubscribed() {
            return this.hasSubscribed;
        }

        public QueryAnnouncementInfoResoponseOpt() {
            this(false);
        }

        public QueryAnnouncementInfoResoponseOpt(boolean z) {
            this.hasSubscribed = z;
        }
    }

    /* loaded from: classes25.dex */
    public static final class ResponseWithMsg {

        @SerializedName("code")
        public final int code;

        @SerializedName("message")
        public final String message;

        public final int getCode() {
            return this.code;
        }

        public final String getMessage() {
            return this.message;
        }

        public ResponseWithMsg() {
            this(0, "");
        }

        public ResponseWithMsg(int i, String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.code = i;
            this.message = message;
        }
    }

    public static final class SubscribeRequestResponse {

        @SerializedName("response_status")
        public final int responseStatus;

        public final int getResponseStatus() {
            return this.responseStatus;
        }
    }

    /* renamed from: com.bytedance.android.livesdk.announcement.AnnouncementApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ Observable getAnnouncementInfo$default(AnnouncementApi announcementApi, int i, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    i = 1;
                }
                return announcementApi.getAnnouncementInfo(i);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAnnouncementInfo");
        }

        public static /* synthetic */ Observable getAnnouncementInfoListV2$default(AnnouncementApi announcementApi, int i, int i2, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 1) != 0) {
                    i = 1;
                }
                if ((i3 & 2) != 0) {
                    i2 = 1;
                }
                return announcementApi.getAnnouncementInfoListV2(i, i2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAnnouncementInfoListV2");
        }

        public static /* synthetic */ Observable getAnnouncementVideoList$default(AnnouncementApi announcementApi, long j, int i, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    j = 0;
                }
                if ((i2 & 2) != 0) {
                    i = 0;
                }
                return announcementApi.getAnnouncementVideoList(j, i);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAnnouncementVideoList");
        }

        public static /* synthetic */ Observable queryAnnouncementInfo$default(AnnouncementApi announcementApi, String str, int i, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    i = 1;
                }
                return announcementApi.queryAnnouncementInfo(str, i);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryAnnouncementInfo");
        }

        public static /* synthetic */ Observable queryAnnouncementInfoOpt$default(AnnouncementApi announcementApi, long j, boolean z, boolean z2, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = true;
                }
                return announcementApi.queryAnnouncementInfoOpt(j, z, z2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryAnnouncementInfoOpt");
        }

        public static /* synthetic */ Observable subscribeAnnouncementOpt$default(AnnouncementApi announcementApi, Long l, String str, String str2, String str3, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    str3 = null;
                }
                return announcementApi.subscribeAnnouncementOpt(l, str, str2, str3);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subscribeAnnouncementOpt");
        }

        public static /* synthetic */ Observable unSubscribeAnnouncementOpt$default(AnnouncementApi announcementApi, Long l, String str, String str2, String str3, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    str3 = null;
                }
                return announcementApi.unSubscribeAnnouncementOpt(l, str, str2, str3);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unSubscribeAnnouncementOpt");
        }

        public static /* synthetic */ Observable submitAnnouncementOpt$default(AnnouncementApi announcementApi, int i, int i2, String str, String str2, boolean z, String str3, long j, int i3, boolean z2, String str4, int i4, long j2, long j3, String str5, int i5, Object obj) {
            if (obj == null) {
                if ((i5 & 4096) != 0) {
                    j3 = 0;
                }
                if ((i5 & 8192) != 0) {
                    str5 = "";
                }
                return announcementApi.submitAnnouncementOpt(i, i2, str, str2, z, str3, j, i3, z2, str4, i4, j2, j3, str5);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submitAnnouncementOpt");
        }
    }
}
