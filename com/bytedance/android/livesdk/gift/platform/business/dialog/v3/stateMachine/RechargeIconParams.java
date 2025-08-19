package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RechargeIconParams {
    public final int iconRes;
    public final IImageModel imageModel;
    public final int visibility;

    private Object[] getObjects() {
        return new Object[]{this.imageModel, Integer.valueOf(this.iconRes), Integer.valueOf(this.visibility)};
    }

    public final RechargeIconParams copy(IImageModel imageModel, int i, int i2) {
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        return new RechargeIconParams(imageModel, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RechargeIconParams) {
            return CheckNpe.checkEqual(((RechargeIconParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RechargeIconParams:%s,%s,%s", getObjects());
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final IImageModel getImageModel() {
        return this.imageModel;
    }

    public final int getVisibility() {
        return this.visibility;
    }

    public RechargeIconParams() {
        this((IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class)), 0, 8);
    }

    public RechargeIconParams(IImageModel imageModel, int i, int i2) {
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        this.imageModel = imageModel;
        this.iconRes = i;
        this.visibility = i2;
    }
}
