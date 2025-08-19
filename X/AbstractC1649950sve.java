package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.0sve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1649950sve {
    public final String toString() {
        if (this instanceof C1643980sm1) {
            return "TouchDown";
        }
        if (this instanceof C1647800ssB) {
            return "OpenRecharge";
        }
        if (this instanceof C1647790ssA) {
            return "CreatePanel";
        }
        if (this instanceof C1650030svm) {
            return "ClosePanel";
        }
        if (this instanceof C1643830slm) {
            return "EnterRoom";
        }
        if (this instanceof C1649980svh) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DefaultSelect{");
            sb.append(((C1649980svh) this).LIZ);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
        if (this instanceof C1649940svd) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ScrollList{firstDragging=");
            C1649940svd c1649940svd = (C1649940svd) this;
            sb2.append(c1649940svd.LIZ);
            sb2.append(", tab=");
            sb2.append(c1649940svd.LIZIZ);
            sb2.append(", range=");
            sb2.append(c1649940svd.LIZJ);
            sb2.append('}');
            return StringBuilderCache.release(sb2);
        }
        if (this instanceof C1649990svi) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ChangeTab{");
            sb3.append(((C1649990svi) this).LIZ);
            sb3.append('}');
            return StringBuilderCache.release(sb3);
        }
        if (this instanceof C1649960svf) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("ClickIcon{");
            C1649960svf c1649960svf = (C1649960svf) this;
            sb4.append(c1649960svf.LIZIZ);
            sb4.append('-');
            sb4.append(c1649960svf.LIZ);
            sb4.append('}');
            return StringBuilderCache.release(sb4);
        }
        throw new NoWhenBranchMatchedException();
    }
}
