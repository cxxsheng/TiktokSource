package com.bytedance.android.live.base.model.message;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247817yj;
import X.C21247917yk;
import X.C2430809Xr;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ITrayEffectMessage extends FlexModel<ITrayEffectMessage>, ILiveMessage, ITrayEffectMessageDelegate {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Background getBackground();

    CombinedText getContent();

    DynamicConfig getDynamicConfig();

    Map<String, String> getEventParams();

    C2430809Xr getHighlightAreaPriorityConfig();

    PriorityConfig getPriorityConfig();

    String getScene();

    String getSubScene();

    void setBackground(Background background);

    void setContent(CombinedText combinedText);

    void setDynamicConfig(DynamicConfig dynamicConfig);

    void setEventParams(Map<String, String> map);

    void setHighlightAreaPriorityConfig(C2430809Xr c2430809Xr);

    void setPriorityConfig(PriorityConfig priorityConfig);

    void setScene(String str);

    void setSubScene(String str);

    public static final class Background implements InterfaceC2508409lX {
        public static final C21247717yi b;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("background_color")
        public String backgroundColor;

        @SerializedName("background_image")
        public IImageModel backgroundImage;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Background(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, b);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public Background() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("background_image", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(278)), new C21247917yk("background_color", 2, C260390A2g.LIZJ, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Background.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.TrayEffectMessage.Background");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            b = new C21247717yi(Background.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class ComboInfo implements InterfaceC2508409lX {
        public static final C21247717yi b;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("duration_list")
        public List<Long> durationList;

        @SerializedName("num_list")
        public List<Long> numList;

        @SerializedName("seq_id")
        public long seqId;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ComboInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, b);
            if (this.numList == null) {
                this.numList = new ArrayList();
            }
            if (this.durationList == null) {
                this.durationList = new ArrayList();
            }
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public ComboInfo() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("seq_id", 1, c0a2z, null);
            C21247917yk c21247917yk2 = new C21247917yk("num_list", 2, new C1607280rop(c0a2z), null);
            C21247917yk c21247917yk3 = new C21247917yk("duration_list", 3, new C1607280rop(c0a2z), null);
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ComboInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.TrayEffectMessage.ComboInfo");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            b = new C21247717yi(ComboInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class DynamicConfig implements InterfaceC2508409lX {
        public static final C21247717yi b;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("allow_exceed_time")
        public long allowExceedTime;

        @SerializedName("combo_info")
        public ComboInfo comboInfo;

        @SerializedName("delay_time")
        public int delayTime;

        @SerializedName("display_effect_type")
        public int displayEffectType;

        @SerializedName("duration")
        public int duration;

        @SerializedName("end_time_stamp")
        public long endTimestamp;

        @SerializedName("is_assemble")
        public boolean isAssemble;

        @SerializedName("start_time_stamp")
        public long startTimestamp;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public DynamicConfig(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, b);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public DynamicConfig() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("delay_time", 1, c260330A2a, null);
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("start_time_stamp", 2, c0a2z, null);
            C21247917yk c21247917yk3 = new C21247917yk("allow_exceed_time", 3, c0a2z, null);
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("end_time_stamp", 4, c0a2z, null), new C21247917yk("duration", 5, c260330A2a, null), c21247917yk3, new C21247917yk("combo_info", 7, new C21247617yh("webcast.im.TrayEffectMessage.ComboInfo"), AFLambdaS301S0000000_5.get$arr$(285)), new C21247917yk("display_effect_type", 6, c260330A2a, null), c21247917yk2, new C21247917yk("is_assemble", 8, C260360A2d.LIZJ, null), c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DynamicConfig.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.TrayEffectMessage.DynamicConfig");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 8);
            b = new C21247717yi(DynamicConfig.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class PriorityConfig implements InterfaceC2508409lX {
        public static final C21247717yi b;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("priority")
        public int priority;

        @SerializedName("priority_equal_strategy")
        public int priorityEqualStrategy;

        @SerializedName("priority_higher_strategy")
        public int priorityHigherStrategy;

        @SerializedName("priority_lower_strategy")
        public int priorityLowerStrategy;

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public PriorityConfig() {
            this.priorityEqualStrategy = 1;
            this.priorityHigherStrategy = 2;
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("priority", 1, c260330A2a, null);
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("priority_lower_strategy", 2, c260330A2a, null), new C21247917yk("priority_higher_strategy", 4, c260330A2a, null), c21247917yk, new C21247917yk("priority_equal_strategy", 3, c260330A2a, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PriorityConfig.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.TrayEffectMessage.PriorityConfig");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            b = new C21247717yi(PriorityConfig.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public PriorityConfig(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.priorityEqualStrategy = 1;
            this.priorityHigherStrategy = 2;
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, b);
        }
    }

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247917yk LJII;
        public static final C21247917yk LJIIIIZZ;
        public static final C21247917yk LJIIIZ;
        public static final C21247817yj LJIIJ;

        public static C21247817yj LIZ() {
            return LJIIJ;
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 2, c260390A2g, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("sub_scene", 3, c260390A2g, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 4, new C21247617yh("webcast.data.CombinedText"), AFLambdaS301S0000000_5.get$arr$(281));
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("background", 5, new C21247617yh("webcast.im.TrayEffectMessage.Background"), AFLambdaS301S0000000_5.get$arr$(279));
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("dynamic_config", 6, new C21247617yh("webcast.im.TrayEffectMessage.DynamicConfig"), AFLambdaS301S0000000_5.get$arr$(282));
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("priority_config", 7, new C21247617yh("webcast.im.TrayEffectMessage.PriorityConfig"), AFLambdaS301S0000000_5.get$arr$(284));
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("event_params", 50, new C1607300ror(c260390A2g, c260390A2g), null);
            LJII = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("highlight_area_priority_config", 8, new C21247617yh("webcast.data.HighlightAreaPriorityConfig"), AFLambdaS301S0000000_5.get$arr$(283));
            LJIIIIZZ = c21247917yk8;
            C21247917yk c21247917yk9 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(280));
            LJIIIZ = c21247917yk9;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk2, c21247917yk9, c21247917yk4, c21247917yk8, c21247917yk5, c21247917yk3, c21247917yk7, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ITrayEffectMessageFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.TrayEffectMessage");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 9);
            LJIIJ = new C21247817yj(ITrayEffectMessageFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
