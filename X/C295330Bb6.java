package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bb6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295330Bb6 implements InterfaceC295390BbC<C295430BbG, User> {
    public static WeakReference<User> LIZIZ;
    public static final C295330Bb6 LIZ = new C295330Bb6();
    public static final C295430BbG LIZJ = C295430BbG.LIZ;

    @Override // X.InterfaceC295390BbC
    public final AbstractC295400BbD LIZIZ() {
        return LIZJ;
    }

    public final boolean LIZLLL() {
        FollowInfo followInfo;
        Long lValueOf;
        WeakReference<User> weakReference = LIZIZ;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            weakReference = null;
        }
        User user = weakReference.get();
        if (user == null || (followInfo = user.getFollowInfo()) == null || (lValueOf = Long.valueOf(followInfo.followStatus)) == null) {
            return false;
        }
        if (lValueOf.longValue() != 2 && lValueOf.longValue() != 3) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC295390BbC
    public final void LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        WeakReference<User> weakReference = LIZIZ;
        Long lValueOf = null;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            weakReference = null;
        }
        User user = weakReference.get();
        if (user == null) {
            return;
        }
        FollowInfo followInfo = user.getFollowInfo();
        if (followInfo != null) {
            lValueOf = Long.valueOf(followInfo.followStatus);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2ax_res_0x7f0ab82e);
        textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0623a8));
        textView.setPadding((int) C1621630sBy.LIZIZ(6.0f), 0, (int) C1621630sBy.LIZIZ(6.0f), 0);
        if (lValueOf != null) {
            if (lValueOf.longValue() == 2) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b1ca));
            } else {
                if (lValueOf.longValue() != 3) {
                    return;
                }
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b1c8));
            }
        }
    }

    @Override // X.InterfaceC295390BbC
    public final View LIZ(Context context, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d37fe, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
