package X;

import com.bytedance.android.livesdk.chatroom.model.interact.RoomLinkMicAnchorSettings;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.wrds.MultiPreviewSyncDataType;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0PZH, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PZH extends C1580640r7r {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final C1597380rYr c = new C1597380rYr(Zk1(IRoomLinkMicSyncData.class, MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA.getSyncKey()));
    public final C1597380rYr d = new C1597380rYr(Zk1(RoomLinkMicAnchorSettings.class, MultiPreviewSyncDataType.ROOM_LINK_MIC_ANCHOR_SETTINGS_SYNC_DATA.getSyncKey()));

    public final WRDSSettingItem<IRoomLinkMicSyncData> al1() {
        return (WRDSSettingItem) this.c.LIZ(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0PZH.class, "talkRoomListUserInfoPb", "getTalkRoomListUserInfoPb()Lcom/bytedance/android/livesdk/interactivity/service/wrds/WRDSSettingItem;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0PZH.class, "talkRoomSettingPb", "getTalkRoomSettingPb()Lcom/bytedance/android/livesdk/interactivity/service/wrds/WRDSSettingItem;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }
}
