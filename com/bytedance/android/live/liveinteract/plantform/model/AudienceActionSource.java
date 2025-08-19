package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2571309vg;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.AudienceActionSource")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class AudienceActionSource extends FlexModelBase<IAudienceActionSource> implements IAudienceActionSource, InterfaceC2508409lX, C07WH {
    public static final C2571309vg Companion = new C2571309vg();
    public static final InterfaceC21248117ym<AudienceActionSource> META;
    public static final InterfaceC21252217zR meta_invite_source;
    public static final InterfaceC21252217zR meta_permit_source;

    @SerializedName("invite_source")
    public Integer inviteSource;

    @SerializedName("permit_source")
    public Integer permitSource;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudienceActionSource(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IAudienceActionSource
    public Integer getInviteSource() {
        return (Integer) getDataNode().get(meta_invite_source, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IAudienceActionSource
    public Integer getPermitSource() {
        return (Integer) getDataNode().get(meta_permit_source, null);
    }

    public void setInviteSource(Integer num) {
        getDataNode().set(meta_invite_source, num);
    }

    public void setPermitSource(Integer num) {
        getDataNode().set(meta_permit_source, num);
    }

    public AudienceActionSource() {
        super(IAudienceActionSource.class);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("invite_source", 1, c260330A2a, null);
        meta_invite_source = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("permit_source", 2, c260330A2a, null);
        meta_permit_source = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AudienceActionSource.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AudienceActionSource");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(AudienceActionSource.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
