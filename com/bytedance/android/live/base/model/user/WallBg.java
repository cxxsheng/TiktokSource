package com.bytedance.android.live.base.model.user;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C955660arp;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes16.dex */
public final class WallBg implements InterfaceC2508409lX {
    public static final C955660arp Companion = new Object() { // from class: X.0arp
    };
    public static final InterfaceC21248117ym<WallBg> META;
    public static final InterfaceC21252217zR meta_gradient_end;
    public static final InterfaceC21252217zR meta_gradient_start;
    public static final InterfaceC21252217zR meta_icon;

    @SerializedName("gradient_end")
    public String _gradientEnd;

    @SerializedName("gradient_start")
    public String _gradientStart;

    @SerializedName("icon")
    public IImageModel _icon;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WallBg(ProtoReader reader) {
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

    public final String getGradientEnd() {
        return this._gradientEnd;
    }

    public final String getGradientStart() {
        return this._gradientStart;
    }

    public final IImageModel getIcon() {
        return this._icon;
    }

    public final String get_gradientEnd() {
        return this._gradientEnd;
    }

    public final String get_gradientStart() {
        return this._gradientStart;
    }

    public final IImageModel get_icon() {
        return this._icon;
    }

    public final void setGradientEnd(String str) {
        this._gradientEnd = str;
    }

    public final void setGradientStart(String str) {
        this._gradientStart = str;
    }

    public final void setIcon(IImageModel iImageModel) {
        this._icon = iImageModel;
    }

    public final void set_gradientEnd(String str) {
        this._gradientEnd = str;
    }

    public final void set_gradientStart(String str) {
        this._gradientStart = str;
    }

    public final void set_icon(IImageModel iImageModel) {
        this._icon = iImageModel;
    }

    public WallBg() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0arp] */
    static {
        C21247917yk c21247917yk = new C21247917yk("icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(292));
        meta_icon = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("gradient_start", 1, c260390A2g, null);
        meta_gradient_start = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("gradient_end", 2, c260390A2g, null);
        meta_gradient_end = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(WallBg.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.WallBg");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(WallBg.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
