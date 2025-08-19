package com.bytedance.android.ec.adapter.api.messagev2.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.TraceTimeMetricV2")
/* loaded from: classes51.dex */
public class TraceTimeMetricV2 {

    @SerializedName("consumer_duration")
    public long consumerDuration;

    @SerializedName("msg_send_timestamp")
    public long msgSendTimestamp;

    @SerializedName("op_timestamp")
    public long opTimestamp;

    @SerializedName("producer_duration")
    public long producerDuration;

    public TraceTimeMetricV2() {
    }

    public long getConsumerDuration() {
        return this.consumerDuration;
    }

    public long getMsgSendTimestamp() {
        return this.msgSendTimestamp;
    }

    public long getOpTimestamp() {
        return this.opTimestamp;
    }

    public long getProducerDuration() {
        return this.producerDuration;
    }

    public TraceTimeMetricV2(long j, long j2, long j3, long j4) {
        this.opTimestamp = j;
        this.producerDuration = j2;
        this.consumerDuration = j3;
        this.msgSendTimestamp = j4;
    }
}
