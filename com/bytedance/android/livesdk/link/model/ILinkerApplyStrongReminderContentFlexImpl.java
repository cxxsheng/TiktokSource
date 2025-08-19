package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C261000A4p;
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
/* loaded from: classes51.dex */
public class ILinkerApplyStrongReminderContentFlexImpl extends FlexModelBase<ILinkerApplyStrongReminderContent> implements ILinkerApplyStrongReminderContent, C07WH {
    public final int source;
    public final IBaseUser user;
    public NullableCachedModelProperty<IBaseUser> userDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ILinkerApplyStrongReminderContent
    public IBaseUser getUser() {
        return this.userDelegate.getValue();
    }

    public ILinkerApplyStrongReminderContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerApplyStrongReminderContent.class));
        ILinkerApplyStrongReminderContent.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), C261000A4p.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerApplyStrongReminderContent
    public int getSource() {
        FlexDataNode dataNode = getDataNode();
        ILinkerApplyStrongReminderContent.Companion.getClass();
        return ((Integer) dataNode.get(C261000A4p.LIZJ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerApplyStrongReminderContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkerApplyStrongReminderContent.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), C261000A4p.LIZIZ, null);
        getDataNode().initWith(reader, C261000A4p.LIZLLL);
    }
}
