package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2497609jn;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorGameRoleBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.AnchorOpenGameRoleInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class AnchorLinkerGameRole extends FlexModelBase<IAnchorGameRoleBridge> implements IAnchorGameRoleBridge, InterfaceC2508409lX, C07WH {
    public static final C2497609jn Companion = new C2497609jn();
    public static final InterfaceC21248117ym<AnchorLinkerGameRole> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_role;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("role")
    public Integer role;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorLinkerGameRole(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorGameRoleBridge
    public String getContent() {
        return (String) getDataNode().get(meta_content, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorGameRoleBridge
    public Integer getRole() {
        return (Integer) getDataNode().get(meta_role, 0);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorGameRoleBridge
    public void setContent(String str) {
        getDataNode().set(meta_content, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorGameRoleBridge
    public void setRole(Integer num) {
        getDataNode().set(meta_role, num);
    }

    public AnchorLinkerGameRole() {
        super(IAnchorGameRoleBridge.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("role", 1, C260330A2a.LIZJ, null);
        meta_role = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, C260390A2g.LIZJ, null);
        meta_content = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorLinkerGameRole.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AnchorOpenGameRoleInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(AnchorLinkerGameRole.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
