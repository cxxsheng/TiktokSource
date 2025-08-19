package com.bytedance.android.live.liveinteract.linksecurity;

import X.C0A2G;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.ICheckAudienceLinkersResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class CheckAudienceLinkersResponse extends FlexModelBase<ICheckAudienceLinkersResponse> implements ICheckAudienceLinkersResponse, InterfaceC2508409lX {
    public static final C0A2G Companion = new Object() { // from class: X.0A2G
    };
    public static final InterfaceC21248117ym<CheckAudienceLinkersResponse> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_sleep_second;

    @SerializedName("action")
    public final int action;

    @SerializedName("sleep_second")
    public final long sleepSecond;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.sleepSecond), Integer.valueOf(this.action)};
    }

    public final CheckAudienceLinkersResponse copy(long j, int i) {
        return new CheckAudienceLinkersResponse(j, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CheckAudienceLinkersResponse) {
            return CheckNpe.checkEqual(((CheckAudienceLinkersResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CheckAudienceLinkersResponse:%s,%s", getObjects());
    }

    public final int getAction() {
        return this.action;
    }

    public final long getSleepSecond() {
        return this.sleepSecond;
    }

    public CheckAudienceLinkersResponse() {
        this(0L, 0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A2G] */
    static {
        C21247917yk c21247917yk = new C21247917yk("sleep_second", 1, C0A2Z.LIZJ, null);
        meta_sleep_second = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("action", 2, C260330A2a.LIZJ, null);
        meta_action = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CheckAudienceLinkersResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.CheckAudienceLinkersResponse.Data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(CheckAudienceLinkersResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckAudienceLinkersResponse(ProtoReader reader) {
        this(0L, 0);
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public CheckAudienceLinkersResponse(long j, int i) {
        super(ICheckAudienceLinkersResponse.class);
        this.sleepSecond = j;
        this.action = i;
    }
}
