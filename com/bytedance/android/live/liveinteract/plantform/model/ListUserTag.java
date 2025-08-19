package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0A2Z;
import X.C0A63;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ListUserTag implements InterfaceC2508409lX {
    public static final C0A63 Companion = new C0A63();
    public static final InterfaceC21248117ym<ListUserTag> META;
    public static final InterfaceC21252217zR meta_bg_color;
    public static final InterfaceC21252217zR meta_bg_radius;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_text_color;
    public static final InterfaceC21252217zR meta_text_size;

    @SerializedName("bg_color")
    public String _bgColor;

    @SerializedName("bg_radius")
    public Integer _bgRadius;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String _content;

    @SerializedName("text_color")
    public String _textColor;

    @SerializedName("text_size")
    public Integer _textSize;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getBgColor() {
        return this._bgColor;
    }

    public final Integer getBgRadius() {
        return this._bgRadius;
    }

    public final String getContent() {
        return this._content;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getTextColor() {
        return this._textColor;
    }

    public final Integer getTextSize() {
        return this._textSize;
    }

    public final String get_bgColor() {
        return this._bgColor;
    }

    public final Integer get_bgRadius() {
        return this._bgRadius;
    }

    public final String get_content() {
        return this._content;
    }

    public final String get_textColor() {
        return this._textColor;
    }

    public final Integer get_textSize() {
        return this._textSize;
    }

    public final void setBgColor(String str) {
        this._bgColor = str;
    }

    public final void setBgRadius(Integer num) {
        this._bgRadius = num;
    }

    public final void setContent(String str) {
        this._content = str;
    }

    public final void setTextColor(String str) {
        this._textColor = str;
    }

    public final void setTextSize(Integer num) {
        this._textSize = num;
    }

    public final void set_bgColor(String str) {
        this._bgColor = str;
    }

    public final void set_bgRadius(Integer num) {
        this._bgRadius = num;
    }

    public final void set_content(String str) {
        this._content = str;
    }

    public final void set_textColor(String str) {
        this._textColor = str;
    }

    public final void set_textSize(Integer num) {
        this._textSize = num;
    }

    public ListUserTag() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._content = "推荐";
        this._textSize = 10;
        this._textColor = "#FE2C55";
        this._bgColor = "#0FFE2C55";
        this._bgRadius = 2;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 1, c260390A2g, null);
        meta_content = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("text_size", 2, c0a2z, null);
        meta_text_size = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("text_color", 3, c260390A2g, null);
        meta_text_color = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("bg_color", 4, c260390A2g, null);
        meta_bg_color = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("bg_radius", 5, c0a2z, null);
        meta_bg_radius = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk5, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ListUserTag.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ListUserTag");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(ListUserTag.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ListUserTag(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._content = "推荐";
        this._textSize = 10;
        this._textColor = "#FE2C55";
        this._bgColor = "#0FFE2C55";
        this._bgRadius = 2;
        getDataNode().initWith(reader, META);
    }
}
