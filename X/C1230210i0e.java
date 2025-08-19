package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hubble.feed.ab.MiddlePageCardBackgroundColorExp;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230210i0e extends AbstractC2204171B8i {
    public static final Map<String, Integer> a = new LinkedHashMap();

    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        String aid;
        int iIntValue;
        super.onCardClick();
        getPageContext().M70(new C1230220i0f(getCardContext().LJFF()), IDispatcher.EventType.NONE);
        FragmentActivity activity = getPageContext().getFragment().getActivity();
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        c788130Up6.getClass();
        InterfaceC1163310gGk interfaceC1163310gGk = (InterfaceC1163310gGk) C788130Up6.LJFF(InterfaceC1163310gGk.class, activity);
        if (interfaceC1163310gGk != null) {
            interfaceC1163310gGk.E60("middle_c2_feed");
        }
        Aweme aweme = getCardContext().l;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            Map<String, Integer> map = a;
            Integer num = (Integer) ((LinkedHashMap) map).get(aid);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            map.put(aid, Integer.valueOf(iIntValue + 1));
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (TiktokSkinHelper.isNightMode() && ((Boolean) MiddlePageCardBackgroundColorExp.LIZ.getValue()).booleanValue()) {
            View rootView = getRootView();
            Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cv9);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f084741);
            super.onCardViewCreated(itemView);
        }
    }
}
