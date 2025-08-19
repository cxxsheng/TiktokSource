package X;

import android.widget.LinearLayout;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lpq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC559270Lpq {
    public final List<InterfaceC559400Lq3> LIZ = new ArrayList();

    public void LIZ(List<InterfaceC559400Lq3> validComponents) {
        Intrinsics.checkNotNullParameter(validComponents, "validComponents");
    }

    public void LIZIZ(Message message, LinearLayout rootLayout) {
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
    }

    public boolean LIZJ(Message message, Aweme aweme) {
        return false;
    }
}
