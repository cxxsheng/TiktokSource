package X;

import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.151M, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C151M {
    public final ILuckyDogCommonSettingsService.Channel LIZ;
    public final List<String> LIZIZ;
    public final InterfaceC463101kQ LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C151M) {
            return CheckNpe.checkEqual(((C151M) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SettingsByKeyData:%s,%s,%s", LIZ());
    }

    public C151M(ILuckyDogCommonSettingsService.Channel channel, List<String> list, InterfaceC463101kQ interfaceC463101kQ) {
        this.LIZ = channel;
        this.LIZIZ = list;
        this.LIZJ = interfaceC463101kQ;
    }
}
