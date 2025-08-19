package com.bytedance.android.live.soloktv.model;

import X.C0A58;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkmicMediaParam;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GetPersonalKaraokeMediaInfoResponse implements InterfaceC2508409lX {
    public static final C0A58 Companion = new Object() { // from class: X.0A58
    };
    public static final InterfaceC21248117ym<GetPersonalKaraokeMediaInfoResponse> META;
    public static final InterfaceC21252217zR meta_linkmic_media_param;
    public transient FlexDataNode dataNode;

    @SerializedName("linkmic_media_param")
    public final LinkmicMediaParam linkmicMediaParam;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final GetPersonalKaraokeMediaInfoResponse copy(LinkmicMediaParam linkmicMediaParam) {
        return new GetPersonalKaraokeMediaInfoResponse(linkmicMediaParam);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GetPersonalKaraokeMediaInfoResponse) && Intrinsics.areEqual(this.linkmicMediaParam, ((GetPersonalKaraokeMediaInfoResponse) obj).linkmicMediaParam);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public int hashCode() {
        LinkmicMediaParam linkmicMediaParam = this.linkmicMediaParam;
        if (linkmicMediaParam == null) {
            return 0;
        }
        return linkmicMediaParam.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetPersonalKaraokeMediaInfoResponse(linkmicMediaParam=");
        sb.append(this.linkmicMediaParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LinkmicMediaParam getLinkmicMediaParam() {
        return this.linkmicMediaParam;
    }

    public GetPersonalKaraokeMediaInfoResponse() {
        this((LinkmicMediaParam) null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A58] */
    static {
        C21247917yk c21247917yk = new C21247917yk("linkmic_media_param", 1, new C21247617yh("webcast.data.LinkmicMediaParam"), AFLambdaS301S0000000_5.get$arr$(688));
        meta_linkmic_media_param = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetPersonalKaraokeMediaInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv_profit.GetPersonalKaraokeMediaInfoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(GetPersonalKaraokeMediaInfoResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public GetPersonalKaraokeMediaInfoResponse(LinkmicMediaParam linkmicMediaParam) {
        this.linkmicMediaParam = linkmicMediaParam;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetPersonalKaraokeMediaInfoResponse(ProtoReader reader) {
        this((LinkmicMediaParam) null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
