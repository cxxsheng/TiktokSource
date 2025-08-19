package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultLauncher;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ExtentionsKt;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ls8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560690Ls8 {
    public static C560700Ls9 LIZ(ViewGroup parent, MediaChooseViewModel2 viewModel, String conversationId, ActivityResultLauncher launcher) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLJIJI = IMExtKt.LJIJI(context);
        if (ImAlbumRefactorExp.LIZIZ() && activityLJIJI != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = ExtentionsKt.LIZJ(activityLJIJI, R.layout.__res_0x7f0d1937, "Fast_Album_Item_Nita_View");
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuickChooseImageViewHolder preloadView ");
        sb.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C566920M5f.LIZ(StringBuilderCache.release(sb));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1937, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C560700Ls9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, viewModel, conversationId, launcher);
    }
}
