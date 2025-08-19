package X;

import android.content.Context;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LZN, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LZN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, C0LT3 repository, C0LVD params) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C399130Fe8.LIZ()) {
            C556850Llw.LIZ("openSharedAlbumFlow open failed switch is false", null);
            C1745020vOz.LJII(ApplicationUtil.INSTANCE.getApplication(), R.string.__res_0x7f114070, 0, 12);
        } else {
            if (context == null) {
                C556850Llw.LIZ("openSharedAlbumFlow failed context is null", null);
                return;
            }
            String str = params.LIZIZ;
            if (str != null && str.length() != 0) {
                PlatformAbility.LIZIZ.getCommonFeed().LJIIJJI(context, new C0LT2(repository), params);
            } else {
                C556850Llw.LIZ("openSharedAlbumFlow failed conversationId is null", null);
            }
        }
    }
}
