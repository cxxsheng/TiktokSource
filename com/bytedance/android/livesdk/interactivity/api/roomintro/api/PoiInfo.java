package com.bytedance.android.livesdk.interactivity.api.roomintro.api;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C268410AXc;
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
public final class PoiInfo implements InterfaceC2508409lX {
    public static final C268410AXc Companion = new Object() { // from class: X.0AXc
    };
    public static final InterfaceC21248117ym<PoiInfo> META;
    public static final InterfaceC21252217zR meta_default_intro;
    public static final InterfaceC21252217zR meta_enabled;

    @SerializedName("default_intro")
    public String _defaultIntro;

    @SerializedName("enabled")
    public boolean _enabled;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getDefaultIntro() {
        return this._defaultIntro;
    }

    public final boolean getEnabled() {
        return this._enabled;
    }

    public final String get_defaultIntro() {
        return this._defaultIntro;
    }

    public final boolean get_enabled() {
        return this._enabled;
    }

    public final void setDefaultIntro(String str) {
        this._defaultIntro = str;
    }

    public final void setEnabled(boolean z) {
        this._enabled = z;
    }

    public final void set_defaultIntro(String str) {
        this._defaultIntro = str;
    }

    public final void set_enabled(boolean z) {
        this._enabled = z;
    }

    public PoiInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0AXc] */
    static {
        C21247917yk c21247917yk = new C21247917yk("enabled", 1, C260360A2d.LIZJ, null);
        meta_enabled = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("default_intro", 2, C260390A2g.LIZJ, null);
        meta_default_intro = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PoiInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.anchor.GetRoomIntroResponse.Data.PoiInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(PoiInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
