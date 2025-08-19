package com.bytedance.android.live.liveinteract.chatroom.chatroom.model;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2559209tj;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.multilink.base.model.IPositionItem;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PositionItem extends FlexModelBase<IPositionItem> implements IPositionItem, InterfaceC2508409lX, C07WH {
    public static final C2559209tj Companion = new Object() { // from class: X.09tj
    };
    public static final InterfaceC21248117ym<PositionItem> META;
    public static final InterfaceC21252217zR meta_enable;
    public static final InterfaceC21252217zR meta_is_enlarged;
    public static final InterfaceC21252217zR meta_locked;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_used;
    public static final InterfaceC21252217zR meta_user_id;

    @SerializedName("open_id")
    public final String _openId;

    @SerializedName("user_id")
    public final long _userId;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("is_enlarged")
    public boolean isEnlarged;

    @SerializedName("locked")
    public boolean locked;

    @SerializedName("used")
    public boolean used;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PositionItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IPositionItem
    public boolean getEnable() {
        return ((Boolean) getDataNode().get(meta_enable, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IPositionItem
    public boolean getLocked() {
        return ((Boolean) getDataNode().get(meta_locked, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IPositionItem
    public boolean getUsed() {
        return ((Boolean) getDataNode().get(meta_used, Boolean.FALSE)).booleanValue();
    }

    public final String get_openId() {
        return (String) getDataNode().get(meta_open_id, "");
    }

    public final long get_userId() {
        return ((Long) getDataNode().get(meta_user_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IPositionItem
    public boolean isEnlarged() {
        return ((Boolean) getDataNode().get(meta_is_enlarged, Boolean.FALSE)).booleanValue();
    }

    public void setEnable(boolean z) {
        getDataNode().set(meta_enable, Boolean.valueOf(z));
    }

    public void setEnlarged(boolean z) {
        getDataNode().set(meta_is_enlarged, Boolean.valueOf(z));
    }

    public void setLocked(boolean z) {
        getDataNode().set(meta_locked, Boolean.valueOf(z));
    }

    public void setUsed(boolean z) {
        getDataNode().set(meta_used, Boolean.valueOf(z));
    }

    public PositionItem() {
        super(IPositionItem.class);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IPositionItem
    public String getUserId() {
        return UserIdCompat.Companion.userId(Long.valueOf(get_userId()), get_openId());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09tj] */
    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("used", 1, c260360A2d, null);
        meta_used = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("locked", 2, c260360A2d, null);
        meta_locked = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("enable", 4, c260360A2d, null);
        meta_enable = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("is_enlarged", 5, c260360A2d, null);
        meta_is_enlarged = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("user_id", 3, C0A2Z.LIZJ, null);
        meta_user_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("open_id", 5000, C260390A2g.LIZJ, null);
        meta_open_id = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk6, c21247917yk3, c21247917yk, c21247917yk4, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PositionItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetPositionPanelResponse.PositionItem");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(PositionItem.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
