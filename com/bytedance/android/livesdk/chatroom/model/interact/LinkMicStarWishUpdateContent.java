package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2455109cw;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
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

@ProtoMessage("webcast.im.LinkmicStarWishUpdateContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkMicStarWishUpdateContent extends FlexModelBase<ILinkMicStarWishUpdateContent> implements ILinkMicStarWishUpdateContent, InterfaceC2508409lX, C07WH {
    public static final C2455109cw Companion = new C2455109cw();
    public static final InterfaceC21248117ym<LinkMicStarWishUpdateContent> META;
    public static final InterfaceC21252217zR meta_starwish_info;
    public StarwishStageToast stageToast;

    @SerializedName("starwish_info")
    public LinkMicStarWishInfo starWishInfo;
    public NullableCachedModelProperty<LinkMicStarWishInfo> starWishInfoDelegate;

    public static /* synthetic */ void getStageToast$annotations() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishUpdateContent
    public LinkMicStarWishInfo getStarWishInfo() {
        return this.starWishInfoDelegate.getValue();
    }

    public void setStarWishInfo(LinkMicStarWishInfo linkMicStarWishInfo) {
        this.starWishInfoDelegate.setValue(linkMicStarWishInfo);
    }

    public final StarwishStageToast getStageToast() {
        return this.stageToast;
    }

    public LinkMicStarWishUpdateContent() {
        super(ILinkMicStarWishUpdateContent.class);
        this.starWishInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_starwish_info, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("starwish_info", 1, new C21247617yh("webcast.data.LinkmicStarWishInfo"), AFLambdaS301S0000000_5.get$arr$(936));
        meta_starwish_info = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkMicStarWishUpdateContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicStarWishUpdateContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkMicStarWishUpdateContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public final void setStageToast(StarwishStageToast starwishStageToast) {
        this.stageToast = starwishStageToast;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkMicStarWishUpdateContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.starWishInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_starwish_info, null);
        getDataNode().initWith(reader, META);
    }
}
