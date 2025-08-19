package X;

import X.C684300Qm1;
import Y.AObjectS286S0100000_16;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qm3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684320Qm3 extends UIScene<C684300Qm1, C684290Qm0> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public DuxImageView b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public DuxImageView g;
    public boolean h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        this.h = false;
    }

    public final String LLJJIJIIJIL() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("手电筒");
        if (getUiStates().getState().LIZ) {
            str = "开启";
        } else {
            str = "关闭";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C684320Qm3.class, "scanOrientationApiComponent", "getScanOrientationApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/question/ScanOrientationApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C684320Qm3.class, "coreLogicComponent", "getCoreLogicComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/ScanCoreLogicComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C684320Qm3.class, "callbackRegisterApi", "getCallbackRegisterApi()Lcom/ss/android/ugc/aweme/shortvideo/record/ScanLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C684320Qm3.class, "callbackRegisterApiOld", "getCallbackRegisterApiOld()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public C684320Qm3(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC684040Qlb.class);
        this.d = C680170QfM.LIZ(diContainer, C698770RMi.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC684340Qm5.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(final View view, Bundle bundle) {
        MutableLiveData mutableLiveDataJ9;
        C692300Qyv c692300QyvVI0;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ng1);
        this.g = duxImageView;
        if (duxImageView != null) {
            C1373670lk2.LJ(duxImageView, 300, new ALambdaS847S0100000_16(this, 638));
        }
        DuxImageView duxImageView2 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ng0);
        this.b = duxImageView2;
        if (duxImageView2 != null) {
            C1373670lk2.LJ(duxImageView2, 300, new ALambdaS541S0200000_16(this, view, 67));
        }
        DuxImageView duxImageView3 = this.b;
        if (duxImageView3 != null) {
            ViewCompat.setAccessibilityDelegate(duxImageView3, new AccessibilityDelegateCompat(this) { // from class: X.0RIY
                public final /* synthetic */ C684320Qm3 b;

                {
                    this.b = this;
                }

                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(view.getClass().getName());
                    info.setContentDescription(this.b.LLJJIJIIJIL());
                }
            });
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.record.tools.ScanToolsScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C684300Qm1) obj).LIZIZ);
            }
        }, null, new ALambdaS900S0100000_16(this, 601), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.record.tools.ScanToolsScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C684300Qm1) obj).LIZ);
            }
        }, null, new ALambdaS900S0100000_16(this, 602), 2, null);
        C680160QfL c680160QfL = this.c;
        KProperty<?>[] kPropertyArr = i;
        InterfaceC684040Qlb interfaceC684040Qlb = (InterfaceC684040Qlb) c680160QfL.getValue(this, kPropertyArr[0]);
        if (interfaceC684040Qlb != null && (c692300QyvVI0 = interfaceC684040Qlb.vI0()) != null) {
            c692300QyvVI0.observe(this, new AObjectS286S0100000_16(this, 255));
        }
        if (SearchVisionScanNewPageEnable.INSTANCE.getEnable()) {
            InterfaceC684340Qm5 interfaceC684340Qm5 = (InterfaceC684340Qm5) this.e.getValue(this, kPropertyArr[2]);
            if (interfaceC684340Qm5 != null) {
                mutableLiveDataJ9 = interfaceC684340Qm5.J9();
            } else {
                return;
            }
        } else {
            InterfaceC688550Qss interfaceC688550Qss = (InterfaceC688550Qss) this.f.getValue(this, kPropertyArr[3]);
            if (interfaceC688550Qss == null) {
                return;
            } else {
                mutableLiveDataJ9 = interfaceC688550Qss.J9();
            }
        }
        if (mutableLiveDataJ9 != null) {
            mutableLiveDataJ9.observe(this, new C0K3B(new ALambdaS900S0100000_16(this, 603)));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2eb0, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
