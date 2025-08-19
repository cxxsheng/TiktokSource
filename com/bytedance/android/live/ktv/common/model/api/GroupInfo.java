package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GroupInfo implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("id")
    public long b;

    @SerializedName("name")
    public String c;

    @SerializedName("avatar")
    public IImageModel d;

    @SerializedName("population")
    public long e;

    @SerializedName("user_in_group_status")
    public int f;

    public final IImageModel getAvatar() {
        return this.d;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final long getId() {
        return this.b;
    }

    public final String getName() {
        return this.c;
    }

    public final long getPopulation() {
        return this.e;
    }

    public final int getUser_in_group_status() {
        return this.f;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UserInGroupStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UserInGroupStatus[] $VALUES;
        public static final UserInGroupStatus Applied;
        public static final UserInGroupStatus Clear;
        public static final UserInGroupStatus Engaged;
        public final int value;

        public static EnumEntries<UserInGroupStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static UserInGroupStatus[] values() {
            return (UserInGroupStatus[]) $VALUES.clone();
        }

        static {
            UserInGroupStatus userInGroupStatus = new UserInGroupStatus("Clear", 0, 0);
            Clear = userInGroupStatus;
            UserInGroupStatus userInGroupStatus2 = new UserInGroupStatus("Applied", 1, 1);
            Applied = userInGroupStatus2;
            UserInGroupStatus userInGroupStatus3 = new UserInGroupStatus("Engaged", 2, 2);
            Engaged = userInGroupStatus3;
            UserInGroupStatus[] userInGroupStatusArr = {userInGroupStatus, userInGroupStatus2, userInGroupStatus3};
            $VALUES = userInGroupStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(userInGroupStatusArr);
        }

        public static UserInGroupStatus valueOf(String str) {
            return (UserInGroupStatus) Enum.valueOf(UserInGroupStatus.class, str);
        }

        public UserInGroupStatus(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public GroupInfo() {
        this.a = new ReflectiveFlexDataNode(this);
        this.c = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("name", 2, C260390A2g.LIZJ, null), new C21247917yk("user_in_group_status", 5, C260330A2a.LIZJ, null), c21247917yk, new C21247917yk("avatar", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(503)), new C21247917yk("population", 4, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GroupInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetGroupInfoResponse.GroupInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(GroupInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GroupInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.c = "";
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
