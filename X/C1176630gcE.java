package X;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.widget.EdgeTransparentView;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0gcE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176630gcE extends AbstractC1178090gea implements Observer<C899580ZAr> {
    public View b;
    public TextView c;
    public C1163530gH6 d;
    public View e;
    public ImageView f;
    public EdgeTransparentView g;
    public ViewStub h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1176630gcE(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String str;
        C899580ZAr c899580ZAr = (C899580ZAr) obj;
        TextView textView = this.c;
        if (textView != null) {
            if (c899580ZAr != null) {
                str = c899580ZAr.LIZ;
            } else {
                str = null;
            }
            textView.setText(str);
        }
    }

    @Override // X.InterfaceC1176720gcN
    public final void onCreate(Bundle bundle) {
        JSONObject jSONObject;
        Integer intOrNull;
        ImageView imageView;
        SearchPartShowResultActivity searchPartShowResultActivity;
        ViewStub viewStub = (ViewStub) this.a.findViewById(R.id.xdo);
        this.h = viewStub;
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d319d);
        }
        ViewStub viewStub2 = this.h;
        if (viewStub2 != null) {
            viewStub2.inflate();
        }
        this.b = this.a.findViewById(R.id.xek);
        this.a.findViewById(R.id.xdp);
        this.f = (ImageView) this.a.findViewById(R.id.xeq);
        this.c = (TextView) this.a.findViewById(R.id.xen);
        this.e = this.a.findViewById(R.id.xep);
        this.g = (EdgeTransparentView) this.a.findViewById(R.id.xel);
        FragmentActivity fragmentActivity = this.a;
        String str = null;
        if ((fragmentActivity instanceof SearchPartShowResultActivity) && (searchPartShowResultActivity = (SearchPartShowResultActivity) fragmentActivity) != null) {
            jSONObject = searchPartShowResultActivity.S;
        } else {
            jSONObject = null;
        }
        if (C1178020geT.LIZJ(jSONObject) && (imageView = (ImageView) this.a.findViewById(R.id.xes)) != null) {
            imageView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3315));
        }
        int i = 1;
        if (jSONObject != null) {
            try {
                String string = JSONObjectProtectorUtils.getString(jSONObject, "life_half_container_show_top_indicator");
                if (string != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string)) != null) {
                    if (intOrNull.intValue() == 0) {
                        ImageView imageView2 = (ImageView) this.a.findViewById(R.id.xdq);
                        if (imageView2 != null) {
                            imageView2.setVisibility(8);
                        }
                        ViewStub viewStub3 = this.h;
                        if (viewStub3 != null) {
                            C864730XpM.LJIIJ((int) C938603ev.LIZ(12), viewStub3);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.abs1.sea23", "neehitopind1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        SearchKeywordViewModel searchKeywordViewModel = (SearchKeywordViewModel) ViewModelProviders.of(this.a).get(SearchKeywordViewModel.class);
        TextView textView = this.c;
        if (textView != null) {
            C899580ZAr value = searchKeywordViewModel.Yk1().getValue();
            if (value != null) {
                str = value.LIZ;
            }
            textView.setText(str);
        }
        searchKeywordViewModel.Yk1().observe(this.a, this);
        this.d = C880720Ya3.LIZ(this.a);
        View view = this.e;
        if (view != null) {
            C0YN2.LJIIJ(view, 10, true, true, true, true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3316));
        }
        if (C0Z8X.LIZ(this.a)) {
            i = 2;
        }
        ImageView imageView3 = this.f;
        if (imageView3 != null) {
            FragmentActivity fragmentActivity2 = this.a;
            int iIntValue = R.color.TextSecondary;
            Integer numLJI = C1170870gSw.LJI(fragmentActivity2, i, R.color.TextSecondary);
            if (numLJI != null) {
                iIntValue = numLJI.intValue();
            }
            C1009703qO.LIZ(R.drawable.__res_0x7f082d8c, iIntValue, imageView3);
        }
        EdgeTransparentView edgeTransparentView = this.g;
        if (edgeTransparentView != null) {
            edgeTransparentView.d = edgeTransparentView.c;
            edgeTransparentView.invalidate();
        }
    }
}
