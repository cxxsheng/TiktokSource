package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2513209mJ;
import X.C260390A2g;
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

@ProtoMessage("webcast.api.linkmic_audience.EnlargeGuestInviteResponse.ResponseData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class EnlargeGuestInviteResponse extends FlexModelBase<IEnlargeGuestInviteResponse> implements IEnlargeGuestInviteResponse, InterfaceC2508409lX, C07WH {
    public static final C2513209mJ Companion = new Object() { // from class: X.09mJ
    };
    public static final InterfaceC21248117ym<EnlargeGuestInviteResponse> META;
    public static final InterfaceC21252217zR meta_prompts;

    @SerializedName("prompts")
    public String prompts;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnlargeGuestInviteResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IEnlargeGuestInviteResponse
    public String getPrompts() {
        return (String) getDataNode().get(meta_prompts, null);
    }

    public void setPrompts(String str) {
        getDataNode().set(meta_prompts, str);
    }

    public EnlargeGuestInviteResponse() {
        super(IEnlargeGuestInviteResponse.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09mJ] */
    static {
        C21247917yk c21247917yk = new C21247917yk("prompts", 1, C260390A2g.LIZJ, null);
        meta_prompts = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EnlargeGuestInviteResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.EnlargeGuestInviteResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(EnlargeGuestInviteResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
