package X;

import Y.ACListenerS6S2200000_4;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.VSStruct;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaComponentKey;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.VsDescriptionLayout;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19287010Qv extends C10TV {
    public final String d = "PandaVsDescription";
    public View e;
    public VsDescriptionLayout f;
    public TextView g;

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.e;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        LJJLJ(null);
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LJJLJ(user);
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LJJLJ(user);
    }

    public final void LJJLJ(User user) {
        VSStruct vsPersonal;
        String str;
        if (this.g != null && this.f != null) {
            String str2 = null;
            if (user != null) {
                vsPersonal = user.getVsPersonal();
            } else {
                vsPersonal = null;
            }
            if (vsPersonal == null) {
                VsDescriptionLayout vsDescriptionLayout = this.f;
                if (vsDescriptionLayout != null) {
                    vsDescriptionLayout.setVisibility(8);
                }
                TextView textView = this.g;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                View view = this.e;
                if (view != null) {
                    ViewExtensionsKt.makeGone(view);
                    return;
                }
                return;
            }
            List<String> profileDisabledComponents = user.getProfileDisabledComponents();
            if (profileDisabledComponents != null && profileDisabledComponents.contains(PandaComponentKey.signature_vs.getValue())) {
                return;
            }
            View view2 = this.e;
            if (view2 != null) {
                ViewExtensionsKt.LJIIIIZZ(view2);
            }
            if (!TextUtils.isEmpty(vsPersonal.notice)) {
                TextView textView2 = this.g;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                TextView textView3 = this.g;
                if (textView3 != null) {
                    textView3.setText(vsPersonal.notice);
                }
            } else {
                TextView textView4 = this.g;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
            }
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            if (c19348710g6LJJJJLL != null) {
                str2 = c19348710g6LJJJJLL.LJI;
            }
            if (!TextUtils.isEmpty(vsPersonal.desc)) {
                VsDescriptionLayout vsDescriptionLayout2 = this.f;
                if (vsDescriptionLayout2 != null) {
                    vsDescriptionLayout2.setVisibility(0);
                }
                String string = vsPersonal.show_info_schema;
                String uid = user.getUid();
                if (string != null && string.length() != 0 && uid != null && uid.length() != 0) {
                    C029F c029fLIZ = C029G.LIZ(string);
                    c029fLIZ.LIZ("uid", uid);
                    if (str2 == null) {
                        str = "";
                    } else {
                        str = str2;
                    }
                    c029fLIZ.LIZ("previous_page", str);
                    string = c029fLIZ.LIZIZ().toString();
                }
                VsDescriptionLayout vsDescriptionLayout3 = this.f;
                if (vsDescriptionLayout3 != null) {
                    vsDescriptionLayout3.D1(vsPersonal.desc, TextUtils.isEmpty(string));
                }
                VsDescriptionLayout vsDescriptionLayout4 = this.f;
                if (vsDescriptionLayout4 != null) {
                    vsDescriptionLayout4.setExpendClickListener(new ACListenerS6S2200000_4(this, string, str2, user, 2));
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("is_vs", 1);
                eventMapBuilderNewBuilder.appendParam("type_name", "vs");
                eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJL());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_special_signature_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaVsDescription", "com.ss.android.ugc.aweme.profile.panda.PandaVsDescription", "displayVsProfile", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
                return;
            }
            VsDescriptionLayout vsDescriptionLayout5 = this.f;
            if (vsDescriptionLayout5 != null) {
                vsDescriptionLayout5.setVisibility(8);
            }
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup != null && (viewGroup instanceof LinearLayout)) {
            View viewLJII = PandaViewUtils.LJII(activity, R.layout.__res_0x7f0d2b58, LJJJLIIL());
            this.e = viewLJII;
            viewGroup.addView(viewLJII);
            this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3p5_res_0x7f0ac0e6);
            this.f = (VsDescriptionLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3p4_res_0x7f0ac0e5);
            TextView textView = this.g;
            if (textView != null) {
                LayoutParamExtensionsKt.setLayoutMarginLeft(textView, PandaViewUtils.LJIIL(16.0f));
            }
            TextView textView2 = this.g;
            if (textView2 != null) {
                LayoutParamExtensionsKt.LJFF(textView2, PandaViewUtils.LJIIL(16.0f));
            }
            VsDescriptionLayout vsDescriptionLayout = this.f;
            if (vsDescriptionLayout != null) {
                LayoutParamExtensionsKt.LJFF(vsDescriptionLayout, PandaViewUtils.LJIIL(16.0f));
            }
            VsDescriptionLayout vsDescriptionLayout2 = this.f;
            if (vsDescriptionLayout2 != null) {
                LayoutParamExtensionsKt.setLayoutMarginLeft(vsDescriptionLayout2, PandaViewUtils.LJIIL(16.0f));
            }
            return this.e;
        }
        "rootView is Illegal".toString();
        throw new IllegalArgumentException("rootView is Illegal");
    }
}
