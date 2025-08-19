package com.bytedance.android.live.broadcast.api.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.user.LiveUserInfo")
/* loaded from: classes25.dex */
public final class VisibilityHistoryUser implements InterfaceC2508409lX {
    public static final C21247717yi j;

    @SerializedName("id")
    public long a;

    @SerializedName("open_id")
    public String b;

    @IgnoreProtoFieldCheck
    @SerializedName("sec_id")
    public String c;

    @SerializedName("nickname")
    public String d;

    @SerializedName("follow_info")
    public FollowInfo e;

    @SerializedName("avatar_thumb")
    public ImageModel f;

    @SerializedName("avatar_medium")
    public ImageModel g;

    @SerializedName("avatar_large")
    public ImageModel h;
    public final transient ReflectiveFlexDataNode i;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public VisibilityHistoryUser() {
        this.b = "0";
        this.c = "";
        this.d = "";
        this.i = new ReflectiveFlexDataNode(this);
    }

    public final User LIZ() {
        User user = new User();
        user.setIdStr(UserIdCompat.Companion.userId(Long.valueOf(this.a), this.b));
        user.setSecUid(this.c);
        user.setNickName(this.d);
        user.setFollowInfo(this.e);
        user.setAvatarThumb((IImageModel) this.f);
        user.setAvatarMedium(this.g);
        user.setAvatarLarge(this.h);
        return user;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("id", 1, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("open_id", 5000, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("sec_id", 7, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("nickname", 2, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("follow_info", 6, new C21247617yh("webcast.data.User.FollowInfo"), AFLambdaS350S0000000_52.get$arr$(83));
        C21247917yk c21247917yk6 = new C21247917yk("avatar_thumb", 3, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(82));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("avatar_large", 5, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(80)), c21247917yk3, new C21247917yk("avatar_medium", 4, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(81)), c21247917yk2, c21247917yk4, c21247917yk6, c21247917yk5, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VisibilityHistoryUser.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.LiveUserInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(VisibilityHistoryUser.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VisibilityHistoryUser(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.b = "0";
        this.c = "";
        this.d = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }
}
