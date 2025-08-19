package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C259840A0d;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkerBaseInfo extends FlexModelBase<ILinkerBaseInfo> implements ILinkerBaseInfo, InterfaceC2508409lX, C07WH {
    public static final C259840A0d Companion = new C259840A0d();
    public static final InterfaceC21248117ym<LinkerBaseInfo> META;
    public static final InterfaceC21252217zR meta_MaxMemberCount;
    public static final InterfaceC21252217zR meta_anchor_manual_open_ui_layout;
    public static final InterfaceC21252217zR meta_play_modes;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_ui_layout;

    @SerializedName("anchor_manual_open_ui_layout")
    public int anchorManualOpenUiLayout;

    @SerializedName("MaxMemberCount")
    public int maxMemberCount;

    @SerializedName("play_modes")
    public List<Long> playModes;

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    @SerializedName("ui_layout")
    public int uiLayout;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerBaseInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo
    public int getAnchorManualOpenUiLayout() {
        Long l = (Long) getDataNode().get(meta_anchor_manual_open_ui_layout, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo
    public int getMaxMemberCount() {
        Long l = (Long) getDataNode().get(meta_MaxMemberCount, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo
    public List<Long> getPlayModes() {
        return (List) getDataNode().get(meta_play_modes, new ArrayList());
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo
    public int getScene() {
        return ((Integer) getDataNode().get(meta_scene, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo
    public int getUiLayout() {
        return ((Integer) getDataNode().get(meta_ui_layout, 0)).intValue();
    }

    public void setAnchorManualOpenUiLayout(int i) {
        getDataNode().set(meta_anchor_manual_open_ui_layout, Long.valueOf(i));
    }

    public void setMaxMemberCount(int i) {
        getDataNode().set(meta_MaxMemberCount, Long.valueOf(i));
    }

    public void setPlayModes(List<Long> list) {
        getDataNode().set(meta_play_modes, list);
    }

    public void setScene(int i) {
        getDataNode().set(meta_scene, Integer.valueOf(i));
    }

    public void setUiLayout(int i) {
        getDataNode().set(meta_ui_layout, Integer.valueOf(i));
    }

    public LinkerBaseInfo() {
        super(ILinkerBaseInfo.class);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, c260330A2a, null);
        meta_scene = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("play_modes", 2, new C1607280rop(c0a2z), null);
        meta_play_modes = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("ui_layout", 3, c260330A2a, null);
        meta_ui_layout = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("MaxMemberCount", 4, c0a2z, null);
        meta_MaxMemberCount = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("anchor_manual_open_ui_layout", 5, c0a2z, null);
        meta_anchor_manual_open_ui_layout = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkerBaseInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkerBaseInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkerBaseInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
