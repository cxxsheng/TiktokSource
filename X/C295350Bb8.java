package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserHonor;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bb8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295350Bb8 implements InterfaceC295390BbC<C295420BbF, User> {
    public static final C295350Bb8 LIZ = new C295350Bb8();
    public static final C295420BbF LIZIZ = C295420BbF.LIZ;
    public static WeakReference<User> LIZJ;

    @Override // X.InterfaceC295390BbC
    public final AbstractC295400BbD LIZIZ() {
        return LIZIZ;
    }

    public final boolean LIZLLL() {
        UserHonor userHonor;
        WeakReference<User> weakReference = LIZJ;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            weakReference = null;
        }
        User user = weakReference.get();
        if (user == null || (userHonor = user.getUserHonor()) == null || userHonor.getNewImIconWithLevel() == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC295390BbC
    public final void LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        WeakReference<User> weakReference = LIZJ;
        ImageModel newImIconWithLevel = null;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            weakReference = null;
        }
        User user = weakReference.get();
        if (user == null) {
            return;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m5l);
        imageView.setVisibility(0);
        UserHonor userHonor = user.getUserHonor();
        if (userHonor != null) {
            newImIconWithLevel = userHonor.getNewImIconWithLevel();
        }
        ImageUtil.LJ(imageView, newImIconWithLevel, 0);
    }

    @Override // X.InterfaceC295390BbC
    public final View LIZ(Context context, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d37fc, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
