package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C0AHQ;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2448709bu;
import X.C2479509gs;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2479609gt;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.ThemedCompetitionInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ThemedCompetitionInfo extends FlexModelBase<IThemedCompetitionInfo> implements IThemedCompetitionInfo, InterfaceC2479609gt, InterfaceC2508409lX, C07WH {
    public static final C2448709bu Companion = new C2448709bu();
    public static final InterfaceC21248117ym<ThemedCompetitionInfo> META;
    public static final InterfaceC21252217zR meta_competition_id;
    public static final InterfaceC21252217zR meta_current_performer_open_id;
    public static final InterfaceC21252217zR meta_setting;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_user_id_to_score;
    public static final InterfaceC21252217zR meta_user_open_id_to_score;
    public final C0AHQ competitionId$delegate;

    @SerializedName("current_performer_open_id")
    public final String currentPerformerOpenId;
    public final C0AHQ setting$delegate;
    public NullableCachedModelProperty<IThemedCompetitionSetting> settingDelegate;
    public final C0AHQ status$delegate;
    public final C0AHQ userIdToScoreOrigin$delegate;
    public final C0AHQ userOpenIdToScoreOrigin$delegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionInfo
    public long getCompetitionId() {
        return ((Long) getDataNode().get(meta_competition_id, 0L)).longValue();
    }

    public final String getCurrentPerformerOpenId() {
        return (String) getDataNode().get(meta_current_performer_open_id, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionInfo
    public IThemedCompetitionSetting getSetting() {
        return this.settingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionInfo
    public int getStatus() {
        return ((Integer) getDataNode().get(meta_status, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionInfo
    public void setSetting(IThemedCompetitionSetting iThemedCompetitionSetting) {
        this.settingDelegate.setValue(iThemedCompetitionSetting);
    }

    @ProtoMessage("webcast.data.ThemedCompetitionInfo.Score")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class Score extends FlexModelBase<IScore> implements IScore, InterfaceC2508409lX, C07WH {
        public static final C2479509gs Companion = new C2479509gs();
        public static final InterfaceC21248117ym<Score> META;
        public static final InterfaceC21252217zR meta_dress_id;
        public static final InterfaceC21252217zR meta_score;
        public static final InterfaceC21252217zR meta_score_fuzz;
        public static final InterfaceC21252217zR meta_show_effect;
        public static final InterfaceC21252217zR meta_win_type;
        public final C0AHQ dressId$delegate;
        public final C0AHQ score$delegate;
        public final C0AHQ scoreFuzz$delegate;
        public final C0AHQ showFaceEffect$delegate;
        public final C0AHQ winType$delegate;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Score(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IScore
        public String getDressId() {
            return (String) getDataNode().get(meta_dress_id, null);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IScore
        public long getScore() {
            return ((Long) getDataNode().get(meta_score, 0L)).longValue();
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IScore
        public String getScoreFuzz() {
            return (String) getDataNode().get(meta_score_fuzz, "0");
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IScore
        public boolean getShowFaceEffect() {
            return ((Boolean) getDataNode().get(meta_show_effect, Boolean.FALSE)).booleanValue();
        }

        public Score() {
            super(IScore.class);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IScore
        public int getWinType() {
            return ((Integer) getDataNode().get(meta_win_type, Integer.valueOf(ThemedCompetitionWinType.NOT_WIN.getValue()))).intValue();
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("score", 1, C0A2Z.LIZJ, null);
            meta_score = c21247917yk;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("score_fuzz", 2, c260390A2g, null);
            meta_score_fuzz = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("win_type", 3, C260330A2a.LIZJ, null);
            meta_win_type = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("show_effect", 5, C260360A2d.LIZJ, null);
            meta_show_effect = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("dress_id", 6, c260390A2g, null);
            meta_dress_id = c21247917yk5;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Score.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.ThemedCompetitionInfo.Score");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            META = new C21247817yj(Score.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionInfo
    public Map<String, IScore> getUserIdStrToScore() {
        return getUserIdToScore();
    }

    public ThemedCompetitionInfo() {
        super(IThemedCompetitionInfo.class);
        this.settingDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_setting, null);
    }

    private final Map<Long, Score> getUserIdToScoreOrigin() {
        return (Map) getDataNode().get(meta_user_id_to_score, MapsKt__MapsKt.emptyMap());
    }

    private final Map<String, Score> getUserOpenIdToScoreOrigin() {
        return (Map) getDataNode().get(meta_user_open_id_to_score, MapsKt__MapsKt.emptyMap());
    }

    public final Map<String, Score> getUserIdToScore() {
        Map<Long, Score> userIdToScoreOrigin = getUserIdToScoreOrigin();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(userIdToScoreOrigin.size()));
        Iterator<T> it = userIdToScoreOrigin.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(String.valueOf(((Number) entry.getKey()).longValue()), entry.getValue());
        }
        return linkedHashMap;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("setting", 1, new C21247617yh("webcast.data.ThemedCompetitionSetting"), AFLambdaS301S0000000_5.get$arr$(980));
        meta_setting = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("user_open_id_to_score", 5000, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.ThemedCompetitionInfo.Score")), AFLambdaS301S0000000_5.get$arr$(982));
        meta_user_open_id_to_score = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("user_id_to_score", 2, new C1607300ror(c0a2z, new C21247617yh("webcast.data.ThemedCompetitionInfo.Score")), AFLambdaS301S0000000_5.get$arr$(981));
        meta_user_id_to_score = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("status", 3, C260330A2a.LIZJ, null);
        meta_status = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("competition_id", 4, c0a2z, null);
        meta_competition_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("current_performer_open_id", 5001, c260390A2g, null);
        meta_current_performer_open_id = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk, c21247917yk4, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ThemedCompetitionInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ThemedCompetitionInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(ThemedCompetitionInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ThemedCompetitionInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.settingDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_setting, null);
        getDataNode().initWith(reader, META);
    }
}
