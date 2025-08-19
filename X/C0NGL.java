package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.utils.ECOrderHomepageMallBackManager$runBackRefreshEnableTask$task$2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NGL, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NGL {
    public final String LIZ;
    public final PTYTaskData LIZIZ;
    public final PTYTaskConfig LIZJ;
    public final PTYTaskResultCallback LIZLLL;
    public final LifecycleOwner LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NGL)) {
            return false;
        }
        C0NGL c0ngl = (C0NGL) obj;
        return Intrinsics.areEqual(this.LIZ, c0ngl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ngl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ngl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ngl.LIZLLL) && Intrinsics.areEqual(this.LJ, c0ngl.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        PTYTaskData pTYTaskData = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (pTYTaskData == null ? 0 : pTYTaskData.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        LifecycleOwner lifecycleOwner = this.LJ;
        return iHashCode2 + (lifecycleOwner != null ? lifecycleOwner.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PitayaTaskModel(businessName=");
        sb.append(this.LIZ);
        sb.append(", input=");
        sb.append(this.LIZIZ);
        sb.append(", taskConfig=");
        sb.append(this.LIZJ);
        sb.append(", resultCallback=");
        sb.append(this.LIZLLL);
        sb.append(", lifecycleOwner=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0NGL(PTYTaskData pTYTaskData, ECOrderHomepageMallBackManager$runBackRefreshEnableTask$task$2 resultCallback, LifecycleOwner lifecycleOwner) {
        PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(false, null, -1.0f);
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        this.LIZ = "ecom_top_tab_mall_action_record";
        this.LIZIZ = pTYTaskData;
        this.LIZJ = pTYTaskConfig;
        this.LIZLLL = resultCallback;
        this.LJ = lifecycleOwner;
    }
}
