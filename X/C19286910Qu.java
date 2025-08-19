package X;

import Y.ACListenerS6S2200000_4;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.LongVideoStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaComponentKey;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.VsDescriptionLayout;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19286910Qu extends C10TV {
    public final String d = "PandaLongVideoDescription";
    public View e;
    public DmtTextView f;
    public VsDescriptionLayout g;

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
        LongVideoStruct longVideoStruct;
        if (this.f != null && this.g != null) {
            if (C19287110Qw.LIZJ(user, LJJJLIIL())) {
                VsDescriptionLayout vsDescriptionLayout = this.g;
                if (vsDescriptionLayout != null) {
                    ViewExtensionsKt.makeGone(vsDescriptionLayout);
                }
                DmtTextView dmtTextView = this.f;
                if (dmtTextView != null) {
                    ViewExtensionsKt.makeGone(dmtTextView);
                }
                View view = this.e;
                if (view != null) {
                    ViewExtensionsKt.makeGone(view);
                    return;
                }
                return;
            }
            String str = null;
            if (user != null && (longVideoStruct = user.getLongVideoStruct()) != null) {
                List<String> profileDisabledComponents = user.getProfileDisabledComponents();
                if (profileDisabledComponents != null && profileDisabledComponents.contains(PandaComponentKey.signature_lvideo.getValue())) {
                    return;
                }
                View view2 = this.e;
                if (view2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(view2);
                }
                if (!TextUtils.isEmpty(longVideoStruct.notice)) {
                    DmtTextView dmtTextView2 = this.f;
                    if (dmtTextView2 != null) {
                        ViewExtensionsKt.LJIIIIZZ(dmtTextView2);
                    }
                    DmtTextView dmtTextView3 = this.f;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setText(longVideoStruct.notice);
                    }
                } else {
                    DmtTextView dmtTextView4 = this.f;
                    if (dmtTextView4 != null) {
                        ViewExtensionsKt.makeGone(dmtTextView4);
                    }
                }
                C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
                if (c19348710g6LJJJJLL != null) {
                    str = c19348710g6LJJJJLL.LJI;
                }
                if (!TextUtils.isEmpty(longVideoStruct.intro)) {
                    VsDescriptionLayout vsDescriptionLayout2 = this.g;
                    if (vsDescriptionLayout2 != null) {
                        ViewExtensionsKt.LJIIIIZZ(vsDescriptionLayout2);
                    }
                    String strLIZLLL = C19287110Qw.LIZLLL(longVideoStruct.introSchema, user.getUid(), str, C19287110Qw.LIZIZ(user), null, LJJJLIIL());
                    VsDescriptionLayout vsDescriptionLayout3 = this.g;
                    if (vsDescriptionLayout3 != null) {
                        vsDescriptionLayout3.D1(longVideoStruct.intro, TextUtils.isEmpty(strLIZLLL));
                    }
                    VsDescriptionLayout vsDescriptionLayout4 = this.g;
                    if (vsDescriptionLayout4 != null) {
                        vsDescriptionLayout4.setExpendClickListener(new ACListenerS6S2200000_4(this, strLIZLLL, str, user, 3));
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("is_vs", 0);
                    eventMapBuilderNewBuilder.appendParam("type_name", "long_video");
                    eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJL());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_special_signature_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaLongVideoDescription", "com.ss.android.ugc.aweme.profile.panda.PandaLongVideoDescription", "displayLongVideoProfile", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
                    return;
                }
                VsDescriptionLayout vsDescriptionLayout5 = this.g;
                if (vsDescriptionLayout5 != null) {
                    ViewExtensionsKt.makeGone(vsDescriptionLayout5);
                    return;
                }
                return;
            }
            VsDescriptionLayout vsDescriptionLayout6 = this.g;
            if (vsDescriptionLayout6 != null) {
                ViewExtensionsKt.makeGone(vsDescriptionLayout6);
            }
            DmtTextView dmtTextView5 = this.f;
            if (dmtTextView5 != null) {
                ViewExtensionsKt.makeGone(dmtTextView5);
            }
            View view3 = this.e;
            if (view3 != null) {
                ViewExtensionsKt.makeGone(view3);
            }
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup != null && (viewGroup instanceof LinearLayout)) {
            View viewLJII = PandaViewUtils.LJII(activity, R.layout.__res_0x7f0d2b4e, LJJJLIIL());
            this.e = viewLJII;
            viewGroup.addView(viewLJII);
            this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2nd_res_0x7f0aba28);
            this.g = (VsDescriptionLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2nc_res_0x7f0aba27);
            DmtTextView dmtTextView = this.f;
            if (dmtTextView != null) {
                LayoutParamExtensionsKt.setLayoutMarginLeft(dmtTextView, PandaViewUtils.LJIIL(16.0f));
            }
            DmtTextView dmtTextView2 = this.f;
            if (dmtTextView2 != null) {
                LayoutParamExtensionsKt.LJFF(dmtTextView2, PandaViewUtils.LJIIL(16.0f));
            }
            VsDescriptionLayout vsDescriptionLayout = this.g;
            if (vsDescriptionLayout != null) {
                LayoutParamExtensionsKt.LJFF(vsDescriptionLayout, PandaViewUtils.LJIIL(16.0f));
            }
            VsDescriptionLayout vsDescriptionLayout2 = this.g;
            if (vsDescriptionLayout2 != null) {
                LayoutParamExtensionsKt.setLayoutMarginLeft(vsDescriptionLayout2, PandaViewUtils.LJIIL(16.0f));
            }
            LiveOuterService.LLLLLLIL().LJJLIIIJJIZ(this.f, Float.valueOf(14.0f));
            VsDescriptionLayout vsDescriptionLayout3 = this.g;
            if (vsDescriptionLayout3 != null) {
                vsDescriptionLayout3.setTextSize(14.0f);
            }
            return this.e;
        }
        "rootView is Illegal".toString();
        throw new IllegalArgumentException("rootView is Illegal");
    }
}
