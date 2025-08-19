package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2455809d3;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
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

@ProtoMessage("webcast.data.StarGift")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicStarGift extends FlexModelBase<ILinkMicStarGift> implements ILinkMicStarGift, InterfaceC2508409lX, C07WH {
    public static final C2455809d3 Companion = new C2455809d3();
    public static final InterfaceC21248117ym<LinkmicStarGift> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_diamond;
    public static final InterfaceC21252217zR meta_gift_type;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_repeat_count;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("diamond")
    public long diamond;

    @SerializedName("gift_type")
    public int giftType;

    @SerializedName("icon")
    public ImageModel icon;
    public NullableCachedModelProperty<ImageModel> iconDelegate;

    @SerializedName("id")
    public long id;

    @SerializedName("name")
    public String name;

    @SerializedName("repeat_count")
    public long repeatCount;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarGift
    public String getContent() {
        return (String) getDataNode().get(meta_content, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarGift
    public long getDiamond() {
        return ((Long) getDataNode().get(meta_diamond, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarGift
    public int getGiftType() {
        return ((Integer) getDataNode().get(meta_gift_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarGift
    public ImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarGift
    public long getId() {
        return ((Long) getDataNode().get(meta_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarGift
    public String getName() {
        return (String) getDataNode().get(meta_name, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarGift
    public long getRepeatCount() {
        return ((Long) getDataNode().get(meta_repeat_count, 0L)).longValue();
    }

    public void setContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_content, str);
    }

    public void setDiamond(long j) {
        getDataNode().set(meta_diamond, Long.valueOf(j));
    }

    public void setGiftType(int i) {
        getDataNode().set(meta_gift_type, Integer.valueOf(i));
    }

    public void setIcon(ImageModel imageModel) {
        this.iconDelegate.setValue(imageModel);
    }

    public void setId(long j) {
        getDataNode().set(meta_id, Long.valueOf(j));
    }

    public void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_name, str);
    }

    public void setRepeatCount(long j) {
        getDataNode().set(meta_repeat_count, Long.valueOf(j));
    }

    public LinkmicStarGift() {
        super(ILinkMicStarGift.class);
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        meta_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("diamond", 3, c0a2z, null);
        meta_diamond = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(944));
        meta_icon = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("gift_type", 5, C260330A2a.LIZJ, null);
        meta_gift_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_CONTENT, 6, c260390A2g, null);
        meta_content = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("repeat_count", 7, c0a2z, null);
        meta_repeat_count = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk7, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicStarGift.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StarGift");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(LinkmicStarGift.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicStarGift(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_icon, null);
        getDataNode().initWith(reader, META);
    }
}
