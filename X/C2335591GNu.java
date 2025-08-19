package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.component.svg.UISvg;
import com.lynx.tasm.base.LLog;

/* renamed from: X.1GNu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2335591GNu implements InterfaceC1904820zYj {
    public final /* synthetic */ UISvg LIZ;

    public C2335591GNu(UISvg uISvg) {
        this.LIZ = uISvg;
    }

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestSrc error! the src is ");
        sb.append(this.LIZ.mSrc);
        sb.append(" error message is");
        sb.append(str);
        LLog.e("lynx_UISvg", StringBuilderCache.release(sb));
    }
}
