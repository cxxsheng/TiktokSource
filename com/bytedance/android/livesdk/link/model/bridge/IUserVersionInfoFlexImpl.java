package com.bytedance.android.livesdk.link.model.bridge;

import X.C07WH;
import X.C266660AQj;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IUserVersionInfoFlexImpl extends FlexModelBase<IUserVersionInfo> implements IUserVersionInfo, C07WH {
    public final long appId;
    public final long clientVersion;
    public final String devicePlatform;
    public final long webcastVersion;

    public IUserVersionInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IUserVersionInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo
    public long getAppId() {
        FlexDataNode dataNode = getDataNode();
        IUserVersionInfo.Companion.getClass();
        return ((Long) dataNode.get(C266660AQj.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo
    public long getClientVersion() {
        FlexDataNode dataNode = getDataNode();
        IUserVersionInfo.Companion.getClass();
        return ((Long) dataNode.get(C266660AQj.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo
    public String getDevicePlatform() {
        FlexDataNode dataNode = getDataNode();
        IUserVersionInfo.Companion.getClass();
        return (String) dataNode.get(C266660AQj.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo
    public long getWebcastVersion() {
        FlexDataNode dataNode = getDataNode();
        IUserVersionInfo.Companion.getClass();
        return ((Long) dataNode.get(C266660AQj.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IUserVersionInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IUserVersionInfo.Companion.getClass();
        dataNode.initWith(reader, C266660AQj.LJFF);
    }
}
