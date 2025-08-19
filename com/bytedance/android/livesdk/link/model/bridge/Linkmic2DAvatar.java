package com.bytedance.android.livesdk.link.model.bridge;

import X.C0AIR;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class Linkmic2DAvatar implements InterfaceC2508409lX {
    public static final C0AIR Companion = new C0AIR();
    public static final InterfaceC21248117ym<Linkmic2DAvatar> META;
    public static final InterfaceC21252217zR meta_enable_avatar;
    public static final InterfaceC21252217zR meta_image;

    @SerializedName("enable_avatar")
    public Boolean _enableAvatar;

    @SerializedName("image")
    public IImageModel _image;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Linkmic2DAvatar(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public static final Type meta_image$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final Boolean getEnableAvatar() {
        return this._enableAvatar;
    }

    public final IImageModel getImage() {
        return this._image;
    }

    public final Boolean get_enableAvatar() {
        return this._enableAvatar;
    }

    public final IImageModel get_image() {
        return this._image;
    }

    public final void set_enableAvatar(Boolean bool) {
        this._enableAvatar = bool;
    }

    public final void set_image(IImageModel iImageModel) {
        this._image = iImageModel;
    }

    public Linkmic2DAvatar() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("image", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(958));
        meta_image = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("enable_avatar", 2, C260360A2d.LIZJ, null);
        meta_enable_avatar = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Linkmic2DAvatar.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Linkmic2DAvatar");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(Linkmic2DAvatar.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
