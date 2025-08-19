package com.bytedance.android.live.liveinteract.linkpanel.model;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C2564709uc;
import X.InterfaceC21248117ym;
import X.InterfaceC2508409lX;
import com.bytedance.android.livesdk.multilink.base.model.IInviteFriendsBody;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class InviteFriendsBody extends FlexModelBase<IInviteFriendsBody> implements IInviteFriendsBody, InterfaceC2508409lX, C07WH {
    public static final C2564709uc Companion = new Object() { // from class: X.09uc
    };
    public static final InterfaceC21248117ym<InviteFriendsBody> META = new C21247817yj(InviteFriendsBody.class, new C21247617yh("webcast.api.linkmic_audience.InviteFriendResponse.ResponseData"), new ArrayList(), new ArrayList(), C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InviteFriendsBody.class)));
    public List<Long> invitedUidList;

    @Override // com.bytedance.android.livesdk.multilink.base.model.IInviteFriendsBody
    public List<Long> getInvitedUidList() {
        return this.invitedUidList;
    }

    public InviteFriendsBody() {
        super(IInviteFriendsBody.class);
        this.invitedUidList = CollectionsKt__CollectionsKt.emptyList();
    }

    public void setInvitedUidList(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.invitedUidList = list;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InviteFriendsBody(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.invitedUidList = CollectionsKt__CollectionsKt.emptyList();
        getDataNode().initWith(reader, META);
    }
}
