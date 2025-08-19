package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.162C, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C162C {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(DmtStatusView dmtStatusView, final PoiViewModel poiViewModel) {
        if (dmtStatusView != null && poiViewModel != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            builderCreateDefaultBuilder.setEmptyView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(dmtStatusView.getContext()), R.layout.__res_0x7f0d1bd0, null, false));
            Context context = dmtStatusView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1bd0, null, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            textView.setText(R.string.__res_0x7f11440e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new DebounceOnClickListener() { // from class: X.162O
                {
                    super(500L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    PoiViewModel poiViewModel2 = poiViewModel;
                    poiViewModel2.getClass();
                    IMLog.LIZIZ("im_share_location", "try load more");
                    AnonymousClass1622 anonymousClass1622 = poiViewModel2.b;
                    if (anonymousClass1622 != null) {
                        Integer value = poiViewModel2.f.getValue();
                        if (value != null && value.intValue() == 5) {
                            poiViewModel2.f.setValue(2);
                            PoiViewModel.Zk1(anonymousClass1622, new ALambdaS873S0100000_42(poiViewModel2, 335), new ALambdaS873S0100000_42(poiViewModel2, 336));
                        } else {
                            poiViewModel2.fl1(anonymousClass1622);
                        }
                    }
                }
            });
            builderCreateDefaultBuilder.setErrorView(textView);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
    }
}
