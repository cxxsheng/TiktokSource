package X;

import Y.ARunnableS167S0200000_35;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.glue.TTWebViewPlugin;
import com.bytedance.lynx.webview.glue.TTWebViewPluginFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import defpackage.v2;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0wNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1782700wNl implements TTWebViewPluginFactory, InterfaceC478180IiL, InterfaceC1782720wNn {
    public AbsoluteLayout LIZ;
    public C1782680wNj LIZIZ;
    public final ConcurrentHashMap<String, C1782710wNm> LIZJ = new ConcurrentHashMap<>();
    public ViewGroup LIZLLL = null;

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
    public final String name() {
        return "mixrender";
    }

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
    public final TTWebViewPlugin create(final Object obj) {
        return new TTWebViewPlugin(obj, this) { // from class: X.0wNk
            public final String LIZIZ;
            public final ViewGroup LIZJ;
            public int LIZLLL;
            public int LJ;
            public int LJFF;
            public int LJI;
            public int LJII;
            public int LJIIIIZZ;
            public final InterfaceC1782720wNn LJIIIZ;

            @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
            public final Object get(String str) {
                return null;
            }

            public final void LIZLLL() {
                InterfaceC1782720wNn interfaceC1782720wNn = this.LJIIIZ;
                if (interfaceC1782720wNn != null) {
                    String str = this.LIZIZ;
                    int i = this.LIZLLL - this.LJII;
                    int i2 = this.LJ - this.LJIIIIZZ;
                    int i3 = this.LJFF;
                    int i4 = this.LJI;
                    C1782700wNl c1782700wNl = (C1782700wNl) interfaceC1782720wNn;
                    AbsoluteLayout absoluteLayout = c1782700wNl.LIZ;
                    if (absoluteLayout != null) {
                        absoluteLayout.onBoundsChanged(true, Integer.parseInt(str), i, i2, i3, i4);
                    } else {
                        c1782700wNl.LIZJ.put(str, new C1782710wNm(i, i2, i3, i4));
                    }
                }
            }

            /* JADX WARN: Type inference failed for: r1v2, types: [X.0wNj] */
            {
                try {
                    this.LIZIZ = (String) query("viewID");
                    this.LIZJ = (ViewGroup) query("container");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ttw.pla105", "<i", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("PlatformView", e);
                }
                this.LIZLLL = 0;
                this.LJ = 0;
                this.LJFF = 0;
                this.LJI = 0;
                this.LJII = 0;
                this.LJIIIIZZ = 0;
                this.LJIIIZ = this;
                ViewGroup viewGroup = this.LIZJ;
                final C1782700wNl c1782700wNl = (C1782700wNl) this;
                if (c1782700wNl.LIZLLL == null && viewGroup != null) {
                    c1782700wNl.LIZLLL = viewGroup;
                    c1782700wNl.LIZIZ = new View(viewGroup.getContext()) { // from class: X.0wNj
                        @Override // android.view.View
                        public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                            AbsoluteLayout absoluteLayout = c1782700wNl.LIZ;
                            if (absoluteLayout != null) {
                                return absoluteLayout.dispatchTouchEvent(motionEvent);
                            }
                            return super.dispatchTouchEvent(motionEvent);
                        }

                        @Override // android.view.View
                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                            if (boolValueOf != null) {
                                boolean zBooleanValue = boolValueOf.booleanValue();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        v2.LIZJ(zBooleanValue, motionEvent, this);
                                        return zBooleanValue;
                                    }
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.ttw.PlatformViewFactory$1", "com_bytedance_bdp_app_miniapp_ttwebview_PlatformViewFactory$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    };
                    BdpPool.runOnMain(new ARunnableS167S0200000_35(c1782700wNl, viewGroup, 0));
                }
            }

            @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
            public final boolean execute(String str, Bundle bundle) {
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                str.getClass();
                switch (str) {
                    case "updateBounds":
                        if (bundle != null) {
                            this.LIZLLL = bundle.getInt("x");
                            this.LJ = bundle.getInt("y");
                            this.LJFF = bundle.getInt("width");
                            this.LJI = bundle.getInt("height");
                            LIZLLL();
                            break;
                        }
                        break;
                    case "updateScroll":
                        if (bundle != null) {
                            this.LJII = bundle.getInt("x");
                            this.LJIIIIZZ = bundle.getInt("y");
                            LIZLLL();
                            break;
                        }
                        break;
                }
                return false;
            }
        };
    }

    @Override // X.InterfaceC478180IiL
    public final void LIZ(AbsoluteLayout absoluteLayout) {
        if (absoluteLayout != null && this.LIZ == null) {
            this.LIZ = absoluteLayout;
            for (String str : this.LIZJ.keySet()) {
                C1782710wNm c1782710wNm = this.LIZJ.get(str);
                if (c1782710wNm != null) {
                    int i = c1782710wNm.LIZ;
                    int i2 = c1782710wNm.LIZIZ;
                    int i3 = c1782710wNm.LIZJ;
                    int i4 = c1782710wNm.LIZLLL;
                    AbsoluteLayout absoluteLayout2 = this.LIZ;
                    if (absoluteLayout2 != null) {
                        absoluteLayout2.onBoundsChanged(true, Integer.parseInt(str), i, i2, i3, i4);
                    } else {
                        this.LIZJ.put(str, new C1782710wNm(i, i2, i3, i4));
                    }
                }
            }
        }
    }
}
