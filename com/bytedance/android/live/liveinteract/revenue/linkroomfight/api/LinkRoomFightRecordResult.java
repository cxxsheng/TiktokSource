package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2559709to;
import X.C2559809tp;
import X.C2560709ty;
import X.C260330A2a;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.multilink.base.model.IBattleRecord;
import com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightRecordResult;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ResultType;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkRoomFightRecordResult extends FlexModelBase<ILinkRoomFightRecordResult> implements ILinkRoomFightRecordResult, InterfaceC2508409lX, C07WH {
    public static final C2559809tp Companion = new Object() { // from class: X.09tp
    };
    public static final InterfaceC21248117ym<LinkRoomFightRecordResult> META;
    public static final InterfaceC21252217zR meta_has_more;
    public static final InterfaceC21252217zR meta_records;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("records")
    public List<BattleRecord> recordList;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkRoomFightRecordResult(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightRecordResult
    public boolean getHasMore() {
        return ((Boolean) getDataNode().get(meta_has_more, Boolean.FALSE)).booleanValue();
    }

    public void setHasMore(boolean z) {
        getDataNode().set(meta_has_more, Boolean.valueOf(z));
    }

    public void setRecordList(List<BattleRecord> list) {
        getDataNode().set(meta_records, list);
    }

    public LinkRoomFightRecordResult() {
        super(ILinkRoomFightRecordResult.class);
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class BattleRecord extends FlexModelBase<IBattleRecord> implements IBattleRecord, InterfaceC2508409lX, C07WH {
        public static final C2559709to Companion = new Object() { // from class: X.09to
        };
        public static final InterfaceC21248117ym<BattleRecord> META;
        public static final InterfaceC21252217zR meta_battle_result;
        public static final InterfaceC21252217zR meta_finish_time;
        public static final InterfaceC21252217zR meta_rival_user;

        @SerializedName("battle_result")
        public int _battleResult;

        @SerializedName("finish_time")
        public long finishTime;

        @SerializedName("rival_user")
        public IBaseUser rivalUser;
        public NullableCachedModelProperty<IBaseUser> rivalUserDelegate;

        @Override // com.bytedance.android.livesdk.multilink.base.model.IBattleRecord
        public long getFinishTime() {
            return ((Long) getDataNode().get(meta_finish_time, 0L)).longValue();
        }

        @Override // com.bytedance.android.livesdk.multilink.base.model.IBattleRecord
        public IBaseUser getRivalUser() {
            return this.rivalUserDelegate.getValue();
        }

        @Override // com.bytedance.android.livesdk.multilink.base.model.IBattleRecord
        public int get_battleResult() {
            return ((Integer) getDataNode().get(meta_battle_result, 0)).intValue();
        }

        public void setFinishTime(long j) {
            getDataNode().set(meta_finish_time, Long.valueOf(j));
        }

        public void setRivalUser(IBaseUser iBaseUser) {
            this.rivalUserDelegate.setValue(iBaseUser);
        }

        public void set_battleResult(int i) {
            getDataNode().set(meta_battle_result, Integer.valueOf(i));
        }

        public BattleRecord() {
            super(IBattleRecord.class);
            this.rivalUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_rival_user, null);
        }

        public final ResultType getBattleResultType() {
            C2560709ty c2560709ty = ResultType.Companion;
            int i = get_battleResult();
            c2560709ty.getClass();
            for (ResultType resultType : ResultType.values()) {
                if (resultType.getValue() == i) {
                    return resultType;
                }
            }
            return ResultType.NONE;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.09to] */
        static {
            C21247917yk c21247917yk = new C21247917yk("rival_user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(643));
            meta_rival_user = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("finish_time", 2, C0A2Z.LIZJ, null);
            meta_finish_time = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("battle_result", 3, C260330A2a.LIZJ, null);
            meta_battle_result = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BattleRecord.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.ListRoomBattleRecordResponse.BattleRecord");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            META = new C21247817yj(BattleRecord.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public BattleRecord(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.rivalUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_rival_user, null);
            getDataNode().initWith(reader, META);
        }
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightRecordResult
    public List<BattleRecord> getRecordList() {
        return (List) getDataNode().get(meta_records, new ArrayList());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09tp] */
    static {
        C21247917yk c21247917yk = new C21247917yk("has_more", 2, C260360A2d.LIZJ, null);
        meta_has_more = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("records", 1, new C1607280rop(new C21247617yh("webcast.api.linkmic_profit.ListRoomBattleRecordResponse.BattleRecord")), AFLambdaS301S0000000_5.get$arr$(644));
        meta_records = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkRoomFightRecordResult.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.ListRoomBattleRecordResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkRoomFightRecordResult.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
