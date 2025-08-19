package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21248617yr;
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CustomData {
    public final long lockStatus;
    public final SubscribeGiftPackInfo subscribeGiftPackInfo;

    private Object[] getObjects() {
        return new Object[]{this.subscribeGiftPackInfo, Long.valueOf(this.lockStatus)};
    }

    public final CustomData copy(SubscribeGiftPackInfo subscribeGiftPackInfo, long j) {
        Intrinsics.checkNotNullParameter(subscribeGiftPackInfo, "subscribeGiftPackInfo");
        return new CustomData(subscribeGiftPackInfo, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CustomData) {
            return CheckNpe.checkEqual(((CustomData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CustomData:%s,%s", getObjects());
    }

    public final long getLockStatus() {
        return this.lockStatus;
    }

    public final SubscribeGiftPackInfo getSubscribeGiftPackInfo() {
        return this.subscribeGiftPackInfo;
    }

    public CustomData() {
        this((SubscribeGiftPackInfo) ((FlexModel) C21248617yr.LIZLLL(SubscribeGiftPackInfo.class)), GiftPreviewInfo.UNLOCKED);
    }

    public CustomData(SubscribeGiftPackInfo subscribeGiftPackInfo, long j) {
        Intrinsics.checkNotNullParameter(subscribeGiftPackInfo, "subscribeGiftPackInfo");
        this.subscribeGiftPackInfo = subscribeGiftPackInfo;
        this.lockStatus = j;
    }
}
