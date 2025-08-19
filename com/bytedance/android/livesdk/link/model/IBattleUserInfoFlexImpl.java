package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVD;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleUserInfoFlexImpl extends FlexModelBase<IBattleUserInfo> implements IBattleUserInfo, C07WH {
    public final IBattleActivityUser activityUser;
    public NullableCachedModelProperty<IBattleActivityUser> activityUserDelegate;
    public final IBattleConsecutiveRecordInfo battleConsecutiveRecordInfo;
    public NullableCachedModelProperty<IBattleConsecutiveRecordInfo> battleConsecutiveRecordInfoDelegate;
    public final String decText;
    public final IBattleStarActivityGrade grade;
    public final IBattleStarActivityGradeChange gradeChange;
    public NullableCachedModelProperty<IBattleStarActivityGradeChange> gradeChangeDelegate;
    public NullableCachedModelProperty<IBattleStarActivityGrade> gradeDelegate;
    public final long multiPkTeamId;
    public final int pkResult;
    public int pkRole;
    public final List<IBattleRivalTag> tagList;
    public final String teamCoachScore;
    public final IUserImgFlipInfo userImgFlipInfo;
    public NullableCachedModelProperty<IUserImgFlipInfo> userImgFlipInfoDelegate;
    public final IBaseUserInfo userInfo;
    public NullableCachedModelProperty<IBaseUserInfo> userInfoDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserInfo
    public IBattleActivityUser getActivityUser() {
        return this.activityUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserInfo
    public IBattleConsecutiveRecordInfo getBattleConsecutiveRecordInfo() {
        return this.battleConsecutiveRecordInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserInfo
    public IBattleStarActivityGrade getGrade() {
        return this.gradeDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserInfo
    public IBattleStarActivityGradeChange getGradeChange() {
        return this.gradeChangeDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserInfo
    public IUserImgFlipInfo getUserImgFlipInfo() {
        return this.userImgFlipInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserInfo
    public IBaseUserInfo getUserInfo() {
        return this.userInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserInfo
    public String getDecText() {
        FlexDataNode dataNode = getDataNode();
        IBattleUserInfo.Companion.getClass();
        return (String) dataNode.get(C0AVD.LJIIJJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserInfo
    public long getMultiPkTeamId() {
        FlexDataNode dataNode = getDataNode();
        IBattleUserInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AVD.LJIIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserInfo
    public int getPkResult() {
        FlexDataNode dataNode = getDataNode();
        IBattleUserInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AVD.LJIIIIZZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserInfo
    public int getPkRole() {
        FlexDataNode dataNode = getDataNode();
        IBattleUserInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AVD.LJII, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserInfo
    public List<IBattleRivalTag> getTagList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleUserInfo.Companion.getClass();
        return (List) dataNode.get(C0AVD.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserInfo
    public String getTeamCoachScore() {
        FlexDataNode dataNode = getDataNode();
        IBattleUserInfo.Companion.getClass();
        return (String) dataNode.get(C0AVD.LJI, "");
    }

    public IBattleUserInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleUserInfo.class));
        IBattleUserInfo.Companion.getClass();
        this.userInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVD.LIZIZ, null);
        this.battleConsecutiveRecordInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVD.LIZLLL, null);
        this.gradeDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVD.LJ, null);
        this.gradeChangeDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVD.LJFF, null);
        this.activityUserDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVD.LJIIIZ, null);
        this.userImgFlipInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVD.LJIIL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleUserInfo
    public void setPkRole(int i) {
        FlexDataNode dataNode = getDataNode();
        IBattleUserInfo.Companion.getClass();
        dataNode.set(C0AVD.LJII, Integer.valueOf(i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleUserInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleUserInfo.Companion.getClass();
        this.userInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVD.LIZIZ, null);
        this.battleConsecutiveRecordInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVD.LIZLLL, null);
        this.gradeDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVD.LJ, null);
        this.gradeChangeDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVD.LJFF, null);
        this.activityUserDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVD.LJIIIZ, null);
        this.userImgFlipInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVD.LJIIL, null);
        getDataNode().initWith(reader, C0AVD.LJIILIIL);
    }
}
