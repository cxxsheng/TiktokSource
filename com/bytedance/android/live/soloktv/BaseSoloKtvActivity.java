package com.bytedance.android.live.soloktv;

import X.C1606010rmm;
import X.C269880Ab9;
import X.C271370AdY;
import X.C442650HHg;
import X.C618920O9f;
import X.C649390PSk;
import X.C651350PZy;
import X.C652510Pbq;
import X.C652520Pbr;
import X.C652710PcA;
import X.C653580PdZ;
import X.C654040PeJ;
import X.C656200Phn;
import X.C656260Pht;
import X.C660290PoO;
import X.C694720R6t;
import X.InterfaceC1162704Zy;
import X.InterfaceC269870Ab8;
import Y.AConsumerS102S0100000_15;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.model.KtvMode;
import com.bytedance.android.live.soloktv.floatwindow.SaveProgressFloatWindowManager;
import com.bytedance.android.live.soloktv.view.FakeViewRoot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public abstract class BaseSoloKtvActivity extends AppCompatActivity {
    public final CompositeDisposable a = new CompositeDisposable();
    public boolean b;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C653580PdZ.G.getClass();
        C652510Pbq.LIZ().Zk1();
    }

    public final void W3() {
        C271370AdY ktvCommonInject = new InterfaceC269870Ab8() { // from class: X.0AdY
            @Override // X.InterfaceC269870Ab8
            public final String LIZ() {
                return null;
            }

            @Override // X.InterfaceC269870Ab8
            public final String LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC269870Ab8
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.InterfaceC269870Ab8
            public final void LJ(List<Long> newList) {
                Intrinsics.checkNotNullParameter(newList, "newList");
            }

            @Override // X.InterfaceC269870Ab8
            public final boolean LJFF(long j) {
                return false;
            }

            @Override // X.InterfaceC269870Ab8
            public final boolean LJII() {
                return false;
            }

            @Override // X.InterfaceC269870Ab8
            public final List<Long> LJIIIIZZ() {
                return null;
            }

            @Override // X.InterfaceC269870Ab8
            public final void LJIIIZ(long j, String musicTitle) {
                Intrinsics.checkNotNullParameter(musicTitle, "musicTitle");
            }

            @Override // X.InterfaceC269870Ab8
            public final String LJIIJ() {
                return "SoloKtv";
            }

            @Override // X.InterfaceC269870Ab8
            public final boolean LJIIJJI() {
                return false;
            }

            @Override // X.InterfaceC269870Ab8
            public final KtvMode LIZLLL() {
                return KtvMode.SOLO_KTV;
            }

            @Override // X.InterfaceC269870Ab8
            public final List<String> LJI() {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        };
        Intrinsics.checkNotNullParameter(ktvCommonInject, "ktvCommonInject");
        C269880Ab9.LIZ = ktvCommonInject;
        C652710PcA ktvLogger = C652710PcA.LIZ;
        Intrinsics.checkNotNullParameter(ktvLogger, "ktvLogger");
        C651350PZy.LIZ = ktvLogger;
        C652520Pbr c652520Pbr = C652520Pbr.LIZ;
        c652520Pbr.getClass();
        C649390PSk.LIZ = c652520Pbr;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.sol.BaseSoloKtvActivity", "com_bytedance_android_live_soloktv_BaseSoloKtvActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Integer value;
        int iIntValue;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        super.onDestroy();
        if (!this.b) {
            C653580PdZ.G.getClass();
            InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl12 = C652510Pbq.LIZ().dl1();
            if (interfaceC1162704ZyDl12 != null && (value = interfaceC1162704ZyDl12.getValue()) != null && (iIntValue = value.intValue()) > 0 && (interfaceC1162704ZyDl1 = C652510Pbq.LIZ().dl1()) != null) {
                interfaceC1162704ZyDl1.setValue(Integer.valueOf(iIntValue - 1));
            }
        }
        this.a.clear();
    }

    @Override // android.app.Activity
    public void finish() {
        int iIntValue;
        Integer value;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value2;
        super.finish();
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl12 = C652510Pbq.LIZ().dl1();
        if (interfaceC1162704ZyDl12 != null && (value2 = interfaceC1162704ZyDl12.getValue()) != null) {
            iIntValue = value2.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue > 0 && (interfaceC1162704ZyDl1 = C652510Pbq.LIZ().dl1()) != null) {
            interfaceC1162704ZyDl1.setValue(Integer.valueOf(iIntValue - 1));
        }
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl13 = C652510Pbq.LIZ().dl1();
        if (interfaceC1162704ZyDl13 == null || (value = interfaceC1162704ZyDl13.getValue()) == null || value.intValue() <= 0) {
            C618920O9f.LIZ = null;
            C660290PoO c660290PoO = SaveProgressFloatWindowManager.LJIIJ;
            C656200Phn.LIZ().LIZJ("leave", null, false);
        }
        this.b = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        FakeViewRoot fakeViewRoot;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onResume();
        W3();
        C660290PoO c660290PoO = SaveProgressFloatWindowManager.LJIIJ;
        if (C656200Phn.LIZ().LIZJ && (fakeViewRoot = C618920O9f.LIZ) != null && !Intrinsics.areEqual(fakeViewRoot.getBindActivity(), this)) {
            ViewParent parent = fakeViewRoot.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, fakeViewRoot);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fakeViewRoot, new FrameLayout.LayoutParams(-1, -1));
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                viewGroup.addView(fakeViewRoot);
            }
        }
        C656260Pht.LIZ(this);
        C653580PdZ.G.getClass();
        C652510Pbq.LIZ().Zk1();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int iIntValue;
        Integer value;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (TTLiveServiceMiddleware.getLiveService() == null && bundle != null) {
            C694720R6t.LIZ(bundle);
        }
        super.onCreate(bundle);
        if (C1606010rmm.LIZIZ != null && bundle == null && C442650HHg.LIZ() != null) {
            Window window = getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(-1));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
                window.setDimAmount(1.0f);
            }
            C653580PdZ.G.getClass();
            InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1 = C652510Pbq.LIZ().dl1();
            if (interfaceC1162704ZyDl1 != null && (value = interfaceC1162704ZyDl1.getValue()) != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl12 = C652510Pbq.LIZ().dl1();
            if (interfaceC1162704ZyDl12 != null) {
                interfaceC1162704ZyDl12.setValue(Integer.valueOf(iIntValue + 1));
            }
            Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C654040PeJ.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 314), 139));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.a.add(disposableSubscribe);
        }
    }
}
