package com.bytedance.android.live.profit.vip;

import X.C07WH;
import X.C0A2Z;
import X.C0AYB;
import X.C0AYC;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class Emoji extends FlexModelBase<IEmoji> implements IEmoji, InterfaceC2508409lX, C07WH {
    public static final C0AYC Companion = new Object() { // from class: X.0AYC
    };
    public static final InterfaceC21248117ym<Emoji> META;
    public static final InterfaceC21252217zR meta_emoji_scale;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_img;
    public static final InterfaceC21252217zR meta_label;

    @SerializedName("emoji_scale")
    public long emojiScaleType;

    @SerializedName("id")
    public long id;

    @SerializedName("img")
    public IImageModel img;
    public NullableCachedModelProperty<IImageModel> imgDelegate;
    public boolean isLock;
    public boolean isNew;

    @SerializedName("label")
    public IEmojiLabel label;
    public NullableCachedModelProperty<IEmojiLabel> labelDelegate;

    public static final Type meta_img$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public long getEmojiScaleType() {
        return ((Long) getDataNode().get(meta_emoji_scale, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public long getId() {
        return ((Long) getDataNode().get(meta_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public IImageModel getImg() {
        return this.imgDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public IEmojiLabel getLabel() {
        return this.labelDelegate.getValue();
    }

    public void setEmojiScaleType(long j) {
        getDataNode().set(meta_emoji_scale, Long.valueOf(j));
    }

    public void setId(long j) {
        getDataNode().set(meta_id, Long.valueOf(j));
    }

    public void setImg(IImageModel iImageModel) {
        this.imgDelegate.setValue(iImageModel);
    }

    public void setLabel(IEmojiLabel iEmojiLabel) {
        this.labelDelegate.setValue(iEmojiLabel);
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public boolean isLock() {
        return this.isLock;
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public boolean isNew() {
        return this.isNew;
    }

    public static final Type meta_label$_anonymous_$0() {
        IEmojiLabel.Companion.getClass();
        return C0AYB.LIZJ;
    }

    public Emoji() {
        super(IEmoji.class);
        this.imgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_img, null);
        this.labelDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_label, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0AYC] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("img", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(93));
        meta_img = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("emoji_scale", 9, c0a2z, null);
        meta_emoji_scale = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("label", 10, new C21247617yh("webcast.api.subscribe.Label"), new AObjectS15S0000000_5(94));
        meta_label = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Emoji.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.subscribe.Emoji");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(Emoji.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public void setLock(boolean z) {
        this.isLock = z;
    }

    @Override // com.bytedance.android.live.profit.vip.IEmoji
    public void setNew(boolean z) {
        this.isNew = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Emoji(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.imgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_img, null);
        this.labelDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_label, null);
        getDataNode().initWith(reader, META);
    }
}
