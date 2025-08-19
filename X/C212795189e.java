package X;

import android.content.Context;
import com.bytedance.android.live.broadcast.dialog.AnnounceExpireDateSettingDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceExpireInfoDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.189e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212795189e extends AbstractC212786188v {
    public static final /* synthetic */ int k = 0;

    @Override // X.AbstractC212786188v
    public final void el1(C289320BFn action) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // X.AbstractC212786188v
    public final void dl1() {
        Context context = this.b;
        if (context != null) {
            C212796189f c212796189f = AnnounceExpireInfoDialog.Companion;
            int i = this.i;
            c212796189f.getClass();
            C212796189f.LIZ(context, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C212795189e(Context context, AnnounceExpireDateSettingDialog lifeOwner) {
        super(context, lifeOwner);
        Intrinsics.checkNotNullParameter(lifeOwner, "lifeOwner");
    }
}
