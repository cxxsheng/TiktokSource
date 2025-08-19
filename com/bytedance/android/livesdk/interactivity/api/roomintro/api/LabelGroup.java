package com.bytedance.android.livesdk.interactivity.api.roomintro.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C266720AQp;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class LabelGroup implements InterfaceC2508409lX {
    public static final C266720AQp Companion = new Object() { // from class: X.0AQp
    };
    public static final InterfaceC21248117ym<LabelGroup> META;
    public static final InterfaceC21252217zR meta_group_name;
    public static final InterfaceC21252217zR meta_group_text;
    public static final InterfaceC21252217zR meta_labels;

    @SerializedName("group_name")
    public String _groupName;

    @SerializedName("group_text")
    public String _groupText;

    @SerializedName("labels")
    public List<? extends RoomIntroLabel> _labels;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LabelGroup(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._labels == null) {
            this._labels = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getGroupName() {
        return this._groupName;
    }

    public final String getGroupText() {
        return this._groupText;
    }

    public final List<RoomIntroLabel> getLabels() {
        return this._labels;
    }

    public final String get_groupName() {
        return this._groupName;
    }

    public final String get_groupText() {
        return this._groupText;
    }

    public final List<RoomIntroLabel> get_labels() {
        return this._labels;
    }

    public final void setGroupName(String str) {
        this._groupName = str;
    }

    public final void setGroupText(String str) {
        this._groupText = str;
    }

    public final void setLabels(List<? extends RoomIntroLabel> list) {
        this._labels = list;
    }

    public final void set_groupName(String str) {
        this._groupName = str;
    }

    public final void set_groupText(String str) {
        this._groupText = str;
    }

    public final void set_labels(List<? extends RoomIntroLabel> list) {
        this._labels = list;
    }

    public LabelGroup() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0AQp] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("group_name", 1, c260390A2g, null);
        meta_group_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("group_text", 2, c260390A2g, null);
        meta_group_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("labels", 3, new C1607280rop(new C21247617yh("webcast.data.RoomIntroLabel")), AFLambdaS301S0000000_5.get$arr$(1102));
        meta_labels = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LabelGroup.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.anchor.GetRoomIntroResponse.Data.LabelGroup");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(LabelGroup.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
