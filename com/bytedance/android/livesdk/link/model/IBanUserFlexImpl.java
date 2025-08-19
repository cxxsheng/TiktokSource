package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267820AUv;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBanUserFlexImpl extends FlexModelBase<IBanUser> implements IBanUser, C07WH {
    public String reason;
    public final String schemaUrl;
    public final String url;
    public String userId;

    public IBanUserFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBanUser.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBanUser
    public String getReason() {
        FlexDataNode dataNode = getDataNode();
        IBanUser.Companion.getClass();
        return (String) dataNode.get(C267820AUv.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBanUser
    public String getSchemaUrl() {
        FlexDataNode dataNode = getDataNode();
        IBanUser.Companion.getClass();
        return (String) dataNode.get(C267820AUv.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBanUser
    public String getUrl() {
        FlexDataNode dataNode = getDataNode();
        IBanUser.Companion.getClass();
        return (String) dataNode.get(C267820AUv.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBanUser
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        IBanUser.Companion.getClass();
        Long l = (Long) dataNode.get(C267820AUv.LJ, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBanUserFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBanUser.Companion.getClass();
        dataNode.initWith(reader, C267820AUv.LJFF);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBanUser
    public void setReason(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IBanUser.Companion.getClass();
        dataNode.set(C267820AUv.LIZIZ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBanUser
    public void setUserId(String str) {
        Long lValueOf;
        if (str == null) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(Long.parseLong(str));
        }
        FlexDataNode dataNode = getDataNode();
        IBanUser.Companion.getClass();
        dataNode.set(C267820AUv.LJ, lValueOf);
    }
}
