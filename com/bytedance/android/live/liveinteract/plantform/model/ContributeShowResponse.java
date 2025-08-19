package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0A1W;
import X.C0A2I;
import X.C0A2J;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.InterfaceC21248117ym;
import X.InterfaceC2508409lX;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ContributeShowResponse implements InterfaceC2508409lX {
    public static final C0A2J Companion = new Object() { // from class: X.0A2J
    };
    public static final InterfaceC21248117ym<ContributeShowResponse> META = new C21247717yi(ContributeShowResponse.class, new C21247617yh("webcast.api.linkmic_profit.ContributeShowResponse"), new ArrayList(), C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ContributeShowResponse.class)));
    public ResponseData data;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContributeShowResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getData$annotations() {
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public static final class OwnerHonorInfo implements InterfaceC2508409lX {
        public static final C0A1W Companion = new Object() { // from class: X.0A1W
        };
        public static final InterfaceC21248117ym<OwnerHonorInfo> META = new C21247717yi(OwnerHonorInfo.class, new C21247617yh("webcast.api.linkmic_profit.ContributeShowResponse.OwnerHonorInfo"), new ArrayList(), C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OwnerHonorInfo.class)));
        public transient FlexDataNode dataNode;
        public List<GuestHonorInfo> hitGuestHonorInfoList;
        public int totalNum;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public OwnerHonorInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        public static /* synthetic */ void getHitGuestHonorInfoList$annotations() {
        }

        public static /* synthetic */ void getTotalNum$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public final List<GuestHonorInfo> getHitGuestHonorInfoList() {
            return this.hitGuestHonorInfoList;
        }

        public final int getTotalNum() {
            return this.totalNum;
        }

        public OwnerHonorInfo() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        public final void setHitGuestHonorInfoList(List<GuestHonorInfo> list) {
            this.hitGuestHonorInfoList = list;
        }

        public final void setTotalNum(int i) {
            this.totalNum = i;
        }
    }

    public static final class ResponseData implements InterfaceC2508409lX {
        public static final C0A2I Companion = new Object() { // from class: X.0A2I
        };
        public static final InterfaceC21248117ym<ResponseData> META = new C21247717yi(ResponseData.class, new C21247617yh("webcast.api.linkmic_profit.ContributeShowResponse.ResponseData"), new ArrayList(), C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ResponseData.class)));
        public transient FlexDataNode dataNode;
        public OwnerHonorInfo ownerHonorInfo;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ResponseData(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        public static /* synthetic */ void getOwnerHonorInfo$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public final OwnerHonorInfo getOwnerHonorInfo() {
            return this.ownerHonorInfo;
        }

        public ResponseData() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        public final void setOwnerHonorInfo(OwnerHonorInfo ownerHonorInfo) {
            this.ownerHonorInfo = ownerHonorInfo;
        }
    }

    public final ResponseData getData() {
        return this.data;
    }

    public ContributeShowResponse() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final void setData(ResponseData responseData) {
        this.data = responseData;
    }
}
