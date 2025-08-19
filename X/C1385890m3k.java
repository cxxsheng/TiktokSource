package X;

import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.view.DuxPopoverPrompt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* renamed from: X.0m3k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385890m3k extends LogicComponent<InterfaceC419580GQn> implements InterfaceC419580GQn, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C1385890m3k b;
    public final C680150QfK c;
    public final C694510R5y<AigcMediaEnum> d;
    public final MutableLiveData<Boolean> e;
    public C1385870m3i f;
    public final Map<AigcMediaEnum, View> g;
    public final List<AigcMediaEnum> h;

    @Override // X.InterfaceC419580GQn
    public final MutableLiveData IX() {
        return this.e;
    }

    @Override // X.InterfaceC419580GQn
    public final C694510R5y gL() {
        return this.d;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC419580GQn
    public final void hide() {
        C1385870m3i c1385870m3i = this.f;
        if (c1385870m3i != null) {
            c1385870m3i.LIZJ();
        }
    }

    public final Activity getActivity() {
        return (Activity) this.c.getValue(this, i[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1385890m3k.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    public C1385890m3k(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, Activity.class);
        this.d = new C694510R5y<>();
        this.e = new MutableLiveData<>();
        this.g = new LinkedHashMap();
        this.h = CollectionsKt__CollectionsKt.listOf((Object[]) new AigcMediaEnum[]{AigcMediaEnum.Image, AigcMediaEnum.LivePhoto, AigcMediaEnum.Video});
    }

    public final void s0(AigcMediaEnum aigcMediaEnum) {
        for (Map.Entry entry : ((LinkedHashMap) this.g).entrySet()) {
            if (entry.getKey() == aigcMediaEnum) {
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) entry.getValue(), R.id.ady);
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
            } else {
                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) entry.getValue(), R.id.ady);
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
            }
        }
    }

    @Override // X.InterfaceC419580GQn
    public final void eJ0(View anchor, AigcMediaEnum resourceType) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        if (this.f == null) {
            C1385910m3m c1385910m3m = new C1385910m3m(new C1385870m3i(getActivity(), anchor));
            new ALambdaS913S0100000_29(this, 495).invoke(c1385910m3m.LIZ.LJIIZILJ);
            AFLambdaS387S0000000_29 init = AFLambdaS387S0000000_29.get$arr$(172);
            Intrinsics.checkNotNullParameter(init, "init");
            init.invoke(c1385910m3m.LIZ.LJIILLIIL);
            ALambdaS904S0100000_20 aLambdaS904S0100000_20 = new ALambdaS904S0100000_20(this, 293);
            C824040WEd c824040WEd = new C824040WEd(new C0W7L(c1385910m3m.LIZ.LJIILJJIL));
            aLambdaS904S0100000_20.invoke(c824040WEd);
            C1385870m3i c1385870m3i = c1385910m3m.LIZ;
            C0W7L c0w7l = c824040WEd.LIZ;
            c0w7l.getClass();
            LinearLayout linearLayout = new LinearLayout(c0w7l.getContext());
            linearLayout.setOrientation(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.MarginLayoutParams(c0w7l.a.LIZ, -2));
            c0w7l.addView(linearLayout);
            int i2 = c0w7l.a.LIZIZ;
            Iterator it = ((ArrayList) c0w7l.b).iterator();
            int i3 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1385900m3l c1385900m3l = (C1385900m3l) next;
                Function2<? super Context, ? super ViewGroup, ? extends View> function2 = c1385900m3l.LIZ;
                Context context = c0w7l.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View viewInvoke = function2.invoke(context, c0w7l);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInvoke, new ACListenerS16S0200000_2(viewInvoke, c1385900m3l, 1186));
                viewInvoke.setContentDescription(c1385900m3l.LJII);
                C1473905j4.LIZIZ(viewInvoke);
                View viewInvoke2 = c1385900m3l.LIZLLL.invoke(viewInvoke);
                if (viewInvoke2 != null) {
                    if (i3 == 0) {
                        viewInvoke2.setVisibility(4);
                    } else {
                        viewInvoke2.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0w7l.getContext(), i2)));
                    }
                }
                ImageView imageViewInvoke = c1385900m3l.LIZIZ.invoke(viewInvoke);
                if (imageViewInvoke != null) {
                    if (c1385900m3l.LJIIIIZZ != -1) {
                        imageViewInvoke.setVisibility(0);
                        imageViewInvoke.setImageResource(c1385900m3l.LJIIIIZZ);
                    } else {
                        imageViewInvoke.setVisibility(8);
                    }
                }
                TextView textViewInvoke = c1385900m3l.LIZJ.invoke(viewInvoke);
                if (textViewInvoke != null) {
                    CharSequence charSequence = c1385900m3l.LJII;
                    if (charSequence != null) {
                        textViewInvoke.setText(charSequence);
                    }
                    if (c1385900m3l.LJI != null) {
                        textViewInvoke.setTextSize(1, r0.intValue());
                    } else {
                        textViewInvoke.setTextSize(2, 15.0f);
                    }
                    textViewInvoke.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0w7l.getContext(), c1385900m3l.LJFF));
                }
                linearLayout.addView(viewInvoke);
                i3 = i4;
            }
            c1385870m3i.LJIILL = c0w7l;
            C1385870m3i c1385870m3i2 = c1385910m3m.LIZ;
            C1385880m3j c1385880m3j = c1385870m3i2.LJIILLIIL;
            c1385870m3i2.LJIIL = c1385880m3j.LIZ;
            DuxPopoverPrompt.ArrowLocation location = c1385880m3j.LIZIZ;
            Intrinsics.checkNotNullParameter(location, "location");
            c1385870m3i2.LJIILIIL = location;
            this.f = c1385870m3i2;
        }
        C1385870m3i c1385870m3i3 = this.f;
        if (c1385870m3i3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popoverPrompt");
            c1385870m3i3 = null;
        }
        s0(resourceType);
        c1385870m3i3.LJFF(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }
}
