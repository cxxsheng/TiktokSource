package X;

import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711930uXc extends C1711920uXb {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1711930uXc(final String cid) {
        new IMMobEvent(cid) { // from class: X.0uXb
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("chat_setting_show", "", null);
                Intrinsics.checkNotNullParameter(cid, "cid");
                LJ(new C1711890uXY(cid));
            }
        };
        Intrinsics.checkNotNullParameter(cid, "cid");
    }
}
