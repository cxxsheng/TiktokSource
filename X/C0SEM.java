package X;

import Y.AObjectS144S0100000_4;
import Y.AObjectS155S0100000_17;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.edit.sticker.hit.ScrollColorTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SEM, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SEM extends Scene {
    public C0SEA a;
    public C0SYM b;
    public final C738060SqX c = new C738060SqX();
    public ScrollColorTextView d;
    public ViewGroup e;
    public View f;

    @Override // com.bytedance.scene.Scene
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.a = (C0SEA) ViewModelProviders.of((FragmentActivity) activity).get(C0SEA.class);
    }

    public final void LLJJIJIIJIL(float f, float f2) {
        ViewGroup.LayoutParams layoutParams;
        ScrollColorTextView scrollColorTextView = this.d;
        if (scrollColorTextView != null) {
            layoutParams = scrollColorTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = (int) f;
            marginLayoutParams.setMarginStart((int) f);
            marginLayoutParams.topMargin = (int) f2;
        }
        ScrollColorTextView scrollColorTextView2 = this.d;
        if (scrollColorTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(scrollColorTextView2, marginLayoutParams);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ScrollColorTextView scrollColorTextView = (ScrollColorTextView) findViewById(R.id._3ax_res_0x7f0abe7d);
        this.d = scrollColorTextView;
        Intrinsics.checkNotNull(scrollColorTextView);
        Context context = scrollColorTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0SEA c0sea = null;
        this.b = new C0SYM(context, null);
        ScrollColorTextView scrollColorTextView2 = this.d;
        Intrinsics.checkNotNull(scrollColorTextView2);
        scrollColorTextView2.getPaint().setFakeBoldText(true);
        C0SEA c0sea2 = this.a;
        if (c0sea2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerHintTextViewModel");
            c0sea2 = null;
        }
        if (c0sea2.a == null) {
            c0sea2.a = new MutableLiveData<>();
        }
        MutableLiveData<Boolean> mutableLiveData = c0sea2.a;
        Intrinsics.checkNotNull(mutableLiveData);
        mutableLiveData.observe(this, new AObjectS144S0100000_4(this, 264));
        C0SEA c0sea3 = this.a;
        if (c0sea3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerHintTextViewModel");
            c0sea3 = null;
        }
        if (c0sea3.b == null) {
            c0sea3.b = new MutableLiveData<>();
        }
        MutableLiveData<C0SFX> mutableLiveData2 = c0sea3.b;
        Intrinsics.checkNotNull(mutableLiveData2);
        mutableLiveData2.observe(this, new AObjectS155S0100000_17(this, 23));
        C0SEA c0sea4 = this.a;
        if (c0sea4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerHintTextViewModel");
        } else {
            c0sea = c0sea4;
        }
        if (c0sea.c == null) {
            c0sea.c = new MutableLiveData<>();
        }
        MutableLiveData<C2420071Jhq> mutableLiveData3 = c0sea.c;
        Intrinsics.checkNotNull(mutableLiveData3);
        mutableLiveData3.observe(this, new AObjectS144S0100000_4(this, 265));
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3600, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.e = viewGroup;
        Intrinsics.checkNotNull(viewGroup);
        return viewGroup;
    }
}
