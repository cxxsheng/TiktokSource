package com.bytedance.android.live.liveinteract.api.chatroom.model;

import X.C07WH;
import X.C0A29;
import X.C0A2A;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.ILayoutConfigResponseData;
import com.bytedance.android.livesdk.multilink.base.model.IStyleLayoutConfig;
import com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LayoutConfigResponseData extends FlexModelBase<ILayoutConfigResponseData> implements ILayoutConfigResponseData, InterfaceC2508409lX, C07WH {
    public static final C0A29 Companion = new Object() { // from class: X.0A29
    };
    public static final InterfaceC21248117ym<LayoutConfigResponseData> META;
    public static final InterfaceC21252217zR meta_style_layout_config_map;
    public static final InterfaceC21252217zR meta_version;

    @SerializedName("style_layout_config_map")
    public Map<Integer, IStyleLayoutConfig> layoutConfigVerMap;

    @SerializedName("version")
    public int version;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LayoutConfigResponseData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILayoutConfigResponseData
    public int getVersion() {
        return ((Integer) getDataNode().get(meta_version, 0)).intValue();
    }

    public void setLayoutConfigVerMap(Map<Integer, IStyleLayoutConfig> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        getDataNode().set(meta_style_layout_config_map, map);
    }

    public void setVersion(int i) {
        getDataNode().set(meta_version, Integer.valueOf(i));
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class StyleLayoutConfig extends FlexModelBase<IStyleLayoutConfig> implements IStyleLayoutConfig, InterfaceC2508409lX, C07WH {
        public static final C0A2A Companion = new Object() { // from class: X.0A2A
        };
        public static final InterfaceC21248117ym<StyleLayoutConfig> META;
        public static final InterfaceC21252217zR meta_layout_config_map;

        @SerializedName("layout_config_map")
        public Map<Integer, InteractCommonWindowConfig$LayoutConfig> layoutConfigStyleMap;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public StyleLayoutConfig(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        public void setLayoutConfigStyleMap(Map<Integer, InteractCommonWindowConfig$LayoutConfig> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            getDataNode().set(meta_layout_config_map, map);
        }

        public StyleLayoutConfig() {
            super(IStyleLayoutConfig.class);
        }

        @Override // com.bytedance.android.livesdk.multilink.base.model.IStyleLayoutConfig
        public Map<Integer, InteractCommonWindowConfig$LayoutConfig> getLayoutConfigStyleMap() {
            Map<Integer, InteractCommonWindowConfig$LayoutConfig> map = (Map) getDataNode().get(meta_layout_config_map, new HashMap());
            if (map == null) {
                return null;
            }
            return map;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A2A] */
        static {
            C21247917yk c21247917yk = new C21247917yk("layout_config_map", 1, new C1607300ror(C260330A2a.LIZJ, new C21247617yh("webcast.api.linkmic_audience.GetLayoutConfigResponse.LayoutConfig")), AFLambdaS301S0000000_5.get$arr$(566));
            meta_layout_config_map = c21247917yk;
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(StyleLayoutConfig.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetLayoutConfigResponse.StyleLayoutConfig");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            META = new C21247817yj(StyleLayoutConfig.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    public LayoutConfigResponseData() {
        super(ILayoutConfigResponseData.class);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILayoutConfigResponseData
    public Map<Integer, IStyleLayoutConfig> getLayoutConfigVerMap() {
        Map<Integer, IStyleLayoutConfig> map = (Map) getDataNode().get(meta_style_layout_config_map, new HashMap());
        if (map == null) {
            return null;
        }
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A29] */
    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("version", 2, c260330A2a, null);
        meta_version = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("style_layout_config_map", 1, new C1607300ror(c260330A2a, new C21247617yh("webcast.api.linkmic_audience.GetLayoutConfigResponse.StyleLayoutConfig")), AFLambdaS301S0000000_5.get$arr$(565));
        meta_style_layout_config_map = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LayoutConfigResponseData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetLayoutConfigResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LayoutConfigResponseData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
