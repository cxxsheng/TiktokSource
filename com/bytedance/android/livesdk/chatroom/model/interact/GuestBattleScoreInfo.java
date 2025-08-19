package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C0AHY;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleScoreInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.GuestBattleScoreInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GuestBattleScoreInfo extends FlexModelBase<IGuestBattleScoreInfo> implements Parcelable, IGuestBattleScoreInfo, InterfaceC2508409lX, C07WH {
    public static final InterfaceC21248117ym<GuestBattleScoreInfo> META;
    public static final InterfaceC21252217zR meta_crown_grade_rule_img;
    public static final InterfaceC21252217zR meta_description;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_score_type;
    public static final InterfaceC21252217zR meta_tag;

    @SerializedName("crown_grade_rule_img")
    public ImageModel crownGradeRuleImg;
    public NullableCachedModelProperty<ImageModel> crownGradeRuleImgDelegate;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("name")
    public String name;

    @SerializedName("score_type")
    public int scoreType;

    @SerializedName("tag")
    public String tag;
    public static final C0AHY Companion = new Object() { // from class: X.0AHY
    };
    public static final Parcelable.Creator<GuestBattleScoreInfo> CREATOR = new Parcelable.Creator<GuestBattleScoreInfo>() { // from class: X.0AHX
        @Override // android.os.Parcelable.Creator
        public final GuestBattleScoreInfo[] newArray(int i) {
            return new GuestBattleScoreInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GuestBattleScoreInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new GuestBattleScoreInfo();
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleScoreInfo
    public ImageModel getCrownGradeRuleImg() {
        return this.crownGradeRuleImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleScoreInfo
    public String getDescription() {
        return (String) getDataNode().get(meta_description, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleScoreInfo
    public String getName() {
        return (String) getDataNode().get(meta_name, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleScoreInfo
    public int getScoreType() {
        Long l = (Long) getDataNode().get(meta_score_type, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleScoreInfo
    public String getTag() {
        return (String) getDataNode().get(meta_tag, "");
    }

    public void setCrownGradeRuleImg(ImageModel imageModel) {
        this.crownGradeRuleImgDelegate.setValue(imageModel);
    }

    public void setDescription(String str) {
        getDataNode().set(meta_description, str);
    }

    public void setName(String str) {
        getDataNode().set(meta_name, str);
    }

    public void setScoreType(int i) {
        getDataNode().set(meta_score_type, Long.valueOf(i));
    }

    public void setTag(String str) {
        getDataNode().set(meta_tag, str);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public GuestBattleScoreInfo() {
        super(IGuestBattleScoreInfo.class);
        this.crownGradeRuleImgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_crown_grade_rule_img, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestBattleScoreInfo(scoreType=");
        sb.append(getScoreType());
        sb.append(", name=");
        sb.append(getName());
        sb.append(", description=");
        sb.append(getDescription());
        sb.append(", tag=");
        sb.append(getTag());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0AHY] */
    static {
        C21247917yk c21247917yk = new C21247917yk("score_type", 1, C0A2Z.LIZJ, null);
        meta_score_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        meta_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_DESC, 3, c260390A2g, null);
        meta_description = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("tag", 4, c260390A2g, null);
        meta_tag = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("crown_grade_rule_img", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(910));
        meta_crown_grade_rule_img = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GuestBattleScoreInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GuestBattleScoreInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(GuestBattleScoreInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuestBattleScoreInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.crownGradeRuleImgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_crown_grade_rule_img, null);
        getDataNode().initWith(reader, META);
    }
}
