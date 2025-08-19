package X;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.dialog.vm.CFSelectPanelCombineViewModel;
import com.ss.android.ugc.aweme.closefriends.dialog.vm.CFSelectPanelFirstViewModel;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.117Z, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C117Z extends Fragment implements SceneInterface {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f3975m = 0;
    public C117Y c;
    public CFSelectPanelCombineViewModel d;
    public CFSelectPanelFirstViewModel e;
    public RecyclerView f;
    public C1067510dmE g;
    public DuxButton h;
    public DmtStatusView j;
    public C040G k;
    public View l;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/closefriends/dialog/fragment/CloseFriendFirstFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CloseFriendFirstFragment";
    }

    public final void uV(boolean z) {
        int i;
        DuxButton duxButton = this.h;
        int i2 = 0;
        if (duxButton != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            duxButton.setVisibility(i);
        }
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            if (!z) {
                i2 = 8;
            }
            recyclerView.setVisibility(i2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C1067510dmE c1067510dmE;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        MutableLiveData mutableLiveData5;
        MutableLiveData mutableLiveData6;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_6);
        this.h = duxButton;
        if (duxButton != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxButton, new ALambdaS922S0100000_38(this, 172));
        }
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_c_res_0x7f0a1996);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            c1067510dmE = new C1067510dmE(parentFragment, this.c);
            c1067510dmE.setShowFooter(false);
        } else {
            c1067510dmE = null;
        }
        this.g = c1067510dmE;
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c1067510dmE);
        }
        this.j = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c___res_0x7f0a1993);
        Context context = getContext();
        if (context != null) {
            C040G c040g = new C040G(context);
            String string = c040g.getContext().getString(R.string.__res_0x7f111053);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c040g.setEmptyText(string);
            this.k = c040g;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setEmptyView(this.k);
        C382980EtB c382980EtB = C382980EtB.LIZ;
        Context context2 = getContext();
        final ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(this, 142);
        c382980EtB.getClass();
        DmtTextView dmtTextView = new DmtTextView(context2);
        if (context2 != null) {
            dmtTextView.setTextSize(14.0f);
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextReverse3));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "网络错误，点击重试");
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0X0h
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    aLambdaS869S0100000_38.invoke();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(ds.linkColor);
                    ds.setUnderlineText(false);
                }
            }, 5, 9, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0601f2)), 5, 9, 33);
            dmtTextView.setMovementMethod(LinkMovementMethod.getInstance());
            dmtTextView.setAutoLinkMask(0);
            dmtTextView.setText(spannableStringBuilder);
            dmtTextView.setGravity(17);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
        }
        builderCreateDefaultBuilder.setErrorView(dmtTextView);
        DmtStatusView dmtStatusView = this.j;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_f_res_0x7f0a1999);
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS922S0100000_38(this, 173));
        }
        Fragment parentFragment2 = getParentFragment();
        if (parentFragment2 != null) {
            this.d = C1069780dpt.LIZ(parentFragment2);
            this.e = C194907117e.LIZ(parentFragment2);
        }
        CFSelectPanelCombineViewModel cFSelectPanelCombineViewModel = this.d;
        if (cFSelectPanelCombineViewModel != null && (mutableLiveData6 = cFSelectPanelCombineViewModel.l) != null) {
            mutableLiveData6.observe(getViewLifecycleOwner(), new C508000JpL(new ALambdaS922S0100000_38(this, 177)));
        }
        CFSelectPanelCombineViewModel cFSelectPanelCombineViewModel2 = this.d;
        if (cFSelectPanelCombineViewModel2 != null && (mutableLiveData5 = cFSelectPanelCombineViewModel2.n) != null) {
            mutableLiveData5.observe(getViewLifecycleOwner(), new C508000JpL(new ALambdaS922S0100000_38(this, 178)));
        }
        CFSelectPanelFirstViewModel cFSelectPanelFirstViewModel = this.e;
        if (cFSelectPanelFirstViewModel != null && (mutableLiveData4 = cFSelectPanelFirstViewModel.g) != null) {
            mutableLiveData4.observe(getViewLifecycleOwner(), new C508000JpL(new ALambdaS922S0100000_38(this, 179)));
        }
        CFSelectPanelCombineViewModel cFSelectPanelCombineViewModel3 = this.d;
        if (cFSelectPanelCombineViewModel3 != null && (mutableLiveData3 = cFSelectPanelCombineViewModel3.p) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new C508000JpL(new ALambdaS922S0100000_38(this, 176)));
        }
        CFSelectPanelCombineViewModel cFSelectPanelCombineViewModel4 = this.d;
        if (cFSelectPanelCombineViewModel4 != null && (mutableLiveData2 = cFSelectPanelCombineViewModel4.q) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new C508000JpL(new ALambdaS922S0100000_38(this, 174)));
        }
        CFSelectPanelCombineViewModel cFSelectPanelCombineViewModel5 = this.d;
        if (cFSelectPanelCombineViewModel5 != null && (mutableLiveData = cFSelectPanelCombineViewModel5.r) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C508000JpL(new ALambdaS922S0100000_38(this, 175)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12ea, viewGroup, false);
    }
}
