package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.pendant.atom.impl.task.MultiImageTimeRule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0egh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102520egh implements InterfaceC1102540egj {
    public final /* synthetic */ MultiImageTimeRule LIZ;

    public C1102520egh(MultiImageTimeRule multiImageTimeRule) {
        this.LIZ = multiImageTimeRule;
    }

    @Override // X.InterfaceC1102540egj
    public final void LIZ(C1102960ehP c1102960ehP) {
        String str;
        String str2 = this.LIZ.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video change to: ");
        String str3 = null;
        if (c1102960ehP != null) {
            str = c1102960ehP.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        ALog.d(str2, StringBuilderCache.release(sb));
        ThreadUtils.LIZ(this.LIZ.LJI);
        if (c1102960ehP != null) {
            str3 = c1102960ehP.LIZIZ;
        }
        if (Intrinsics.areEqual(str3, "multiImage")) {
            String str4 = this.LIZ.LJFF;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("video change to image, post: ");
            sb2.append(this.LIZ.LIZLLL);
            ALog.d(str4, StringBuilderCache.release(sb2));
            MultiImageTimeRule multiImageTimeRule = this.LIZ;
            ThreadUtils.LIZJ(multiImageTimeRule.LIZLLL, multiImageTimeRule.LJI);
            return;
        }
        if (!Intrinsics.areEqual(this.LIZ.LIZ, Boolean.FALSE)) {
            return;
        }
        this.LIZ.LIZIZ(Boolean.TRUE);
    }
}
