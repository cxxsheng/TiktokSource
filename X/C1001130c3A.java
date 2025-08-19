package X;

import android.content.Context;
import android.net.Uri;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import bytekn.foundation.logger.Log;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.delegate.IPreloadDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import defpackage.v2;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0c3A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001130c3A extends FrameLayout implements InterfaceC995530bu8<AnnieXLynxView>, InterfaceC999930c1E, InterfaceC973870bLC {
    public static final SparseArray<C1001160c3D> j = new SparseArray<>();
    public AnnieXLynxModel a;
    public NearbyPageType b;
    public C1001250c3M c;
    public C0O9G d;
    public boolean e;
    public AnnieXLynxView f;
    public String g;
    public InterfaceC996720bw3 h;
    public Uri i;

    @Override // X.InterfaceC995530bu8
    public View getRealContainerView() {
        return this;
    }

    public final void setPreload(boolean z) {
    }

    @Override // X.InterfaceC973870bLC
    public final void LJIILLIIL() {
        LJIIJJI();
    }

    public final C0O9G getListener() {
        return this.d;
    }

    @Override // X.InterfaceC995530bu8
    public Uri getLoadUri() {
        return this.i;
    }

    @Override // X.InterfaceC995530bu8
    public LynxView getLynxView() {
        return this.f;
    }

    @Override // X.InterfaceC995530bu8
    public final boolean isPreloadSuccess() {
        return this.e;
    }

    @Override // X.InterfaceC995530bu8
    public final void LIZJ() {
        this.g = "life_service";
    }

    @Override // X.InterfaceC995530bu8
    public final void LJIIJJI() {
        AnnieXLynxView annieXLynxView = this.f;
        if (annieXLynxView != null) {
            synchronized (annieXLynxView) {
                annieXLynxView.destroy();
            }
        }
    }

    @Override // X.InterfaceC995530bu8
    public void setLayoutListener(InterfaceC996720bw3 interfaceC996720bw3) {
        this.h = interfaceC996720bw3;
    }

    public final void setListener(C0O9G c0o9g) {
        this.d = c0o9g;
    }

    @Override // X.InterfaceC995530bu8
    public void setNearbyPageType(NearbyPageType nearbyPageType) {
        this.b = nearbyPageType;
    }

    @Override // X.InterfaceC999930c1E
    public void setOnInterceptListener(C0O9G c0o9g) {
        this.d = c0o9g;
    }

    public final void setPreloadSuccess(boolean z) {
        this.e = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1001130c3A(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC995530bu8
    public final void LJIILL(IPreloadDelegate.State preLoad) {
        Intrinsics.checkNotNullParameter(preLoad, "preLoad");
        C1001250c3M c1001250c3M = this.c;
        if (c1001250c3M != null) {
            C1001310c3S.LIZ(c1001250c3M, preLoad);
        }
    }

    @Override // X.InterfaceC995530bu8
    public final void LJIIZILJ(IEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AnnieXLynxView annieXLynxView = this.f;
        if (annieXLynxView != null) {
            annieXLynxView.sendEvent(event.getName(), event.getParams(), true);
        }
    }

    @Override // X.InterfaceC995530bu8
    public final void LJIILJJIL(TemplateData templateData) {
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateData: ");
        sb.append(templateData.toMap());
        log.d("sxhLog", StringBuilderCache.release(sb));
        AnnieXLynxView annieXLynxView = this.f;
        if (annieXLynxView != null) {
            annieXLynxView.updateData(templateData);
        }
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.dia.ann1.NearbyC2DiamondAnnieXContainer", "com_bytedance_locallife_aweme_groupon_bizmodule_diamond_anniex_NearbyC2DiamondAnnieXContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        C0O9G c0o9g = this.d;
        if (c0o9g != null) {
            c0o9g.onInterceptTouchEvent(this, ev);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.dia.ann1.NearbyC2DiamondAnnieXContainer", "com_bytedance_locallife_aweme_groupon_bizmodule_diamond_anniex_NearbyC2DiamondAnnieXContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Integer numLIZ;
        super.onMeasure(i, i2);
        InterfaceC996720bw3 interfaceC996720bw3 = this.h;
        if (interfaceC996720bw3 != null && (numLIZ = interfaceC996720bw3.LIZ()) != null && C547560LSt.LIZIZ(0, Integer.valueOf(numLIZ.intValue())) > 0) {
            setMeasuredDimension(getMeasuredWidth(), numLIZ.intValue());
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0c3M] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0c3G] */
    @Override // X.InterfaceC995530bu8
    public final void LIZLLL(ContextProviderFactory contextProviderFactory, final InterfaceC995600buF<AnnieXLynxView> clientDelegate, final boolean z) {
        Intrinsics.checkNotNullParameter(clientDelegate, "clientDelegate");
        final ?? r1 = new IAnnieXLifeCycle() { // from class: X.0c3G
            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final String shouldRedirectImageUrl(String str) {
                return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
                clientDelegate.LJII(annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
                clientDelegate.LIZLLL(annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingSetup(Map<String, Object> map) {
                IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
                clientDelegate.onTimingSetup(map);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFail(Uri uri, Throwable th) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, th);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
                clientDelegate.LIZJ(annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
                clientDelegate.LIZIZ(annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
                clientDelegate.LJI(annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateReady(String resFrom, boolean z2) {
                Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, resFrom, z2);
                clientDelegate.LJ(resFrom);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onModuleMethodInvoked(String str, String str2, int i) {
                IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
                clientDelegate.LJFF(map);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
            }
        };
        this.c = new C1IKB(r1) { // from class: X.0c3M
            @Override // X.C1IKB, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                super.onPageStart(annieXLynxView, str);
                if (z) {
                    this.e = true;
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012e  */
    @Override // X.InterfaceC995530bu8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.String r21, android.net.Uri r22, final com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r23, X.C995660buL r24, final com.lynx.tasm.TemplateData r25) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1001130c3A.LJFF(java.lang.String, android.net.Uri, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, X.0buL, com.lynx.tasm.TemplateData):void");
    }
}
