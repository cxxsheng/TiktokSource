package X;

import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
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
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.listener.SearchAmbientListenerHelper;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gcF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176640gcF extends AbstractC1178090gea implements Observer<C899580ZAr>, C0IUX {
    public static final /* synthetic */ int h = 0;
    public View b;
    public ImageView c;
    public TextView d;
    public TextView e;
    public ImageView f;
    public final C1176670gcI g;

    @Override // X.C0IUX
    public final void LIZ() {
        int i = ScrollHeadBgHelper.N;
        PropertyManager propertyManager = C893100Yu1.LIZ(this.a).h;
        if (propertyManager != null) {
            propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.g});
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
            propertyManager.fl1(this.g);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0gcI] */
    public C1176640gcF(final FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.g = new PropertyHolder<Boolean>() { // from class: X.0gcI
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

    public final void LJ(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        ImageView imageView = this.c;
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

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String str;
        C899580ZAr c899580ZAr = (C899580ZAr) obj;
        TextView textView = this.d;
        if (textView != null) {
            Resources resources = this.a.getResources();
            Object[] objArr = new Object[1];
            if (c899580ZAr != null) {
                str = c899580ZAr.LIZ;
            } else {
                str = null;
            }
            objArr[0] = str;
            textView.setText(resources.getString(R.string.__res_0x7f117967, objArr));
        }
    }

    @Override // X.InterfaceC1176720gcN
    public final void onCreate(Bundle bundle) {
        String str;
        ViewStub viewStub = (ViewStub) this.a.findViewById(R.id.xdo);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d319c);
        viewStub.inflate();
        this.b = this.a.findViewById(R.id.xek);
        this.c = (ImageView) this.a.findViewById(R.id.xeq);
        this.d = (TextView) this.a.findViewById(R.id.xen);
        this.e = (TextView) this.a.findViewById(R.id.xeo);
        this.f = (ImageView) this.a.findViewById(R.id.xej);
        SearchKeywordViewModel searchKeywordViewModel = (SearchKeywordViewModel) ViewModelProviders.of(this.a).get(SearchKeywordViewModel.class);
        TextView textView = this.d;
        if (textView != null) {
            Resources resources = this.a.getResources();
            Object[] objArr = new Object[1];
            C899580ZAr value = searchKeywordViewModel.Yk1().getValue();
            if (value != null) {
                str = value.LIZ;
            } else {
                str = null;
            }
            objArr[0] = str;
            textView.setText(resources.getString(R.string.__res_0x7f117967, objArr));
        }
        searchKeywordViewModel.Yk1().observe(this.a, this);
        ImageView imageView = this.f;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3314));
        }
        int i = ScrollHeadBgHelper.N;
        SearchAmbientListenerHelper searchAmbientListenerHelper = C893100Yu1.LIZ(this.a).K;
        if (searchAmbientListenerHelper != null) {
            ((HashSet) searchAmbientListenerHelper.LIZ).add(this);
        }
        LJ(C0Z8X.LIZ(this.a));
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
        LJ(z);
        TextView textView = this.d;
        if (textView != null) {
            C1165510gKI.LIZIZ(textView, i, R.color.TextSecondary);
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            C1165510gKI.LIZIZ(textView2, i, R.color.TextSecondary);
        }
        ImageView imageView = this.f;
        if (imageView != null && (numLJI = C1170870gSw.LJI(imageView.getContext(), i, R.drawable.__res_0x7f0826ad)) != null) {
            imageView.setImageResource(numLJI.intValue());
        }
    }
}
