package com.bytedance.android.livesdk.gift.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class NewGroupMemberInfo implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("score")
    public long b;

    @SerializedName("user")
    public IBaseUser c;

    @SerializedName("extra_info")
    public GiftPanelUserExtraInfo d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewGroupMemberInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final long getScore() {
        return this.b;
    }

    public final IBaseUser getUser() {
        return this.c;
    }

    public final void setUser(IBaseUser iBaseUser) {
        this.c = iBaseUser;
    }

    public NewGroupMemberInfo() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("score", 2, C0A2Z.LIZJ, null), new C21247917yk("extra_info", 4, new C21247617yh("webcast.data.GiftPanelUserExtraInfo"), new AObjectS15S0000000_5(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)), new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), new AObjectS15S0000000_5(144))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(NewGroupMemberInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GroupLiveMemberInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(NewGroupMemberInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
