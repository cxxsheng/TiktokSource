package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C09YY;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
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

@ProtoMessage("webcast.data.StarwishStageToast")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class StarwishStageToast extends FlexModelBase<IStarwishStageToast> implements IStarwishStageToast, InterfaceC2508409lX, C07WH {
    public static final C09YY Companion = new C09YY();
    public static final InterfaceC21248117ym<StarwishStageToast> META;
    public static final InterfaceC21252217zR meta_from_user;
    public static final InterfaceC21252217zR meta_leave_user;
    public static final InterfaceC21252217zR meta_to_user;
    public static final InterfaceC21252217zR meta_toast_type;

    @SerializedName("from_user")
    public User fromUser;
    public NullableCachedModelProperty<User> fromUserDelegate;

    @SerializedName("leave_user")
    public User leaveUser;
    public NullableCachedModelProperty<User> leaveUserDelegate;

    @SerializedName("to_user")
    public User toUser;
    public NullableCachedModelProperty<User> toUserDelegate;

    @SerializedName("toast_type")
    public int toastType;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IStarwishStageToast
    public User getFromUser() {
        return this.fromUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IStarwishStageToast
    public User getLeaveUser() {
        return this.leaveUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IStarwishStageToast
    public User getToUser() {
        return this.toUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IStarwishStageToast
    public int getToastType() {
        return ((Integer) getDataNode().get(meta_toast_type, 0)).intValue();
    }

    public void setFromUser(User user) {
        this.fromUserDelegate.setValue(user);
    }

    public void setLeaveUser(User user) {
        this.leaveUserDelegate.setValue(user);
    }

    public void setToUser(User user) {
        this.toUserDelegate.setValue(user);
    }

    public void setToastType(int i) {
        getDataNode().set(meta_toast_type, Integer.valueOf(i));
    }

    public StarwishStageToast() {
        super(IStarwishStageToast.class);
        this.fromUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_from_user, null);
        this.toUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_to_user, null);
        this.leaveUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_leave_user, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("from_user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(967));
        meta_from_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("to_user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(969));
        meta_to_user = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("leave_user", 4, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(968));
        meta_leave_user = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("toast_type", 3, C260330A2a.LIZJ, null);
        meta_toast_type = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(StarwishStageToast.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StarwishStageToast");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(StarwishStageToast.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StarwishStageToast(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.fromUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_from_user, null);
        this.toUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_to_user, null);
        this.leaveUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_leave_user, null);
        getDataNode().initWith(reader, META);
    }
}
