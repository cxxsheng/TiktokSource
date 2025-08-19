package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.0sBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1621620sBx extends InterfaceC21248317yo<InterfaceC1621620sBx> {
    public static final C0ATM LLJILJILJ = C0ATM.LIZ;

    long getCleanGapIntervalSecond();

    boolean getEnable();

    int getEnterRoomWaitPushDurationSecond();

    long getExpireDurationSecond();

    int getMaxLoadingDurationSecond();

    int getMaxPushHintCount();

    int getMaxRoomMemberCount();

    int getMinAppStorageUsagePercentage();

    int getMinAssetCacheSize();
}
