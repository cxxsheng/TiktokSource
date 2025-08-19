package com.bytedance.android.live.broadcast.api.model;

import X.C0A8L;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.review.GetLatestBanRecordResponseData")
/* loaded from: classes51.dex */
public final class LatestBanRecord implements InterfaceC2508409lX {
    public static final C0A8L Companion = new Object() { // from class: X.0A8L
    };
    public static final InterfaceC21248117ym<LatestBanRecord> META;
    public static final InterfaceC21252217zR meta_ban_status;

    @SerializedName("ban_status")
    public long _banStatus;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LatestBanRecord(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final long getBanStatus() {
        return this._banStatus;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final long get_banStatus() {
        return this._banStatus;
    }

    public final void setBanStatus(long j) {
        this._banStatus = j;
    }

    public final void set_banStatus(long j) {
        this._banStatus = j;
    }

    public LatestBanRecord() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A8L] */
    static {
        C21247917yk c21247917yk = new C21247917yk("ban_status", 5, C260330A2a.LIZJ, null);
        meta_ban_status = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LatestBanRecord.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.review.GetLatestBanRecordResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(LatestBanRecord.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
