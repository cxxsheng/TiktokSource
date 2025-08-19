package com.bytedance.android.live.profit.fansclub.backend;

import X.C07WH;
import com.bytedance.android.live.profit.fansclub.backend.IFansclubInfoHomePage;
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
/* loaded from: classes39.dex */
public class IFansclubInfoHomePageFlexImpl extends FlexModelBase<IFansclubInfoHomePage> implements IFansclubInfoHomePage, C07WH {
    public final Long activeFansCount;
    public final List<IActivityCard> activityCards;
    public final String anchorName;
    public final String clubName;
    public final String homepageSchema;
    public final String incomeRatio;
    public final Long maxLevel;
    public final Long numOfFansGroup;
    public final Long popularityRankHour;
    public final Long totalFansCount;

    public IFansclubInfoHomePageFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IFansclubInfoHomePage.class));
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubInfoHomePage
    public Long getActiveFansCount() {
        FlexDataNode dataNode = getDataNode();
        IFansclubInfoHomePage.Companion.getClass();
        return (Long) dataNode.get(IFansclubInfoHomePage.Companion.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubInfoHomePage
    public List<IActivityCard> getActivityCards() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IFansclubInfoHomePage.Companion.getClass();
        return (List) dataNode.get(IFansclubInfoHomePage.Companion.LJIIIZ, arrayList);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubInfoHomePage
    public String getAnchorName() {
        FlexDataNode dataNode = getDataNode();
        IFansclubInfoHomePage.Companion.getClass();
        return (String) dataNode.get(IFansclubInfoHomePage.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubInfoHomePage
    public String getClubName() {
        FlexDataNode dataNode = getDataNode();
        IFansclubInfoHomePage.Companion.getClass();
        return (String) dataNode.get(IFansclubInfoHomePage.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubInfoHomePage
    public String getHomepageSchema() {
        FlexDataNode dataNode = getDataNode();
        IFansclubInfoHomePage.Companion.getClass();
        return (String) dataNode.get(IFansclubInfoHomePage.Companion.LJIIJ, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubInfoHomePage
    public String getIncomeRatio() {
        FlexDataNode dataNode = getDataNode();
        IFansclubInfoHomePage.Companion.getClass();
        return (String) dataNode.get(IFansclubInfoHomePage.Companion.LJI, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubInfoHomePage
    public Long getMaxLevel() {
        FlexDataNode dataNode = getDataNode();
        IFansclubInfoHomePage.Companion.getClass();
        return (Long) dataNode.get(IFansclubInfoHomePage.Companion.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubInfoHomePage
    public Long getNumOfFansGroup() {
        FlexDataNode dataNode = getDataNode();
        IFansclubInfoHomePage.Companion.getClass();
        return (Long) dataNode.get(IFansclubInfoHomePage.Companion.LJII, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubInfoHomePage
    public Long getPopularityRankHour() {
        FlexDataNode dataNode = getDataNode();
        IFansclubInfoHomePage.Companion.getClass();
        return (Long) dataNode.get(IFansclubInfoHomePage.Companion.LJFF, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubInfoHomePage
    public Long getTotalFansCount() {
        FlexDataNode dataNode = getDataNode();
        IFansclubInfoHomePage.Companion.getClass();
        return (Long) dataNode.get(IFansclubInfoHomePage.Companion.LJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IFansclubInfoHomePageFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IFansclubInfoHomePage.Companion.getClass();
        dataNode.initWith(reader, IFansclubInfoHomePage.Companion.LJIIJJI);
    }
}
