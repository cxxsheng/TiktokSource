package com.bytedance.android.live.revenue.model.extension;

import X.C07WH;
import X.C0AUR;
import X.C21248617yr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainRoomDef_IOfficialChannelInfoExtExtensionImpl extends ModelExtensionBase<IOfficialChannelInfo, IMainRoomDef$IOfficialChannelInfoExt> implements IMainRoomDef$IOfficialChannelInfoExt, C07WH {
    public final String backupRoomIdStr;
    public final int currentShowId;
    public final boolean enableHost;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainRoomDef_IOfficialChannelInfoExtExtensionImpl(IOfficialChannelInfo flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public final long getBackupRoomId() {
        return getFlexInstance().getBackupRoomId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public final String getChannelIntroduction() {
        return getFlexInstance().getChannelIntroduction();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public final String getChannelName() {
        return getFlexInstance().getChannelName();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public final IBaseUser getChannelUser() {
        return getFlexInstance().getChannelUser();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public final Map<Long, Long> getDelayEnterTime() {
        return getFlexInstance().getDelayEnterTime();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public final long getEndTimeStamp() {
        return getFlexInstance().getEndTimeStamp();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public final long getForbiddenBeforeEnd() {
        return getFlexInstance().getForbiddenBeforeEnd();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public final List<Long> getHostAwemeUids() {
        return getFlexInstance().getHostAwemeUids();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public final List<String> getHostOpenIds() {
        return getFlexInstance().getHostOpenIds();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public final IBaseUser getLivingUser() {
        return getFlexInstance().getLivingUser();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public final long getMaxEnterTime() {
        return getFlexInstance().getMaxEnterTime();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public final long getMaxNextTime() {
        return getFlexInstance().getMaxNextTime();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public final boolean isCanAcceptGift() {
        return getFlexInstance().isCanAcceptGift();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public final boolean isHasHostPermission() {
        return getFlexInstance().isHasHostPermission();
    }

    public IMainRoomDef_IOfficialChannelInfoExtExtensionImpl() {
        this((IOfficialChannelInfo) ((FlexModel) C21248617yr.LIZLLL(IOfficialChannelInfo.class)));
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoomDef$IOfficialChannelInfoExt
    public String getBackupRoomIdStr() {
        FlexDataNode dataNode = getDataNode();
        IMainRoomDef$IOfficialChannelInfoExt.Companion.getClass();
        return (String) dataNode.get(C0AUR.LIZJ, "");
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoomDef$IOfficialChannelInfoExt
    public int getCurrentShowId() {
        FlexDataNode dataNode = getDataNode();
        IMainRoomDef$IOfficialChannelInfoExt.Companion.getClass();
        return ((Integer) dataNode.get(C0AUR.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoomDef$IOfficialChannelInfoExt
    public boolean getEnableHost() {
        FlexDataNode dataNode = getDataNode();
        IMainRoomDef$IOfficialChannelInfoExt.Companion.getClass();
        return ((Boolean) dataNode.get(C0AUR.LIZLLL, Boolean.FALSE)).booleanValue();
    }
}
