package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2597309zs;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.InitInfoSetting")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class InitInfoSetting extends FlexModelBase<IInitInfoSetting> implements IInitInfoSetting, InterfaceC2508409lX, C07WH {
    public static final C2597309zs Companion = new C2597309zs();
    public static final InterfaceC21248117ym<InitInfoSetting> META;
    public static final InterfaceC21252217zR meta_auto_open;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_ui_layout;

    @SerializedName("auto_open")
    public int autoOpen;

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    @SerializedName("ui_layout")
    public int uiLayout;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InitInfoSetting(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IInitInfoSetting
    public int getAutoOpen() {
        Long l = (Long) getDataNode().get(meta_auto_open, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IInitInfoSetting
    public int getScene() {
        Long l = (Long) getDataNode().get(meta_scene, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IInitInfoSetting
    public int getUiLayout() {
        Long l = (Long) getDataNode().get(meta_ui_layout, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IInitInfoSetting
    public void setAutoOpen(int i) {
        getDataNode().set(meta_auto_open, Long.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IInitInfoSetting
    public void setScene(int i) {
        getDataNode().set(meta_scene, Long.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IInitInfoSetting
    public void setUiLayout(int i) {
        getDataNode().set(meta_ui_layout, Long.valueOf(i));
    }

    public InitInfoSetting() {
        super(IInitInfoSetting.class);
    }

    public final boolean isValid() {
        if (getScene() == 0 && getUiLayout() == 0 && getAutoOpen() == 0) {
            return false;
        }
        return true;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, c0a2z, null);
        meta_scene = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("ui_layout", 2, c0a2z, null);
        meta_ui_layout = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("auto_open", 3, c0a2z, null);
        meta_auto_open = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InitInfoSetting.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.InitInfoSetting");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(InitInfoSetting.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
