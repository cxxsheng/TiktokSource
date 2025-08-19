package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVW;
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
public class IPKRecordFlexImpl extends FlexModelBase<IPKRecord> implements IPKRecord, C07WH {
    public final long battleStartTime;
    public final String myScoreText;
    public final String oppositeScoreText;
    public final int resultType;
    public final IBattleUserInfo userInfo;
    public NullableCachedModelProperty<IBattleUserInfo> userInfoDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IPKRecord
    public IBattleUserInfo getUserInfo() {
        return this.userInfoDelegate.getValue();
    }

    public IPKRecordFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPKRecord.class));
        IPKRecord.Companion.getClass();
        this.userInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVW.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKRecord
    public long getBattleStartTime() {
        FlexDataNode dataNode = getDataNode();
        IPKRecord.Companion.getClass();
        return ((Long) dataNode.get(C0AVW.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKRecord
    public String getMyScoreText() {
        FlexDataNode dataNode = getDataNode();
        IPKRecord.Companion.getClass();
        return (String) dataNode.get(C0AVW.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKRecord
    public String getOppositeScoreText() {
        FlexDataNode dataNode = getDataNode();
        IPKRecord.Companion.getClass();
        return (String) dataNode.get(C0AVW.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKRecord
    public int getResultType() {
        FlexDataNode dataNode = getDataNode();
        IPKRecord.Companion.getClass();
        return ((Integer) dataNode.get(C0AVW.LIZJ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPKRecordFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IPKRecord.Companion.getClass();
        this.userInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVW.LIZLLL, null);
        getDataNode().initWith(reader, C0AVW.LJI);
    }
}
