package com.bytedance.android.live.liveinteract;

import X.C07WH;
import X.C0A2Z;
import X.C0A8K;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.review.GetLatestBanRecordResponseData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LatestBanRecord extends FlexModelBase<ILatestBanRecord> implements ILatestBanRecord, InterfaceC2508409lX, C07WH {
    public static final C0A8K Companion = new Object() { // from class: X.0A8K
    };
    public static final InterfaceC21248117ym<LatestBanRecord> META;
    public static final InterfaceC21252217zR meta_appeal_url;
    public static final InterfaceC21252217zR meta_ban_detail_schema;
    public static final InterfaceC21252217zR meta_ban_detail_text;
    public static final InterfaceC21252217zR meta_ban_duration;
    public static final InterfaceC21252217zR meta_ban_reason;
    public static final InterfaceC21252217zR meta_ban_time;
    public static final InterfaceC21252217zR meta_detail_url;
    public static final InterfaceC21252217zR meta_is_banned_forever;
    public static final InterfaceC21252217zR meta_popup_window_url;

    @SerializedName("appeal_url")
    public String appealUrl;

    @SerializedName("ban_detail_schema")
    public String banDetailSchema;

    @SerializedName("ban_detail_text")
    public String banDetailText;

    @SerializedName("ban_duration")
    public long banDuration;

    @SerializedName("ban_reason")
    public String banReason;

    @SerializedName("ban_time")
    public long banTime;

    @SerializedName("detail_url")
    public String detailUrl;

    @SerializedName("is_banned_forever")
    public boolean isBannedForever;

    @SerializedName("popup_window_url")
    public String popupWindowUrl;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LatestBanRecord(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord
    public String getAppealUrl() {
        return (String) getDataNode().get(meta_appeal_url, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord
    public String getBanDetailSchema() {
        return (String) getDataNode().get(meta_ban_detail_schema, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord
    public String getBanDetailText() {
        return (String) getDataNode().get(meta_ban_detail_text, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord
    public long getBanDuration() {
        return ((Long) getDataNode().get(meta_ban_duration, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord
    public String getBanReason() {
        return (String) getDataNode().get(meta_ban_reason, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord
    public long getBanTime() {
        return ((Long) getDataNode().get(meta_ban_time, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord
    public String getDetailUrl() {
        return (String) getDataNode().get(meta_detail_url, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord
    public String getPopupWindowUrl() {
        return (String) getDataNode().get(meta_popup_window_url, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord
    public boolean isBannedForever() {
        return ((Boolean) getDataNode().get(meta_is_banned_forever, Boolean.FALSE)).booleanValue();
    }

    public void setAppealUrl(String str) {
        getDataNode().set(meta_appeal_url, str);
    }

    public void setBanDetailSchema(String str) {
        getDataNode().set(meta_ban_detail_schema, str);
    }

    public void setBanDetailText(String str) {
        getDataNode().set(meta_ban_detail_text, str);
    }

    public void setBanDuration(long j) {
        getDataNode().set(meta_ban_duration, Long.valueOf(j));
    }

    public void setBanReason(String str) {
        getDataNode().set(meta_ban_reason, str);
    }

    public void setBanTime(long j) {
        getDataNode().set(meta_ban_time, Long.valueOf(j));
    }

    public void setBannedForever(boolean z) {
        getDataNode().set(meta_is_banned_forever, Boolean.valueOf(z));
    }

    public void setDetailUrl(String str) {
        getDataNode().set(meta_detail_url, str);
    }

    public void setPopupWindowUrl(String str) {
        getDataNode().set(meta_popup_window_url, str);
    }

    public LatestBanRecord() {
        super(ILatestBanRecord.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A8K] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("ban_time", 1, c0a2z, null);
        meta_ban_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("ban_duration", 2, c0a2z, null);
        meta_ban_duration = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("is_banned_forever", 3, C260360A2d.LIZJ, null);
        meta_is_banned_forever = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("ban_reason", 4, c260390A2g, null);
        meta_ban_reason = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("detail_url", 12, c260390A2g, null);
        meta_detail_url = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("appeal_url", 17, c260390A2g, null);
        meta_appeal_url = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("ban_detail_schema", 18, c260390A2g, null);
        meta_ban_detail_schema = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("ban_detail_text", 19, c260390A2g, null);
        meta_ban_detail_text = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("popup_window_url", 20, c260390A2g, null);
        meta_popup_window_url = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk7, c21247917yk8, c21247917yk2, c21247917yk4, c21247917yk, c21247917yk3, c21247917yk6, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LatestBanRecord.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.review.GetLatestBanRecordResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(LatestBanRecord.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
