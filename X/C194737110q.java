package X;

import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.SocialLog;

/* renamed from: X.110q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194737110q {
    public static final C194737110q LIZ = new C194737110q();

    public final void LIZ(C2242301Cin c2242301Cin, DuxImageView duxImageView) {
        if (duxImageView == null) {
            return;
        }
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind call generalNotice?.showArrow = ");
        sb.append(Boolean.valueOf(c2242301Cin.LJJIII()));
        sb.append(", hashCode = ");
        sb.append(hashCode());
        sb.append(", content = ");
        sb.append(c2242301Cin.LJIIJ());
        socialLog.LIZLLL("NotificationRightArrowUtil", StringBuilderCache.release(sb));
        if (c2242301Cin.LJJIII()) {
            ViewExtensionsKt.LJIIIIZZ(duxImageView);
        } else {
            ViewExtensionsKt.makeGone(duxImageView);
        }
    }
}
