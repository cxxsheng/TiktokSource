package com.bytedance.android.live.profit.fansclub.backend;

import X.C07WH;
import com.bytedance.android.live.profit.fansclub.backend.IUserFansclubInfoHomePage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IUserFansclubInfoHomePageFlexImpl extends FlexModelBase<IUserFansclubInfoHomePage> implements IUserFansclubInfoHomePage, C07WH {
    public final Long autoLightDownTime;
    public final IFansclubBadge badge;
    public NullableCachedModelProperty<IFansclubBadge> badgeDelegate;
    public final Long intimacy;
    public final Long level;
    public final Long levelAfterLightUp;
    public final Long nextLevelIntimacy;
    public final Integer status;
    public final Long temporaryIntimacy;

    @Override // com.bytedance.android.live.profit.fansclub.backend.IUserFansclubInfoHomePage
    public IFansclubBadge getBadge() {
        return this.badgeDelegate.getValue();
    }

    public IUserFansclubInfoHomePageFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IUserFansclubInfoHomePage.class));
        IUserFansclubInfoHomePage.Companion.getClass();
        this.badgeDelegate = new NullableCachedModelProperty<>(getDataNode(), IUserFansclubInfoHomePage.Companion.LJII, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IUserFansclubInfoHomePage
    public Long getAutoLightDownTime() {
        FlexDataNode dataNode = getDataNode();
        IUserFansclubInfoHomePage.Companion.getClass();
        return (Long) dataNode.get(IUserFansclubInfoHomePage.Companion.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IUserFansclubInfoHomePage
    public Long getIntimacy() {
        FlexDataNode dataNode = getDataNode();
        IUserFansclubInfoHomePage.Companion.getClass();
        return (Long) dataNode.get(IUserFansclubInfoHomePage.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IUserFansclubInfoHomePage
    public Long getLevel() {
        FlexDataNode dataNode = getDataNode();
        IUserFansclubInfoHomePage.Companion.getClass();
        return (Long) dataNode.get(IUserFansclubInfoHomePage.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IUserFansclubInfoHomePage
    public Long getLevelAfterLightUp() {
        FlexDataNode dataNode = getDataNode();
        IUserFansclubInfoHomePage.Companion.getClass();
        return (Long) dataNode.get(IUserFansclubInfoHomePage.Companion.LJ, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IUserFansclubInfoHomePage
    public Long getNextLevelIntimacy() {
        FlexDataNode dataNode = getDataNode();
        IUserFansclubInfoHomePage.Companion.getClass();
        return (Long) dataNode.get(IUserFansclubInfoHomePage.Companion.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IUserFansclubInfoHomePage
    public Integer getStatus() {
        FlexDataNode dataNode = getDataNode();
        IUserFansclubInfoHomePage.Companion.getClass();
        return (Integer) dataNode.get(IUserFansclubInfoHomePage.Companion.LJFF, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IUserFansclubInfoHomePage
    public Long getTemporaryIntimacy() {
        FlexDataNode dataNode = getDataNode();
        IUserFansclubInfoHomePage.Companion.getClass();
        return (Long) dataNode.get(IUserFansclubInfoHomePage.Companion.LJI, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IUserFansclubInfoHomePageFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IUserFansclubInfoHomePage.Companion.getClass();
        this.badgeDelegate = new NullableCachedModelProperty<>(getDataNode(), IUserFansclubInfoHomePage.Companion.LJII, null);
        getDataNode().initWith(reader, IUserFansclubInfoHomePage.Companion.LJIIIZ);
    }
}
