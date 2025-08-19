package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWC;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IReserveRecordFlexImpl extends FlexModelBase<IReserveRecord> implements IReserveRecord, C07WH {
    public final String battleAttachedInfo;
    public final String descText;
    public final IButton inviteBtn;
    public NullableCachedModelProperty<IButton> inviteBtnDelegate;
    public final IButton replyBtn;
    public NullableCachedModelProperty<IButton> replyBtnDelegate;
    public final String reserveId;
    public final IRoom room;
    public CachedModelProperty<IRoom> roomDelegate;
    public List<? extends IBattleRivalTag> tags;
    public final IBaseUser user;
    public CachedModelProperty<IBaseUser> userDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IReserveRecord
    public IButton getInviteBtn() {
        return this.inviteBtnDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IReserveRecord
    public IButton getReplyBtn() {
        return this.replyBtnDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IReserveRecord
    public IRoom getRoom() {
        return this.roomDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IReserveRecord
    public IBaseUser getUser() {
        return this.userDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IReserveRecord
    public String getBattleAttachedInfo() {
        FlexDataNode dataNode = getDataNode();
        IReserveRecord.Companion.getClass();
        return (String) dataNode.get(C0AWC.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IReserveRecord
    public String getDescText() {
        FlexDataNode dataNode = getDataNode();
        IReserveRecord.Companion.getClass();
        return (String) dataNode.get(C0AWC.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IReserveRecord
    public String getReserveId() {
        FlexDataNode dataNode = getDataNode();
        IReserveRecord.Companion.getClass();
        return (String) dataNode.get(C0AWC.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IReserveRecord
    public List<IBattleRivalTag> getTags() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IReserveRecord.Companion.getClass();
        return (List) dataNode.get(C0AWC.LJ, arrayList);
    }

    public IReserveRecordFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IReserveRecord.class));
        IReserveRecord.Companion.getClass();
        this.userDelegate = new CachedModelProperty<>(getDataNode(), C0AWC.LIZJ, null);
        this.roomDelegate = new CachedModelProperty<>(getDataNode(), C0AWC.LIZLLL, null);
        this.inviteBtnDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWC.LJI, null);
        this.replyBtnDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWC.LJII, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IReserveRecord
    public void setTags(List<? extends IBattleRivalTag> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IReserveRecord.Companion.getClass();
        dataNode.set(C0AWC.LJ, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IReserveRecordFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IReserveRecord.Companion.getClass();
        this.userDelegate = new CachedModelProperty<>(getDataNode(), C0AWC.LIZJ, null);
        this.roomDelegate = new CachedModelProperty<>(getDataNode(), C0AWC.LIZLLL, null);
        this.inviteBtnDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWC.LJI, null);
        this.replyBtnDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWC.LJII, null);
        getDataNode().initWith(reader, C0AWC.LJIIIZ);
    }
}
