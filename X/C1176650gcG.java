package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS63S0100000_26;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.widget.EdgeTransparentView;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.listener.SearchAmbientListenerHelper;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gcG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176650gcG extends AbstractC1178090gea implements Observer<C899580ZAr>, C0IUX {
    public View b;
    public SearchPartShowLayout c;
    public TextView d;
    public C1163530gH6 e;
    public View f;
    public ImageView g;
    public TextView h;
    public ImageView i;
    public View j;
    public EdgeTransparentView k;
    public final C1176680gcJ l;

    @Override // X.C0IUX
    public final void LIZ() {
        int i = ScrollHeadBgHelper.N;
        PropertyManager propertyManager = C893100Yu1.LIZ(this.a).h;
        if (propertyManager != null) {
            propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.l});
        }
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onDestroy() {
        int i = ScrollHeadBgHelper.N;
        SearchAmbientListenerHelper searchAmbientListenerHelper = C893100Yu1.LIZ(this.a).K;
        if (searchAmbientListenerHelper != null) {
            ((HashSet) searchAmbientListenerHelper.LIZ).remove(this);
        }
    }

    @Override // X.C0IUX
    public final void onReset() {
        int i = ScrollHeadBgHelper.N;
        PropertyManager propertyManager = C893100Yu1.LIZ(this.a).h;
        if (propertyManager != null) {
            propertyManager.fl1(this.l);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0gcJ] */
    public C1176650gcG(final FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.l = new PropertyHolder<Boolean>() { // from class: X.0gcJ
            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
            public final void LJIIIIZZ(Boolean bool) {
                boolean zLIZ;
                if (bool.booleanValue()) {
                    int i = ScrollHeadBgHelper.N;
                    if (C893100Yu1.LIZ(activity).G10()) {
                        if (!C0Z8X.LIZ(activity)) {
                            zLIZ = true;
                        } else {
                            zLIZ = false;
                        }
                    } else {
                        zLIZ = C0Z8X.LIZ(activity);
                    }
                    this.LIZLLL(C893100Yu1.LIZ(activity).j, zLIZ);
                    return;
                }
                this.LIZLLL(null, C0Z8X.LIZ(activity));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(Boolean.FALSE, Boolean.TRUE, null);
            }
        };
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String str;
        C899580ZAr c899580ZAr = (C899580ZAr) obj;
        TextView textView = this.d;
        if (textView != null) {
            if (c899580ZAr != null) {
                str = c899580ZAr.LIZ;
            } else {
                str = null;
            }
            textView.setText(str);
        }
    }

    public final void LJ(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        ImageView imageView = this.g;
        if (imageView != null) {
            FragmentActivity fragmentActivity = this.a;
            int iIntValue = R.color.TextSecondary;
            Integer numLJI = C1170870gSw.LJI(fragmentActivity, i, R.color.TextSecondary);
            if (numLJI != null) {
                iIntValue = numLJI.intValue();
            }
            C1009703qO.LIZ(R.drawable.__res_0x7f082d8c, iIntValue, imageView);
        }
    }

    @Override // X.InterfaceC1176720gcN
    public final void onCreate(Bundle bundle) {
        String str;
        ViewStub viewStub = (ViewStub) this.a.findViewById(R.id.xdo);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d319e);
        viewStub.inflate();
        this.b = this.a.findViewById(R.id.xek);
        this.c = (SearchPartShowLayout) this.a.findViewById(R.id.xdp);
        this.g = (ImageView) this.a.findViewById(R.id.xeq);
        this.d = (TextView) this.a.findViewById(R.id.xen);
        this.f = this.a.findViewById(R.id.xep);
        this.h = (TextView) this.a.findViewById(R.id.xer);
        this.i = (ImageView) this.a.findViewById(R.id.xej);
        this.j = this.a.findViewById(R.id.xem);
        this.k = (EdgeTransparentView) this.a.findViewById(R.id.xel);
        SearchKeywordViewModel searchKeywordViewModel = (SearchKeywordViewModel) ViewModelProviders.of(this.a).get(SearchKeywordViewModel.class);
        TextView textView = this.d;
        if (textView != null) {
            C899580ZAr value = searchKeywordViewModel.Yk1().getValue();
            if (value != null) {
                str = value.LIZ;
            } else {
                str = null;
            }
            textView.setText(str);
        }
        searchKeywordViewModel.Yk1().observe(this.a, this);
        this.e = C880720Ya3.LIZ(this.a);
        View view = this.f;
        if (view != null) {
            C0YN2.LJIIJ(view, 10, true, true, true, true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS63S0100000_26(this, 27));
        }
        TextView textView2 = this.h;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS63S0100000_26(this, 28));
        }
        ImageView imageView = this.i;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3317));
        }
        int i = ScrollHeadBgHelper.N;
        SearchAmbientListenerHelper searchAmbientListenerHelper = C893100Yu1.LIZ(this.a).K;
        if (searchAmbientListenerHelper != null) {
            ((HashSet) searchAmbientListenerHelper.LIZ).add(this);
        }
        LJ(C0Z8X.LIZ(this.a));
        EdgeTransparentView edgeTransparentView = this.k;
        if (edgeTransparentView != null) {
            edgeTransparentView.d = edgeTransparentView.c;
            edgeTransparentView.invalidate();
        }
    }

    public final void LIZLLL(SearchBackgroundConfig searchBackgroundConfig, boolean z) {
        int i;
        Integer numLJI;
        C1175360gaB.LIZ(this.b, searchBackgroundConfig);
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        View view = this.f;
        if (view != null) {
            C1165510gKI.LIZ(i, R.color.BGInput, view);
        }
        LJ(z);
        TextView textView = this.d;
        if (textView != null) {
            C1165510gKI.LIZIZ(textView, i, R.color.TextPrimary);
        }
        View view2 = this.j;
        if (view2 != null) {
            C1165510gKI.LIZ(i, R.color.__res_0x7f0600f2, view2);
        }
        TextView textView2 = this.h;
        if (textView2 != null) {
            C1165510gKI.LIZIZ(textView2, i, R.color.TextPrimary);
        }
        ImageView imageView = this.i;
        if (imageView != null && (numLJI = C1170870gSw.LJI(imageView.getContext(), i, R.drawable.__res_0x7f0826ad)) != null) {
            imageView.setImageResource(numLJI.intValue());
        }
    }
}
