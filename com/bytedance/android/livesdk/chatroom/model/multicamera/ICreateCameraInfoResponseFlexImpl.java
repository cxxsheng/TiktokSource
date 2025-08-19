package com.bytedance.android.livesdk.chatroom.model.multicamera;

import X.C07WH;
import com.bytedance.android.livesdk.chatroom.model.multicamera.ICreateCameraInfoResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ICreateCameraInfoResponseFlexImpl extends FlexModelBase<ICreateCameraInfoResponse> implements ICreateCameraInfoResponse, C07WH {
    public ICameraInfo camera;
    public NullableCachedModelProperty<ICameraInfo> cameraDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.multicamera.ICreateCameraInfoResponse
    public ICameraInfo getCamera() {
        return this.cameraDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.multicamera.ICreateCameraInfoResponse
    public void setCamera(ICameraInfo iCameraInfo) {
        this.cameraDelegate.setValue(iCameraInfo);
    }

    public ICreateCameraInfoResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ICreateCameraInfoResponse.class));
        ICreateCameraInfoResponse.Companion.getClass();
        this.cameraDelegate = new NullableCachedModelProperty<>(getDataNode(), ICreateCameraInfoResponse.Companion.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ICreateCameraInfoResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ICreateCameraInfoResponse.Companion.getClass();
        this.cameraDelegate = new NullableCachedModelProperty<>(getDataNode(), ICreateCameraInfoResponse.Companion.LIZIZ, null);
        getDataNode().initWith(reader, ICreateCameraInfoResponse.Companion.LIZJ);
    }
}
