package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.api.NitaThreadMode;
import com.bytedance.nita.view.NitaViewFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aIF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933600aIF {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZIZ(Activity activity, int i, String nitaTag) {
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) Nita.INSTANCE.getNitaView(nitaTag), i, activity, false, 4, null);
    }

    public static void LIZ(final int i, final LayoutInflater inflater, final NitaSchdulerType schedulaerType, final String nitaTag) {
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(schedulaerType, "schedulaerType");
        Nita nita = Nita.INSTANCE;
        if (nita.hasNitaView(nitaTag)) {
            return;
        }
        nita.addNitaView(new AbsGlobalNitaView() { // from class: X.0aJ2
            @Override // com.bytedance.nita.api.INitaView
            public final int theme() {
                return 0;
            }

            @Override // com.bytedance.nita.api.INitaView
            public final NitaSchdulerType schdulerType() {
                return schedulaerType;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final NitaThreadMode threadMode() {
                return NitaThreadMode.MUTIPLE;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return nitaTag;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final NitaViewFactory viewFactory() {
                final LayoutInflater layoutInflater = inflater;
                return new NitaViewFactory() { // from class: X.0aJ3
                    @Override // com.bytedance.nita.view.NitaViewFactory
                    public final String name() {
                        String canonicalName = layoutInflater.getClass().getCanonicalName();
                        if (canonicalName == null) {
                            return "ErrorNitaViewFactory";
                        }
                        return canonicalName;
                    }

                    @Override // com.bytedance.nita.view.NitaViewFactory
                    public final View inflate(Context context, ViewGroup parent, int i2) throws Throwable {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater.cloneInContext(context), i2, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    }
                };
            }

            @Override // com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                return new int[]{i};
            }
        });
    }
}
