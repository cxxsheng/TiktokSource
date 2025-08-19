package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWK;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IRecommendAutoMatchInfoFlexImpl extends FlexModelBase<IRecommendAutoMatchInfo> implements IRecommendAutoMatchInfo, C07WH {
    public IText _matchText;
    public NullableCachedModelProperty<IText> _matchTextDelegate;
    public IText _newAnchorMatchText;
    public NullableCachedModelProperty<IText> _newAnchorMatchTextDelegate;
    public long accelerateLimit;
    public IRecommendAutoMatchInfoConfig config;
    public NullableCachedModelProperty<IRecommendAutoMatchInfoConfig> configDelegate;
    public long defaultWaitLimit;
    public String mainTitle;
    public String subTitle;
    public long waitSec;

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo, X.InterfaceC20984416xL
    public IRecommendAutoMatchInfoConfig getConfig() {
        return this.configDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo
    public IText get_matchText() {
        return this._matchTextDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo
    public IText get_newAnchorMatchText() {
        return this._newAnchorMatchTextDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo
    public void setConfig(IRecommendAutoMatchInfoConfig iRecommendAutoMatchInfoConfig) {
        this.configDelegate.setValue(iRecommendAutoMatchInfoConfig);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo
    public void set_matchText(IText iText) {
        this._matchTextDelegate.setValue(iText);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo
    public void set_newAnchorMatchText(IText iText) {
        this._newAnchorMatchTextDelegate.setValue(iText);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo, X.InterfaceC20983916xG
    public long getAccelerateLimit() {
        FlexDataNode dataNode = getDataNode();
        IRecommendAutoMatchInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AWK.LJII, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo, X.InterfaceC20983916xG
    public long getDefaultWaitLimit() {
        FlexDataNode dataNode = getDataNode();
        IRecommendAutoMatchInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AWK.LJIIIIZZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo, X.InterfaceC20983916xG
    public String getMainTitle() {
        FlexDataNode dataNode = getDataNode();
        IRecommendAutoMatchInfo.Companion.getClass();
        return (String) dataNode.get(C0AWK.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo, X.InterfaceC20983916xG
    public String getSubTitle() {
        FlexDataNode dataNode = getDataNode();
        IRecommendAutoMatchInfo.Companion.getClass();
        return (String) dataNode.get(C0AWK.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo, X.InterfaceC20983916xG
    public long getWaitSec() {
        FlexDataNode dataNode = getDataNode();
        IRecommendAutoMatchInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AWK.LJI, 0L)).longValue();
    }

    public IRecommendAutoMatchInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRecommendAutoMatchInfo.class));
        IRecommendAutoMatchInfo.Companion.getClass();
        this.configDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWK.LIZIZ, null);
        this._matchTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWK.LIZJ, null);
        this._newAnchorMatchTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWK.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo
    public void setAccelerateLimit(long j) {
        FlexDataNode dataNode = getDataNode();
        IRecommendAutoMatchInfo.Companion.getClass();
        dataNode.set(C0AWK.LJII, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo
    public void setDefaultWaitLimit(long j) {
        FlexDataNode dataNode = getDataNode();
        IRecommendAutoMatchInfo.Companion.getClass();
        dataNode.set(C0AWK.LJIIIIZZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo
    public void setMainTitle(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IRecommendAutoMatchInfo.Companion.getClass();
        dataNode.set(C0AWK.LJ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo
    public void setSubTitle(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IRecommendAutoMatchInfo.Companion.getClass();
        dataNode.set(C0AWK.LJFF, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo, X.InterfaceC20983916xG
    public void setWaitSec(long j) {
        FlexDataNode dataNode = getDataNode();
        IRecommendAutoMatchInfo.Companion.getClass();
        dataNode.set(C0AWK.LJI, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRecommendAutoMatchInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IRecommendAutoMatchInfo.Companion.getClass();
        this.configDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWK.LIZIZ, null);
        this._matchTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWK.LIZJ, null);
        this._newAnchorMatchTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWK.LIZLLL, null);
        getDataNode().initWith(reader, C0AWK.LJIIIZ);
    }
}
