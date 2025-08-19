package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2537409qD;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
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

@ProtoMessage("webcast.data.TeamfightTeamConfigUser")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class TeamFightTeamConfigUser extends FlexModelBase<ITeamFightTeamConfigUser> implements ITeamFightTeamConfigUser, InterfaceC2508409lX, C07WH {
    public static final C2537409qD Companion = new C2537409qD();
    public static final InterfaceC21248117ym<TeamFightTeamConfigUser> META;
    public static final InterfaceC21252217zR meta_avatar_thumn;
    public static final InterfaceC21252217zR meta_nick_name;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_user_id;

    @SerializedName("open_id")
    public final String _openId;

    @SerializedName("user_id")
    public final String _userId;

    @SerializedName("avatar_thumn")
    public final IImageModel avatarThumb;
    public NullableCachedModelProperty<IImageModel> avatarThumbDelegate;

    @SerializedName("nick_name")
    public final String nickName;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ITeamFightTeamConfigUser
    public IImageModel getAvatarThumb() {
        return this.avatarThumbDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ITeamFightTeamConfigUser
    public String getNickName() {
        return (String) getDataNode().get(meta_nick_name, "");
    }

    public final String get_openId() {
        return (String) getDataNode().get(meta_open_id, "");
    }

    public final String get_userId() {
        return (String) getDataNode().get(meta_user_id, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ITeamFightTeamConfigUser
    public String getUserId() {
        return UserIdCompat.Companion.userId(get_userId(), get_openId());
    }

    public TeamFightTeamConfigUser() {
        super(ITeamFightTeamConfigUser.class);
        this.avatarThumbDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_avatar_thumn, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, c260390A2g, null);
        meta_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("nick_name", 2, c260390A2g, null);
        meta_nick_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("avatar_thumn", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(979));
        meta_avatar_thumn = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TeamFightTeamConfigUser.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TeamfightTeamConfigUser");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(TeamFightTeamConfigUser.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeamFightTeamConfigUser(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.avatarThumbDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_avatar_thumn, null);
        getDataNode().initWith(reader, META);
    }
}
