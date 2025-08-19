package com.bytedance.android.blender.base.core;

import X.C023N;
import X.C023O;
import X.C0DU9;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1899440zQ3;
import X.C19897712mS;
import X.C1EGD;
import X.C1EGO;
import X.C1EGP;
import X.C2282541EFt;
import X.C2282571EFw;
import X.InterfaceC5809028e;
import android.os.Bundle;
import android.util.LruCache;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ECBlenderActivity extends FragmentActivity {
    public C1899440zQ3 a;
    public C1EGD b;
    public C1EGP e;
    public InterfaceC5809028e f;
    public boolean g;
    public String h;
    public String i;
    public String c = "";
    public String d = "";
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(0));

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        String str = Logger.LIZ;
        String newLogId = this.c;
        String str2 = this.d;
        Intrinsics.checkNotNullParameter(newLogId, "newLogId");
        Logger.LIZ = newLogId;
        if (str2 == null) {
            str2 = "";
        }
        Logger.LIZIZ = str2;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ecb8", "com_bytedance_android_blender_base_core_ECBlenderActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.bl.ba.co.ecb8", "com_bytedance_android_blender_base_core_ECBlenderActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void init() {
        C1EGD c1egd = new C1EGD(this, this.c);
        this.b = c1egd;
        c1egd.LIZJ(this.h, this.i);
        C1EGD c1egd2 = this.b;
        InterfaceC5809028e interfaceC5809028e = null;
        if (c1egd2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ecBlenderInstance");
            c1egd2 = null;
        }
        this.e = c1egd2.LIZIZ().get();
        C1EGD c1egd3 = this.b;
        if (c1egd3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ecBlenderInstance");
            c1egd3 = null;
        }
        View viewFindViewById = findViewById(R.id.b0y);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ViewGroup root = (ViewGroup) viewFindViewById;
        c1egd3.getClass();
        Intrinsics.checkNotNullParameter(root, "root");
        c1egd3.LJIILJJIL = root;
        C1EGP c1egp = this.e;
        if (c1egp != null) {
            interfaceC5809028e = (InterfaceC5809028e) c1egp.getService(InterfaceC5809028e.class);
        }
        this.f = interfaceC5809028e;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Map<String, String> mapEmptyMap;
        C1EGO c1ego;
        super.onDestroy();
        C1EGP c1egp = this.e;
        if (c1egp == null || (c1ego = (C1EGO) c1egp.getService(C1EGO.class)) == null || (mapEmptyMap = c1ego.LJ()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        if (!this.g) {
            LruCache<String, C2282541EFt> lruCache = C19897712mS.LIZ;
            String key = this.c;
            Intrinsics.checkNotNullParameter(key, "key");
            C19897712mS.LIZ.remove(key);
            String str = Logger.LIZ;
            Logger.LJFF(mapEmptyMap, MapsKt__MapsKt.mapOf(TuplesKt.to("sceneKey", this.d), TuplesKt.to("performanceTiming", "back")));
        } else {
            String str2 = Logger.LIZ;
            Logger.LJFF(mapEmptyMap, MapsKt__MapsKt.mapOf(TuplesKt.to("sceneKey", this.d), TuplesKt.to("performanceTiming", "rebuild")));
        }
        C1EGD c1egd = this.b;
        C1EGD c1egd2 = null;
        if (c1egd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ecBlenderInstance");
            c1egd = null;
        }
        ViewGroup viewGroup = c1egd.LJIILJJIL;
        if (viewGroup != null) {
            C0DU9.LIZ(viewGroup);
        }
        C1EGD c1egd3 = this.b;
        if (c1egd3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ecBlenderInstance");
        } else {
            c1egd2 = c1egd3;
        }
        c1egd2.LIZLLL();
        try {
            Iterator it = ((ArrayList) C023N.LIZ).iterator();
            while (it.hasNext()) {
                C023O c023o = (C023O) it.next();
                QmiHandler.removeCallbacks2(c023o.LIZ, c023o.LIZIZ);
            }
            ((ArrayList) C023N.LIZ).clear();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.uti.DelayHandler", "relhan", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ(th);
        }
        String instanceId = this.c;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        C2282571EFw.LIZ.remove(instanceId);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        this.g = true;
        outState.putString("sessionId", this.c);
        outState.putString("sceneKey", this.d);
        Logger.LJ("unexpected quit", "BlenderUnexpectedDestroy");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0128 A[Catch: all -> 0x0213, TryCatch #0 {all -> 0x0213, blocks: (B:10:0x0025, B:13:0x003c, B:16:0x0045, B:18:0x004b, B:20:0x0051, B:21:0x0057, B:23:0x005d, B:24:0x0062, B:26:0x0068, B:31:0x0074, B:33:0x007c, B:36:0x0085, B:39:0x008b, B:43:0x0095, B:46:0x009c, B:49:0x00d4, B:51:0x00da, B:53:0x00f1, B:55:0x010a, B:57:0x010e, B:58:0x0118, B:73:0x014e, B:75:0x0155, B:77:0x015f, B:78:0x0166, B:80:0x016a, B:81:0x016d, B:84:0x0173, B:85:0x0177, B:87:0x017e, B:89:0x0188, B:91:0x018e, B:92:0x0192, B:93:0x01a1, B:95:0x01a5, B:96:0x01ac, B:98:0x01b0, B:99:0x01b8, B:101:0x01c5, B:103:0x01cb, B:104:0x01ce, B:106:0x01e7, B:107:0x01ec, B:109:0x01f2, B:110:0x01f7, B:112:0x01fd, B:114:0x0203, B:115:0x0208, B:117:0x020e, B:60:0x0128, B:62:0x0133, B:67:0x013d, B:69:0x0145, B:72:0x014c), top: B:122:0x0025 }] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r18) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.blender.base.core.ECBlenderActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECBlenderActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
