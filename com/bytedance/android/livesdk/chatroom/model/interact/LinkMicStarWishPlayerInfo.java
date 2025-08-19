package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2455909d4;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.User;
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

@ProtoMessage("webcast.data.LinkmicStarWishPlayerInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkMicStarWishPlayerInfo extends FlexModelBase<ILinkMicStarWishPlayerInfo> implements ILinkMicStarWishPlayerInfo, InterfaceC2508409lX, C07WH {
    public static final C2455909d4 Companion = new C2455909d4();
    public static final InterfaceC21248117ym<LinkMicStarWishPlayerInfo> META;
    public static final InterfaceC21252217zR meta_changed_target_score;
    public static final InterfaceC21252217zR meta_cur_score;
    public static final InterfaceC21252217zR meta_declaration;
    public static final InterfaceC21252217zR meta_dress_id;
    public static final InterfaceC21252217zR meta_target_score;
    public static final InterfaceC21252217zR meta_title_sponsor;
    public static final InterfaceC21252217zR meta_user;

    @SerializedName("changed_target_score")
    public boolean changedTargetCore;

    @SerializedName("cur_score")
    public long curScore;

    @SerializedName("declaration")
    public String declaration;

    @SerializedName("dress_id")
    public String dressId;

    @SerializedName("target_score")
    public long targetScore;

    @SerializedName("title_sponsor")
    public User titleSponsor;
    public NullableCachedModelProperty<User> titleSponsorDelegate;

    @SerializedName("user")
    public User userInfo;
    public NullableCachedModelProperty<User> userInfoDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishPlayerInfo
    public boolean getChangedTargetCore() {
        return ((Boolean) getDataNode().get(meta_changed_target_score, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishPlayerInfo
    public long getCurScore() {
        return ((Long) getDataNode().get(meta_cur_score, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishPlayerInfo
    public String getDeclaration() {
        return (String) getDataNode().get(meta_declaration, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishPlayerInfo
    public String getDressId() {
        return (String) getDataNode().get(meta_dress_id, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishPlayerInfo
    public long getTargetScore() {
        return ((Long) getDataNode().get(meta_target_score, 0L)).longValue();
    }

    public final User getTitleSponsor() {
        return this.titleSponsorDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkMicStarWishPlayerInfo
    public User getUserInfo() {
        return this.userInfoDelegate.getValue();
    }

    public void setChangedTargetCore(boolean z) {
        getDataNode().set(meta_changed_target_score, Boolean.valueOf(z));
    }

    public void setCurScore(long j) {
        getDataNode().set(meta_cur_score, Long.valueOf(j));
    }

    public void setDeclaration(String str) {
        getDataNode().set(meta_declaration, str);
    }

    public void setDressId(String str) {
        getDataNode().set(meta_dress_id, str);
    }

    public void setTargetScore(long j) {
        getDataNode().set(meta_target_score, Long.valueOf(j));
    }

    public final void setTitleSponsor(User user) {
        this.titleSponsorDelegate.setValue(user);
    }

    public void setUserInfo(User user) {
        this.userInfoDelegate.setValue(user);
    }

    public LinkMicStarWishPlayerInfo() {
        super(ILinkMicStarWishPlayerInfo.class);
        this.userInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_user, null);
        this.titleSponsorDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_title_sponsor, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(935));
        meta_user = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("target_score", 2, c0a2z, null);
        meta_target_score = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("cur_score", 3, c0a2z, null);
        meta_cur_score = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("declaration", 4, c260390A2g, null);
        meta_declaration = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("dress_id", 5, c260390A2g, null);
        meta_dress_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("title_sponsor", 6, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(934));
        meta_title_sponsor = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("changed_target_score", 8, C260360A2d.LIZJ, null);
        meta_changed_target_score = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk3, c21247917yk2, c21247917yk5, c21247917yk, c21247917yk4, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkMicStarWishPlayerInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicStarWishPlayerInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(LinkMicStarWishPlayerInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkMicStarWishPlayerInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.userInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_user, null);
        this.titleSponsorDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_title_sponsor, null);
        getDataNode().initWith(reader, META);
    }
}
