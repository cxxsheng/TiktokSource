package com.bytedance.android.livesdk.feedback.condition.trigger.base;

/* loaded from: classes16.dex */
public enum TriggerId {
    LIVE_END("直播结束"),
    RECEIVE_FEEDBACK_MSG("监听服务端feedback消息，目前没有用，都是客户端本地触发的"),
    FANS_CLUB("加入粉丝团"),
    TOTAL_WATCH_TIME_SECTION("直播间累计看播时长在[x,y]内问卷可以展示，去除后台时间"),
    FOLLOW("关注、取关"),
    REPORT("举报"),
    PURCHASE("加购"),
    COMMENT("评论"),
    DIGG("点赞"),
    SEND_GIFT("送礼"),
    BOTTOM_RIGHT_CARD_SHOW("直播间右下角讲解卡位置有元素要展示"),
    RECEIVE_LIVE_ROOM_FEEDBACK_MSG("监听服务端房间feedback消息"),
    Pcu("直播间pcu人数");

    public final String desc;

    public final String getDesc() {
        return this.desc;
    }

    TriggerId(String str) {
        this.desc = str;
    }
}
