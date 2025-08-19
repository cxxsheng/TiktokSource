package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2571709vk;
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
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.PaidLinkmicTag")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PaidLinkmicTag extends FlexModelBase<IPaidLinkmicTag> implements IPaidLinkmicTag, InterfaceC2508409lX, C07WH {
    public static final C2571709vk Companion = new C2571709vk();
    public static final InterfaceC21248117ym<PaidLinkmicTag> META;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_pic;

    @SerializedName("id")
    public Long id;

    @SerializedName("name")
    public String name;

    @SerializedName("pic")
    public ImageModel pic;
    public NullableCachedModelProperty<ImageModel> picDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPaidLinkmicTag
    public Long getId() {
        return (Long) getDataNode().get(meta_id, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPaidLinkmicTag
    public String getName() {
        return (String) getDataNode().get(meta_name, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPaidLinkmicTag
    public ImageModel getPic() {
        return this.picDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPaidLinkmicTag
    public void setId(Long l) {
        getDataNode().set(meta_id, l);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPaidLinkmicTag
    public void setName(String str) {
        getDataNode().set(meta_name, str);
    }

    public void setPic(ImageModel imageModel) {
        this.picDelegate.setValue(imageModel);
    }

    public PaidLinkmicTag() {
        super(IPaidLinkmicTag.class);
        this.picDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_pic, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("id", 1, C0A2Z.LIZJ, null);
        meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, C260390A2g.LIZJ, null);
        meta_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("pic", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(951));
        meta_pic = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PaidLinkmicTag.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PaidLinkmicTag");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(PaidLinkmicTag.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaidLinkmicTag(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.picDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_pic, null);
        getDataNode().initWith(reader, META);
    }
}
