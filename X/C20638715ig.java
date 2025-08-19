package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20638715ig extends AbstractC20638615if {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20638715ig(Context context) {
        super(TiktokSkinHelper.isNightMode(), false, 0.01f, 0.01f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
