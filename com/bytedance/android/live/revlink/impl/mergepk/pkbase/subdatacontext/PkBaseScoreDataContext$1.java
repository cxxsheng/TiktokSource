package com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext;

import X.C0PH7;
import X.C20880916ge;
import X.C20892416iV;
import X.C20895816j3;
import X.C20896316j8;
import X.C20903816kL;
import X.C20959016tF;
import X.C20965616uJ;
import X.C21223317um;
import X.C946800adX;
import X.InterfaceC1638720sdX;
import X.InterfaceC20896516jA;
import X.InterfaceC20899116ja;
import X.InterfaceC20901816k1;
import X.InterfaceC20945216r1;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import com.bytedance.android.livesdk.link.model.IBattleMessageScore;
import com.bytedance.android.livesdk.link.model.ILinkMicMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final /* synthetic */ class PkBaseScoreDataContext$1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
    public PkBaseScoreDataContext$1(Object obj) {
        super(1, obj, C20895816j3.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) throws JSONException {
        invoke2(interfaceC1638720sdX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) throws JSONException {
        List listEmptyList;
        InterfaceC20945216r1 interfaceC20945216r1LLFII;
        List<? extends InterfaceC20899116ja> list;
        InterfaceC20945216r1 interfaceC20945216r1LLFII2;
        String strLIZJ;
        NextLiveData<Boolean> nextLiveDataIsHugeRewardPk;
        C20880916ge c20880916geLLLLZLL;
        String strLIZIZ;
        List list2;
        List listEmptyList2;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20903816kL c20903816kLN;
        long jLIZJ;
        C20903816kL c20903816kLN2;
        C20895816j3 c20895816j3 = (C20895816j3) this.receiver;
        c20895816j3.getClass();
        if (interfaceC1638720sdX instanceof ILinkMicMessageBridge) {
            ILinkMicMessage iLinkMicMessage = (ILinkMicMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicMessage.class);
            if (((int) iLinkMicMessage.getType()) == 202) {
                if (iLinkMicMessage.getChannelId() != 0 && (interfaceC20901816k1 = c20895816j3.e) != null && (c20903816kLN = interfaceC20901816k1.N()) != null && c20903816kLN.LIZJ() != 0) {
                    long channelId = iLinkMicMessage.getChannelId();
                    InterfaceC20901816k1 interfaceC20901816k12 = c20895816j3.e;
                    if (interfaceC20901816k12 != null && (c20903816kLN2 = interfaceC20901816k12.N()) != null) {
                        jLIZJ = c20903816kLN2.LIZJ();
                    } else {
                        jLIZJ = 0;
                    }
                    if (channelId != jLIZJ) {
                        return;
                    }
                }
                if (!(c20895816j3.b.getValue() instanceof C20959016tF)) {
                    return;
                }
                NextLiveData<C20965616uJ> nextLiveData = c20895816j3.i;
                List<IBattleMessageScore> userScores = iLinkMicMessage.getUserScores();
                if (userScores == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(userScores)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                nextLiveData.setValue(new C20965616uJ(listEmptyList, iLinkMicMessage.getBreakthroughInfo(), PkBaseStateMachine.Source.BattleMsg.ordinal()));
                if (iLinkMicMessage.getBreakthroughInfo() != null) {
                    MutableLiveData<C20965616uJ> mutableLiveData = c20895816j3.k;
                    List<IBattleMessageScore> userScores2 = iLinkMicMessage.getUserScores();
                    if (userScores2 == null || (listEmptyList2 = CollectionsKt___CollectionsKt.toList(userScores2)) == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    mutableLiveData.setValue(new C20965616uJ(listEmptyList2, iLinkMicMessage.getBreakthroughInfo(), 0));
                }
                String scoreUpdateLogId = iLinkMicMessage.getScoreUpdateLogId();
                int updateMessageFrom = iLinkMicMessage.getUpdateMessageFrom();
                C20892416iV c20892416iV = C20892416iV.LIZ;
                c20892416iV.getClass();
                if (!((Boolean) C20892416iV.LIZJ.getValue(c20892416iV, C20892416iV.LIZIZ[0])).booleanValue()) {
                    if (scoreUpdateLogId != null && scoreUpdateLogId.length() > 0) {
                        c20895816j3.o.remove(scoreUpdateLogId);
                    }
                } else if (scoreUpdateLogId != null && scoreUpdateLogId.length() != 0 && c20895816j3.o.get(scoreUpdateLogId) != null) {
                    long jLIZIZ = C946800adX.LIZIZ();
                    JSONObject jSONObject = new JSONObject();
                    Long l = c20895816j3.o.get(scoreUpdateLogId);
                    if (l != null) {
                        long jLongValue = l.longValue();
                        if (jLongValue != 0) {
                            if (updateMessageFrom == 1) {
                                jSONObject.put("is_point_to_point_message", 1);
                            } else {
                                jSONObject.put("is_point_to_point_message", 0);
                            }
                            jSONObject.put("time_since_send_gift", jLIZIZ - jLongValue);
                            InterfaceC20901816k1 interfaceC20901816k13 = c20895816j3.e;
                            if (interfaceC20901816k13 != null && (interfaceC20945216r1LLFII = interfaceC20901816k13.LLFII()) != null) {
                                interfaceC20945216r1LLFII.LJFF(LiveTracingMonitorKt.EventModule.PK, "pk_audience_score_message_optimize", jSONObject);
                            }
                        }
                    }
                }
                InterfaceC20901816k1 interfaceC20901816k14 = c20895816j3.e;
                if (interfaceC20901816k14 != null && interfaceC20901816k14.D() != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TYPE_BATTLE_DATA msgId=");
                    sb.append(iLinkMicMessage.getMessageId());
                    sb.append(": ");
                    List<IBattleMessageScore> userScores3 = iLinkMicMessage.getUserScores();
                    if (userScores3 != null && (list2 = CollectionsKt___CollectionsKt.toList(userScores3)) != null) {
                        strLIZIZ = C0PH7.LIZIZ(list2);
                    } else {
                        strLIZIZ = null;
                    }
                    sb.append(strLIZIZ);
                    C21223317um.LIZLLL("ttlive_anchor_link_multi_pk", StringBuilderCache.release(sb));
                }
                List<IBattleMessageScore> userScores4 = iLinkMicMessage.getUserScores();
                if (userScores4 != null) {
                    list = CollectionsKt___CollectionsKt.toList(userScores4);
                } else {
                    list = null;
                }
                if (c20895816j3.Zk1(list)) {
                    ArrayList arrayList = new ArrayList();
                    List<IBattleMessageScore> userScores5 = iLinkMicMessage.getUserScores();
                    if (userScores5 != null) {
                        for (IBattleMessageScore iBattleMessageScore : userScores5) {
                            String userId = iBattleMessageScore.getUserId();
                            InterfaceC20901816k1 interfaceC20901816k15 = c20895816j3.e;
                            if (interfaceC20901816k15 != null && (c20880916geLLLLZLL = interfaceC20901816k15.LLLLZLL()) != null) {
                                strLIZJ = c20880916geLLLLZLL.LIZJ();
                            } else {
                                strLIZJ = null;
                            }
                            if (Intrinsics.areEqual(userId, strLIZJ)) {
                                arrayList.add(new C20896316j8(iBattleMessageScore, iLinkMicMessage.getFromUser(), iLinkMicMessage.getBattleBarConfig(), iLinkMicMessage.get_fromUserId()));
                                c20895816j3.f4305m.setValue(Boolean.valueOf(iBattleMessageScore.getNewScoreOpen()));
                                InterfaceC20896516jA interfaceC20896516jA = c20895816j3.d;
                                if (interfaceC20896516jA != null && (nextLiveDataIsHugeRewardPk = interfaceC20896516jA.isHugeRewardPk()) != null) {
                                    nextLiveDataIsHugeRewardPk.setValue(Boolean.valueOf(iBattleMessageScore.isHugeRewardPk()));
                                }
                            } else {
                                arrayList.add(new C20896316j8(iBattleMessageScore, null, null, null));
                            }
                        }
                    }
                    c20895816j3.g.setValue(arrayList);
                    c20895816j3.c.setValue(arrayList);
                    c20895816j3.cl1();
                }
                String scoreUpdateLogId2 = iLinkMicMessage.getScoreUpdateLogId();
                int updateMessageFrom2 = iLinkMicMessage.getUpdateMessageFrom();
                C20892416iV c20892416iV2 = C20892416iV.LIZ;
                c20892416iV2.getClass();
                if (!((Boolean) C20892416iV.LIZJ.getValue(c20892416iV2, C20892416iV.LIZIZ[0])).booleanValue()) {
                    if (scoreUpdateLogId2 == null || scoreUpdateLogId2.length() <= 0) {
                        return;
                    }
                    c20895816j3.o.remove(scoreUpdateLogId2);
                    return;
                }
                if (scoreUpdateLogId2 == null || scoreUpdateLogId2.length() == 0 || c20895816j3.o.get(scoreUpdateLogId2) == null) {
                    return;
                }
                long jLIZIZ2 = C946800adX.LIZIZ();
                JSONObject jSONObject2 = new JSONObject();
                Long l2 = c20895816j3.o.get(scoreUpdateLogId2);
                if (l2 == null) {
                    return;
                }
                long jLongValue2 = l2.longValue();
                if (jLongValue2 == 0) {
                    return;
                }
                if (updateMessageFrom2 == 1) {
                    jSONObject2.put("is_point_to_point_message", 1);
                } else {
                    jSONObject2.put("is_point_to_point_message", 0);
                }
                jSONObject2.put("time_since_send_gift", jLIZIZ2 - jLongValue2);
                InterfaceC20901816k1 interfaceC20901816k16 = c20895816j3.e;
                if (interfaceC20901816k16 == null || (interfaceC20945216r1LLFII2 = interfaceC20901816k16.LLFII()) == null) {
                    return;
                }
                interfaceC20945216r1LLFII2.LJFF(LiveTracingMonitorKt.EventModule.MULTI_LINKER, "pk_audience_score_message_optimize", jSONObject2);
            }
        }
    }
}
