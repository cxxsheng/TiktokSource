package com.bytedance.android.live.base.model.user;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C954690aqG;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.user.GiftExhibitionBanner.UniverseInfo")
/* loaded from: classes16.dex */
public final class ProfileGiftExhibitionBannerUniverseInfo implements InterfaceC2508409lX {
    public static final C954690aqG Companion = new Object() { // from class: X.0aqG
    };
    public static final InterfaceC21248117ym<ProfileGiftExhibitionBannerUniverseInfo> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_sub_title;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_valid;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public ProfileText _content;

    @SerializedName("sub_title")
    public ProfileText _subTitle;

    @SerializedName("type")
    public String _type;

    @SerializedName("valid")
    public boolean _valid;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileGiftExhibitionBannerUniverseInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final ProfileText getContent() {
        return this._content;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final ProfileText getSubTitle() {
        return this._subTitle;
    }

    public final String getType() {
        return this._type;
    }

    public final boolean getValid() {
        return this._valid;
    }

    public final ProfileText get_content() {
        return this._content;
    }

    public final ProfileText get_subTitle() {
        return this._subTitle;
    }

    public final String get_type() {
        return this._type;
    }

    public final boolean get_valid() {
        return this._valid;
    }

    public final void setContent(ProfileText profileText) {
        this._content = profileText;
    }

    public final void setSubTitle(ProfileText profileText) {
        this._subTitle = profileText;
    }

    public final void setType(String str) {
        this._type = str;
    }

    public final void setValid(boolean z) {
        this._valid = z;
    }

    public final void set_content(ProfileText profileText) {
        this._content = profileText;
    }

    public final void set_subTitle(ProfileText profileText) {
        this._subTitle = profileText;
    }

    public final void set_type(String str) {
        this._type = str;
    }

    public final void set_valid(boolean z) {
        this._valid = z;
    }

    public ProfileGiftExhibitionBannerUniverseInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0aqG] */
    static {
        C21247917yk c21247917yk = new C21247917yk("valid", 1, C260360A2d.LIZJ, null);
        meta_valid = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("type", 2, C260390A2g.LIZJ, null);
        meta_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("sub_title", 3, new C21247617yh("webcast.api.user.Text"), AFLambdaS320S0000000_22.get$arr$(262));
        meta_sub_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_CONTENT, 4, new C21247617yh("webcast.api.user.Text"), AFLambdaS320S0000000_22.get$arr$(261));
        meta_content = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProfileGiftExhibitionBannerUniverseInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.GiftExhibitionBanner.UniverseInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ProfileGiftExhibitionBannerUniverseInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
