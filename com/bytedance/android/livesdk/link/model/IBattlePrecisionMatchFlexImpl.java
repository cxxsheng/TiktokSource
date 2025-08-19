package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0A77;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattlePrecisionMatchFlexImpl extends FlexModelBase<IBattlePrecisionMatch> implements IBattlePrecisionMatch, C07WH {
    public final String activityId;
    public final String activityName;
    public final String battleAttachedInfo;
    public final long duration;
    public final String matchReason;
    public final List<IBattlePrecisionMatcher> matcherList;
    public final String notDisturbText;
    public final long precisionMatchId;
    public final String recommendReason;
    public final String signExtra;
    public final int source;
    public final String sponsorId;
    public final long waitSeconds;

    public IBattlePrecisionMatchFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattlePrecisionMatch.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch
    public String getActivityId() {
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatch.Companion.getClass();
        return (String) dataNode.get(C0A77.LJIIJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch
    public String getActivityName() {
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatch.Companion.getClass();
        return (String) dataNode.get(C0A77.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch
    public String getBattleAttachedInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatch.Companion.getClass();
        return (String) dataNode.get(C0A77.LJIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatch.Companion.getClass();
        return ((Long) dataNode.get(C0A77.LJIIJJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch
    public String getMatchReason() {
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatch.Companion.getClass();
        return (String) dataNode.get(C0A77.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch
    public List<IBattlePrecisionMatcher> getMatcherList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatch.Companion.getClass();
        return (List) dataNode.get(C0A77.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch
    public String getNotDisturbText() {
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatch.Companion.getClass();
        return (String) dataNode.get(C0A77.LJIIIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch
    public long getPrecisionMatchId() {
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatch.Companion.getClass();
        return ((Long) dataNode.get(C0A77.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch
    public String getRecommendReason() {
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatch.Companion.getClass();
        return (String) dataNode.get(C0A77.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch
    public String getSignExtra() {
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatch.Companion.getClass();
        return (String) dataNode.get(C0A77.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch
    public int getSource() {
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatch.Companion.getClass();
        return ((Integer) dataNode.get(C0A77.LJIIIIZZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch
    public String getSponsorId() {
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatch.Companion.getClass();
        Long l = (Long) dataNode.get(C0A77.LJIILIIL, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch
    public long getWaitSeconds() {
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatch.Companion.getClass();
        return ((Long) dataNode.get(C0A77.LIZLLL, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattlePrecisionMatchFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatch.Companion.getClass();
        dataNode.initWith(reader, C0A77.LJIILJJIL);
    }
}
