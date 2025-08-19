package com.bytedance.android.live.broadcast.datalayer;

import X.C0A2Z;
import X.C1586890rHw;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2550809sN;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.anchor.GetRoomPanelResponse.Suggest")
/* loaded from: classes51.dex */
public final class Suggest implements InterfaceC2508409lX {
    public static final C2550809sN Companion = new Object() { // from class: X.09sN
    };
    public static final InterfaceC21248117ym<Suggest> META;
    public static final InterfaceC21252217zR meta_left_text;
    public static final InterfaceC21252217zR meta_right_text;
    public static final InterfaceC21252217zR meta_suggest_type;
    public static final InterfaceC21252217zR meta_url;

    @SerializedName("left_text")
    public Text _leftText;

    @SerializedName("right_text")
    public String _rightText;

    @SerializedName("url")
    public String _schema;

    @SerializedName("suggest_type")
    public int _suggestType;
    public transient FlexDataNode dataNode;
    public C1586890rHw localLeftText;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Text getLeftText() {
        return this._leftText;
    }

    public final String getRightText() {
        return this._rightText;
    }

    public final String getSchema() {
        return this._schema;
    }

    public final int getSuggestType() {
        return this._suggestType;
    }

    public final Text get_leftText() {
        return this._leftText;
    }

    public final String get_rightText() {
        return this._rightText;
    }

    public final String get_schema() {
        return this._schema;
    }

    public final int get_suggestType() {
        return this._suggestType;
    }

    public final void setLeftText(Text text) {
        this._leftText = text;
    }

    public final void setRightText(String str) {
        this._rightText = str;
    }

    public final void setSchema(String str) {
        this._schema = str;
    }

    public final void setSuggestType(int i) {
        this._suggestType = i;
    }

    public final void set_leftText(Text text) {
        this._leftText = text;
    }

    public final void set_rightText(String str) {
        this._rightText = str;
    }

    public final void set_schema(String str) {
        this._schema = str;
    }

    public final void set_suggestType(int i) {
        this._suggestType = i;
    }

    public final C1586890rHw getLocalLeftText() {
        return this.localLeftText;
    }

    public Suggest() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._suggestType = -1;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09sN] */
    static {
        C21247917yk c21247917yk = new C21247917yk("left_text", 1, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(443));
        meta_left_text = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("right_text", 2, c260390A2g, null);
        meta_right_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("url", 3, c260390A2g, null);
        meta_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("suggest_type", 4, C0A2Z.LIZJ, null);
        meta_suggest_type = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Suggest.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.anchor.GetRoomPanelResponse.Suggest");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(Suggest.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setLocalLeftText(C1586890rHw c1586890rHw) {
        this.localLeftText = c1586890rHw;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Suggest(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._suggestType = -1;
        getDataNode().initWith(reader, META);
    }
}
