package X;

import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IBattleSelfData;
import com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16mY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20917516mY extends AbstractC20915216mB {
    public final IBattleSelfData LIZIZ;
    public final IBattleSelfSettingRate LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20917516mY(int i, PlayMode playMode, IBattleSelfData iBattleSelfData, IBattleSelfSettingRate iBattleSelfSettingRate) {
        super(playMode);
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        this.LIZIZ = iBattleSelfData;
        this.LIZJ = iBattleSelfSettingRate;
    }
}
