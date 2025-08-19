package com.bytedance.android.live.profit.privilege.model.danmu;

import X.C07WH;
import X.C1635960sZ5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class ScreenChatSendResponseFlexImpl extends FlexModelBase<ScreenChatSendResponse> implements ScreenChatSendResponse, C07WH {
    public IImageModel identityLabel;
    public NullableCachedModelProperty<IImageModel> identityLabelDelegate;
    public long leftDiamond;
    public long msgId;
    public String orderId;
    public int showIdentity;
    public long skin;
    public String toast;
    public IBaseUser user;
    public NullableCachedModelProperty<IBaseUser> userDelegate;

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public IImageModel getIdentityLabel() {
        return this.identityLabelDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public IBaseUser getUser() {
        return this.userDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public void setIdentityLabel(IImageModel iImageModel) {
        this.identityLabelDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public void setUser(IBaseUser iBaseUser) {
        this.userDelegate.setValue(iBaseUser);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public long getLeftDiamond() {
        FlexDataNode dataNode = getDataNode();
        ScreenChatSendResponse.Companion.getClass();
        return ((Long) dataNode.get(C1635960sZ5.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public long getMsgId() {
        FlexDataNode dataNode = getDataNode();
        ScreenChatSendResponse.Companion.getClass();
        return ((Long) dataNode.get(C1635960sZ5.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public String getOrderId() {
        FlexDataNode dataNode = getDataNode();
        ScreenChatSendResponse.Companion.getClass();
        return (String) dataNode.get(C1635960sZ5.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public int getShowIdentity() {
        FlexDataNode dataNode = getDataNode();
        ScreenChatSendResponse.Companion.getClass();
        return ((Integer) dataNode.get(C1635960sZ5.LJI, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public long getSkin() {
        FlexDataNode dataNode = getDataNode();
        ScreenChatSendResponse.Companion.getClass();
        return ((Long) dataNode.get(C1635960sZ5.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        ScreenChatSendResponse.Companion.getClass();
        return (String) dataNode.get(C1635960sZ5.LJ, null);
    }

    public ScreenChatSendResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ScreenChatSendResponse.class));
        ScreenChatSendResponse.Companion.getClass();
        this.identityLabelDelegate = new NullableCachedModelProperty<>(getDataNode(), C1635960sZ5.LJII, null);
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), C1635960sZ5.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public void setOrderId(String str) {
        FlexDataNode dataNode = getDataNode();
        ScreenChatSendResponse.Companion.getClass();
        dataNode.set(C1635960sZ5.LIZJ, str);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public void setToast(String str) {
        FlexDataNode dataNode = getDataNode();
        ScreenChatSendResponse.Companion.getClass();
        dataNode.set(C1635960sZ5.LJ, str);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public void setLeftDiamond(long j) {
        FlexDataNode dataNode = getDataNode();
        ScreenChatSendResponse.Companion.getClass();
        dataNode.set(C1635960sZ5.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public void setMsgId(long j) {
        FlexDataNode dataNode = getDataNode();
        ScreenChatSendResponse.Companion.getClass();
        dataNode.set(C1635960sZ5.LIZLLL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public void setShowIdentity(int i) {
        FlexDataNode dataNode = getDataNode();
        ScreenChatSendResponse.Companion.getClass();
        dataNode.set(C1635960sZ5.LJI, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse
    public void setSkin(long j) {
        FlexDataNode dataNode = getDataNode();
        ScreenChatSendResponse.Companion.getClass();
        dataNode.set(C1635960sZ5.LJFF, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScreenChatSendResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ScreenChatSendResponse.Companion.getClass();
        this.identityLabelDelegate = new NullableCachedModelProperty<>(getDataNode(), C1635960sZ5.LJII, null);
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), C1635960sZ5.LJIIIIZZ, null);
        getDataNode().initWith(reader, C1635960sZ5.LJIIIZ);
    }
}
