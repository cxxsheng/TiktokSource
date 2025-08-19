package com.bytedance.android.livesdk.link.model;

import X.C0AVD;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleUserInfo extends FlexModel<IBattleUserInfo> {
    public static final C0AVD Companion = C0AVD.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IBattleActivityUser getActivityUser();

    IBattleConsecutiveRecordInfo getBattleConsecutiveRecordInfo();

    String getDecText();

    IBattleStarActivityGrade getGrade();

    IBattleStarActivityGradeChange getGradeChange();

    long getMultiPkTeamId();

    int getPkResult();

    int getPkRole();

    List<IBattleRivalTag> getTagList();

    String getTeamCoachScore();

    IUserImgFlipInfo getUserImgFlipInfo();

    IBaseUserInfo getUserInfo();

    void setPkRole(int i);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PKResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PKResult[] $VALUES;
        public static final PKResult PKFail;
        public static final PKResult PKTie;
        public static final PKResult PKUnCompute;
        public static final PKResult PKVictory;

        public static EnumEntries<PKResult> getEntries() {
            return $ENTRIES;
        }

        public static PKResult[] values() {
            return (PKResult[]) $VALUES.clone();
        }

        static {
            PKResult pKResult = new PKResult("PKUnCompute", 0);
            PKUnCompute = pKResult;
            PKResult pKResult2 = new PKResult("PKVictory", 1);
            PKVictory = pKResult2;
            PKResult pKResult3 = new PKResult("PKFail", 2);
            PKFail = pKResult3;
            PKResult pKResult4 = new PKResult("PKTie", 3);
            PKTie = pKResult4;
            PKResult[] pKResultArr = {pKResult, pKResult2, pKResult3, pKResult4};
            $VALUES = pKResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pKResultArr);
        }

        public static PKResult valueOf(String str) {
            return (PKResult) Enum.valueOf(PKResult.class, str);
        }

        public PKResult(String str, int i) {
        }
    }
}
