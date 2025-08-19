package X;

import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "小程序小游戏融合底座上不再通过 slardar 消费性能相关的数据")
/* renamed from: X.0JGJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JGJ {
    public final IAppInfo LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MonitorCategory:%s", this.LIZ);
    }

    public C0JGJ(GameAppInfo appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        this.LIZ = appInfo;
        this.LIZIZ = "";
        this.LIZJ = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0JGJ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0JGJ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
