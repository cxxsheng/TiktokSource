package com.bytedance.android.live.broadcast.api.model.component;

import X.C0A2Z;
import X.C1463810o5Q;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.LiveTopicComponent")
/* loaded from: classes25.dex */
public final class LiveTopicComponent implements InterfaceC2508409lX {
    public static final C1463810o5Q Companion = new Object() { // from class: X.0o5Q
    };
    public static final InterfaceC21248117ym<LiveTopicComponent> META;
    public static final InterfaceC21252217zR meta_base;
    public static final InterfaceC21252217zR meta_default_content;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_prefix;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_short_prefix;
    public static final InterfaceC21252217zR meta_short_topic_content;
    public static final InterfaceC21252217zR meta_show_in_sub_tabs;
    public static final InterfaceC21252217zR meta_topic_content;
    public static final InterfaceC21252217zR meta_topic_from;
    public static final InterfaceC21252217zR meta_topic_type;

    @SerializedName("base")
    public BaseComponentModel base;
    public transient FlexDataNode dataNode;

    @SerializedName("default_content")
    public String defaultContent;

    @SerializedName("icon")
    public ImageModel icon;

    @SerializedName("id")
    public String id;

    @SerializedName("prefix")
    public String prefix;

    @SerializedName("schema")
    public String schema;

    @SerializedName("short_prefix")
    public String shortPrefix;

    @SerializedName("short_topic_content")
    public String shortTopicContent;

    @SerializedName("show_in_sub_tabs")
    public List<Integer> showInSubTabs;

    @SerializedName("topic_content")
    public String topicContent;

    @SerializedName("topic_from")
    public Long topicFrom;

    @SerializedName("topic_type")
    public Long topicType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveTopicComponent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.showInSubTabs == null) {
            this.showInSubTabs = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public LiveTopicComponent() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final boolean isValidTopic() {
        String str = this.id;
        if (str == null || str.length() == 0) {
            return false;
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(this.shortTopicContent) || IsNotNullOrEmptyKt.isNotNullOrEmpty(this.topicContent)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0o5Q] */
    static {
        C21247917yk c21247917yk = new C21247917yk("base", 1, new C21247617yh("webcast.api.room.BaseComponent"), AFLambdaS328S0000000_30.get$arr$(79));
        meta_base = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("id", 2, c260390A2g, null);
        meta_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(85));
        meta_icon = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("prefix", 4, c260390A2g, null);
        meta_prefix = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("short_prefix", 5, c260390A2g, null);
        meta_short_prefix = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("topic_content", 7, c260390A2g, null);
        meta_topic_content = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("short_topic_content", 6, c260390A2g, null);
        meta_short_topic_content = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("default_content", 8, c260390A2g, null);
        meta_default_content = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("schema", 9, c260390A2g, null);
        meta_schema = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("show_in_sub_tabs", 10, new C1607280rop(C260330A2a.LIZJ), null);
        meta_show_in_sub_tabs = c21247917yk10;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk11 = new C21247917yk("topic_from", 11, c0a2z, null);
        meta_topic_from = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("topic_type", 12, c0a2z, null);
        meta_topic_type = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk10, c21247917yk5, c21247917yk7, c21247917yk11, c21247917yk4, c21247917yk3, c21247917yk6, c21247917yk2, c21247917yk12, c21247917yk, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveTopicComponent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.LiveTopicComponent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247717yi(LiveTopicComponent.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
