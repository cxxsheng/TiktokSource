package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdk.config.LIVE_SEPARATE_SUBSCRIBE_BADGE;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295320Bb5 implements InterfaceC295390BbC<C295440BbH, User> {
    public static final C295320Bb5 LIZ = new C295320Bb5();
    public static final C295440BbH LIZIZ = C295440BbH.LIZ;
    public static WeakReference<User> LIZJ;

    @Override // X.InterfaceC295390BbC
    public final AbstractC295400BbD LIZIZ() {
        return LIZIZ;
    }

    public final boolean LIZLLL() {
        List<ImageModel> list;
        Integer value = LIVE_SEPARATE_SUBSCRIBE_BADGE.INSTANCE.getValue();
        if (value != null && value.intValue() == 0) {
            return false;
        }
        WeakReference<User> weakReference = LIZJ;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            weakReference = null;
        }
        User user = weakReference.get();
        if (user == null || (list = user.badgeImageListV2) == null) {
            return false;
        }
        for (Object obj : list) {
            if (((ImageModel) obj).getImageType() == 59) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC295390BbC
    public final void LIZJ(View view) {
        List<ImageModel> list;
        Intrinsics.checkNotNullParameter(view, "view");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nmv);
        WeakReference<User> weakReference = LIZJ;
        ImageModel imageModel = null;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            weakReference = null;
        }
        User user = weakReference.get();
        if (user != null && (list = user.badgeImageListV2) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ImageModel) next).getImageType() == 59) {
                    imageModel = next;
                    break;
                }
            }
            imageModel = imageModel;
        }
        ImageUtil.LJ(imageView, imageModel, 0);
        imageView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(4581));
    }

    @Override // X.InterfaceC295390BbC
    public final View LIZ(Context context, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d37ff, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
