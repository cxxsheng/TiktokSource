package X;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.redpacket.activity.RedPacketActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18er, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21379418er {
    public final FragmentActivity LIZ;
    public final ViewGroup LIZIZ;

    public abstract RedPacketActivity.PanelType LIZ();

    public AbstractC21379418er(ViewGroup container, FragmentActivity ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = ctx;
        this.LIZIZ = container;
    }
}
