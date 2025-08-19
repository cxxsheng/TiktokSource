package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.nita.view.NitaViewFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1300930jqi implements NitaViewFactory {
    public static final C1300930jqi LIZ = new C1300930jqi();

    @Override // com.bytedance.nita.view.NitaViewFactory
    public final String name() {
        return "NitaDefaultFactory";
    }

    @Override // com.bytedance.nita.view.NitaViewFactory
    public final View inflate(Context context, ViewGroup viewGroup, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflater.inflate(resId, parent, false)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
