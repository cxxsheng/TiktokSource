package com.bytedance.android.livesdk.interactivity.api.roomintro.api;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C261610A6y;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class IntroGuideButton implements InterfaceC2508409lX {
    public static final C261610A6y Companion = new Object() { // from class: X.0A6y
    };
    public static final InterfaceC21248117ym<IntroGuideButton> META;
    public static final InterfaceC21252217zR meta_button_text;
    public static final InterfaceC21252217zR meta_guide_text;

    @SerializedName("button_text")
    public String _buttonText;

    @SerializedName("guide_text")
    public String _guideText;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IntroGuideButton(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getButtonText() {
        return this._buttonText;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getGuideText() {
        return this._guideText;
    }

    public final String get_buttonText() {
        return this._buttonText;
    }

    public final String get_guideText() {
        return this._guideText;
    }

    public final void setButtonText(String str) {
        this._buttonText = str;
    }

    public final void setGuideText(String str) {
        this._guideText = str;
    }

    public final void set_buttonText(String str) {
        this._buttonText = str;
    }

    public final void set_guideText(String str) {
        this._guideText = str;
    }

    public IntroGuideButton() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A6y] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("button_text", 1, c260390A2g, null);
        meta_button_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("guide_text", 2, c260390A2g, null);
        meta_guide_text = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IntroGuideButton.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.anchor.GetRoomIntroResponse.Data.IntroGuideButton");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(IntroGuideButton.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
