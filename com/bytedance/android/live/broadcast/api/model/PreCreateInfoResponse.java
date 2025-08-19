package com.bytedance.android.live.broadcast.api.model;

import X.C0A2Z;
import X.C0A70;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC1442890nXg;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.api.model.component.BottomToolBarComponent;
import com.bytedance.android.live.broadcast.api.model.component.CategoryComponent;
import com.bytedance.android.live.broadcast.api.model.component.ComponentConfig;
import com.bytedance.android.live.broadcast.api.model.component.CreateButtonComponent;
import com.bytedance.android.live.broadcast.api.model.component.CreateModeComponent;
import com.bytedance.android.live.broadcast.api.model.component.CustomerServiceComponent;
import com.bytedance.android.live.broadcast.api.model.component.LiveTopicComponent;
import com.bytedance.android.live.broadcast.api.model.component.TopAreaComponent;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.PreCreateInfoResponse.Data")
/* loaded from: classes25.dex */
public final class PreCreateInfoResponse implements InterfaceC1442890nXg, InterfaceC2508409lX {

    /* renamed from: t, reason: collision with root package name */
    public static final C21247717yi f5568t;

    @SerializedName("cover")
    public ImageModel a;

    @SerializedName("cover_audit_status")
    public long b;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String c;

    @SerializedName("never_go_live_flag")
    public int d;

    @SerializedName("create_page_config_pre")
    public CreatePageConfigPre e;
    public RoomCreateInfo.CreatePageConfig f;

    @SerializedName("new_anchor_flag")
    public int g;

    @SerializedName("live_guide_intercept_strategy")
    public int h;

    @SerializedName("audience_linkmic_info")
    public C0A70 i;

    @SerializedName("last_live_room_mode")
    public int j;
    public final transient ReflectiveFlexDataNode k;

    @SerializedName("component_config")
    public Map<Integer, ComponentConfig> l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("top_area_component")
    public TopAreaComponent f5569m;

    @SerializedName("customer_service_component")
    public CustomerServiceComponent n;

    @SerializedName("create_button_component")
    public CreateButtonComponent o;

    @SerializedName("create_mode_component")
    public CreateModeComponent p;

    @SerializedName("bottom_toolbar_component")
    public BottomToolBarComponent q;

    @SerializedName("category_component")
    public CategoryComponent r;

    @SerializedName("live_topic_component")
    public LiveTopicComponent s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreCreateInfoResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.k = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f5568t);
        if (this.l == null) {
            this.l = new LinkedHashMap();
        }
    }

    @Override // X.InterfaceC1442890nXg
    public final LiveTopicComponent LIZ() {
        return this.s;
    }

    @Override // X.InterfaceC1442890nXg
    public final CustomerServiceComponent LIZIZ() {
        return this.n;
    }

    @Override // X.InterfaceC1442890nXg
    public final CategoryComponent LIZJ() {
        return this.r;
    }

    @Override // X.InterfaceC1442890nXg
    public final CreateButtonComponent LIZLLL() {
        return this.o;
    }

    @Override // X.InterfaceC1442890nXg
    public final CreateModeComponent LJ() {
        return this.p;
    }

    @Override // X.InterfaceC1442890nXg
    public final TopAreaComponent LJFF() {
        return this.f5569m;
    }

    @Override // X.InterfaceC1442890nXg
    public final Map<Integer, ComponentConfig> getComponentConfig() {
        return this.l;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.k;
    }

    public PreCreateInfoResponse() {
        this.k = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("cover", 1, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(74));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("cover_audit_status", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, C260390A2g.LIZJ, null);
        C21247917yk c21247917yk4 = new C21247917yk("never_go_live_flag", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("create_page_config_pre", 5, new C21247617yh("webcast.api.room.CreatePageConfigPre"), AFLambdaS301S0000000_5.get$arr$(390));
        C21247917yk c21247917yk6 = new C21247917yk("new_anchor_flag", 6, c0a2z, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("live_guide_intercept_strategy", 7, c260330A2a, null);
        C21247917yk c21247917yk8 = new C21247917yk("audience_linkmic_info", 62, new C21247617yh("webcast.api.room.AudienceLinkmicInfo"), AFLambdaS328S0000000_30.get$arr$(31));
        C21247917yk c21247917yk9 = new C21247917yk("last_live_room_mode", 64, c260330A2a, null);
        C21247917yk c21247917yk10 = new C21247917yk("component_config", CameraPositionSearchWaitTime.DEFAULT, new C1607300ror(c260330A2a, new C21247617yh("webcast.api.room.ComponentConfig")), AFLambdaS301S0000000_5.get$arr$(389));
        C21247917yk c21247917yk11 = new C21247917yk("top_area_component", 201, new C21247617yh("webcast.api.room.TopAreaComponent"), AFLambdaS328S0000000_30.get$arr$(38));
        C21247917yk c21247917yk12 = new C21247917yk("customer_service_component", 207, new C21247617yh("webcast.api.room.CustomerServiceComponent"), AFLambdaS328S0000000_30.get$arr$(36));
        C21247917yk c21247917yk13 = new C21247917yk("create_button_component", 203, new C21247617yh("webcast.api.room.CreateButtonComponent"), AFLambdaS328S0000000_30.get$arr$(34));
        C21247917yk c21247917yk14 = new C21247917yk("create_mode_component", 204, new C21247617yh("webcast.api.room.CreateModeComponent"), AFLambdaS328S0000000_30.get$arr$(35));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, new C21247917yk("bottom_toolbar_component", 205, new C21247617yh("webcast.api.room.BottomToolBarComponent"), AFLambdaS328S0000000_30.get$arr$(32)), new C21247917yk("live_topic_component", 209, new C21247617yh("webcast.api.room.LiveTopicComponent"), AFLambdaS328S0000000_30.get$arr$(37)), c21247917yk, c21247917yk14, c21247917yk5, c21247917yk8, c21247917yk10, c21247917yk9, c21247917yk12, c21247917yk13, c21247917yk11, c21247917yk7, c21247917yk6, new C21247917yk("category_component", 206, new C21247617yh("webcast.api.room.CategoryComponent"), AFLambdaS328S0000000_30.get$arr$(33)), c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreCreateInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.PreCreateInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 17);
        f5568t = new C21247717yi(PreCreateInfoResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
