package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267090ASa;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorPrecisionMatchSettingsFlexImpl extends FlexModelBase<IAnchorPrecisionMatchSettings> implements IAnchorPrecisionMatchSettings, C07WH {
    public final boolean acceptPrecisionMatch;
    public final long precisionMatchFrequency;
    public final long precisionMatchPreferGender;

    public IAnchorPrecisionMatchSettingsFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnchorPrecisionMatchSettings.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorPrecisionMatchSettings
    public boolean getAcceptPrecisionMatch() {
        FlexDataNode dataNode = getDataNode();
        IAnchorPrecisionMatchSettings.Companion.getClass();
        return ((Boolean) dataNode.get(C267090ASa.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorPrecisionMatchSettings
    public long getPrecisionMatchFrequency() {
        FlexDataNode dataNode = getDataNode();
        IAnchorPrecisionMatchSettings.Companion.getClass();
        return ((Long) dataNode.get(C267090ASa.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorPrecisionMatchSettings
    public long getPrecisionMatchPreferGender() {
        FlexDataNode dataNode = getDataNode();
        IAnchorPrecisionMatchSettings.Companion.getClass();
        return ((Long) dataNode.get(C267090ASa.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorPrecisionMatchSettingsFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IAnchorPrecisionMatchSettings.Companion.getClass();
        dataNode.initWith(reader, C267090ASa.LJ);
    }
}
