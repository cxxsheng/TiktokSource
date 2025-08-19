package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260380A2f;
import X.C263530AEi;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdk.chatroom.model.LinkmicEntranceList;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.linkmic_audience.InteractEntranceResponse.EntranceList")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicEntranceList extends FlexModelBase<ILinkmicEntranceList> implements Parcelable, ILinkmicEntranceList, InterfaceC2508409lX, C07WH {
    public static final InterfaceC21248117ym<LinkmicEntranceList> META;
    public static final InterfaceC21252217zR meta_animation_duration;
    public static final InterfaceC21252217zR meta_list;
    public static final InterfaceC21252217zR meta_rotate_cycle_sec;

    @SerializedName("animation_duration")
    public final float animationDuration;

    @SerializedName("list")
    public final List<ILinkmicInteractEntrance> linkmicEntranceList;

    @SerializedName("rotate_cycle_sec")
    public final int rotateCycleSec;
    public static final C263530AEi Companion = new C263530AEi();
    public static final Parcelable.Creator<LinkmicEntranceList> CREATOR = new Parcelable.Creator<LinkmicEntranceList>() { // from class: X.0AFr
        @Override // android.os.Parcelable.Creator
        public final LinkmicEntranceList[] newArray(int i) {
            return new LinkmicEntranceList[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LinkmicEntranceList createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new LinkmicEntranceList();
        }
    };

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicEntranceList(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicEntranceList
    public float getAnimationDuration() {
        return ((Float) getDataNode().get(meta_animation_duration, Float.valueOf(0.0f))).floatValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicEntranceList
    public int getRotateCycleSec() {
        Long l = (Long) getDataNode().get(meta_rotate_cycle_sec, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public LinkmicEntranceList() {
        super(ILinkmicEntranceList.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicEntranceList
    public List<ILinkmicInteractEntrance> getLinkmicEntranceList() {
        List<ILinkmicInteractEntrance> list = (List) getDataNode().get(meta_list, new ArrayList());
        if (list == null) {
            return null;
        }
        return list;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("list", 1, new C1607280rop(new C21247617yh("webcast.data.LinkmicInteractEntrance")), AFLambdaS301S0000000_5.get$arr$(829));
        meta_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rotate_cycle_sec", 2, C0A2Z.LIZJ, null);
        meta_rotate_cycle_sec = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("animation_duration", 3, C260380A2f.LIZJ, null);
        meta_animation_duration = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicEntranceList.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.InteractEntranceResponse.EntranceList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkmicEntranceList.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
