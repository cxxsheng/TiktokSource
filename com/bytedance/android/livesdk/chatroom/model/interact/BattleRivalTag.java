package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C265320ALf;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.BattleRivalTag")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class BattleRivalTag extends FlexModelBase<IBattleRivalTag> implements IBattleRivalTag, InterfaceC2508409lX, C07WH {
    public static final C265320ALf Companion = new C265320ALf();
    public static final InterfaceC21248117ym<BattleRivalTag> META;
    public static final InterfaceC21252217zR meta_bg_image;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_font_color;
    public static final InterfaceC21252217zR meta_icon_image;
    public static final InterfaceC21252217zR meta_tag_type;

    @SerializedName("bg_image")
    public IImageModel backgroundImage;
    public NullableCachedModelProperty<IImageModel> backgroundImageDelegate;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("font_color")
    public String fontColor;

    @SerializedName("icon_image")
    public IImageModel iconImage;
    public NullableCachedModelProperty<IImageModel> iconImageDelegate;

    @SerializedName("tag_type")
    public int tagType;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IBattleRivalTag
    public IImageModel getBackgroundImage() {
        return this.backgroundImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IBattleRivalTag
    public String getContent() {
        return (String) getDataNode().get(meta_content, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IBattleRivalTag
    public String getFontColor() {
        return (String) getDataNode().get(meta_font_color, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IBattleRivalTag
    public IImageModel getIconImage() {
        return this.iconImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IBattleRivalTag
    public int getTagType() {
        return ((Integer) getDataNode().get(meta_tag_type, 0)).intValue();
    }

    public void setBackgroundImage(IImageModel iImageModel) {
        this.backgroundImageDelegate.setValue(iImageModel);
    }

    public void setContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_content, str);
    }

    public void setFontColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_font_color, str);
    }

    public void setIconImage(IImageModel iImageModel) {
        this.iconImageDelegate.setValue(iImageModel);
    }

    public void setTagType(int i) {
        getDataNode().set(meta_tag_type, Integer.valueOf(i));
    }

    public BattleRivalTag() {
        super(IBattleRivalTag.class);
        this.backgroundImageDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_bg_image, null);
        this.iconImageDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon_image, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("bg_image", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(879));
        meta_bg_image = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("icon_image", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(880));
        meta_icon_image = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
        meta_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("font_color", 4, c260390A2g, null);
        meta_font_color = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("tag_type", 5, C260330A2a.LIZJ, null);
        meta_tag_type = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BattleRivalTag.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleRivalTag");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(BattleRivalTag.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BattleRivalTag(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.backgroundImageDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_bg_image, null);
        this.iconImageDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon_image, null);
        getDataNode().initWith(reader, META);
    }
}
