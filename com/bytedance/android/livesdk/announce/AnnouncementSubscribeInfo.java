package com.bytedance.android.livesdk.announce;

import X.C0A2Z;
import X.C0AD8;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.appointment.AnnouncementAnchorGetResponse.SubscribeInfo")
/* loaded from: classes51.dex */
public final class AnnouncementSubscribeInfo implements Serializable, InterfaceC2508409lX {
    public static final C0AD8 Companion = new C0AD8();
    public static final InterfaceC21248117ym<AnnouncementSubscribeInfo> META;
    public static final InterfaceC21252217zR meta_SubscribeCount;
    public static final InterfaceC21252217zR meta_SubscribeUserAvatar;
    public static final long serialVersionUID = 1;

    @SerializedName("SubscribeUserAvatar")
    public List<? extends ImageModel> avatarList;

    @SerializedName("SubscribeCount")
    public long count;

    @IgnoreProtoFieldCheck
    @SerializedName("SubscribeCountStr")
    public String countStr;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public AnnouncementSubscribeInfo() {
        this.countStr = "";
        this.avatarList = CollectionsKt__CollectionsKt.emptyList();
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("SubscribeCount", 1, C0A2Z.LIZJ, null);
        meta_SubscribeCount = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("SubscribeUserAvatar", 2, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(697));
        meta_SubscribeUserAvatar = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnnouncementSubscribeInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.appointment.AnnouncementAnchorGetResponse.SubscribeInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(AnnouncementSubscribeInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnnouncementSubscribeInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.countStr = "";
        this.avatarList = CollectionsKt__CollectionsKt.emptyList();
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.avatarList == null) {
            this.avatarList = new ArrayList();
        }
    }
}
