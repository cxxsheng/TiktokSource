package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.android.sif.views.SifGradualChangeLinearLayout;
import com.bytedance.android.sif.views.SifOpenURLHintLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0q9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543290q9c extends AbstractC1543270q9a {
    public static final String H1 = C1543290q9c.class.getSimpleName();
    public static final ConcurrentHashMap<String, C1543290q9c> L1 = new ConcurrentHashMap<>();
    public SifGradualChangeLinearLayout C1;
    public SifOpenURLHintLayout g1;
    public FrameLayout p1;
    public C0W9Z u1;
    public boolean v1;
    public boolean x1;
    public int y1;

    @Override // X.AbstractC1543270q9a
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d3504;
    }

    @Override // X.AbstractC1543270q9a
    public final void LJIILIIL() {
        C0W9Z c0w9z = this.u1;
        if (c0w9z != null) {
            c0w9z.LIZ();
        }
    }

    @Override // X.AbstractC1543270q9a
    public final void LIZLLL() {
        super.LIZLLL();
        SifGradualChangeLinearLayout sifGradualChangeLinearLayout = this.C1;
        if (sifGradualChangeLinearLayout != null) {
            sifGradualChangeLinearLayout.setGradualChangeMode(false);
        }
    }

    @Override // X.AbstractC1543270q9a
    public final void LJFF() {
        SifGradualChangeLinearLayout sifGradualChangeLinearLayout = this.C1;
        if (sifGradualChangeLinearLayout != null) {
            sifGradualChangeLinearLayout.setGradualChangeMode(false);
        }
        super.LJFF();
    }

    @Override // X.AbstractC1543270q9a
    public final void LJ() {
        super.LJ();
        AppCompatTextView appCompatTextView = this.x;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(0);
        }
        SifGradualChangeLinearLayout sifGradualChangeLinearLayout = this.C1;
        if (sifGradualChangeLinearLayout != null) {
            sifGradualChangeLinearLayout.setGradualChangeMode(false);
        }
    }

    @Override // X.AbstractC1543270q9a
    public final void LJIIL() {
        super.LJIIL();
        C0W9Z c0w9z = this.u1;
        if (c0w9z != null) {
            c0w9z.LIZ();
        }
        Set<Map.Entry<String, C1543290q9c>> setEntrySet = L1.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "downloadContainerPool.entries");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (Intrinsics.areEqual(entry.getValue(), this)) {
                L1.remove(entry.getKey());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    @Override // X.AbstractC1543270q9a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Boolean, X.InterfaceC1543880qAZ> LJII() {
        /*
            r5 = this;
            com.bytedance.ies.bullet.ui.common.BulletContainerView r1 = r5.M
            r4 = 0
            if (r1 == 0) goto L65
            java.lang.Class<X.0qI0> r0 = X.C1548490qI0.class
            com.bytedance.ies.bullet.service.schema.ISchemaModel r3 = r1.extraSchemaModelOfType(r0)
            X.0qI0 r3 = (X.C1548490qI0) r3
            if (r3 == 0) goto L65
            X.0qAZ r0 = r5.f3414Y
            if (r0 != 0) goto L55
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r5.M
            if (r0 == 0) goto L62
            com.bytedance.ies.bullet.service.schema.SchemaModelUnion r1 = r0.getSchemaModelUnion()
            if (r1 == 0) goto L63
            com.bytedance.ies.bullet.service.schema.ISchemaModel r2 = r1.getKitModel()
        L21:
            boolean r0 = r2 instanceof X.C1545420qD3
            if (r0 == 0) goto L60
            X.0qD3 r2 = (X.C1545420qD3) r2
        L27:
            if (r1 == 0) goto L5e
            com.bytedance.ies.bullet.service.schema.ISchemaModel r1 = r1.getKitModel()
        L2d:
            boolean r0 = r1 instanceof X.C1548510qI2
            if (r0 == 0) goto L34
            r4 = r1
            X.0qI2 r4 = (X.C1548510qI2) r4
        L34:
            X.0qAW r1 = r5.C
            if (r1 == 0) goto L44
            android.app.Activity r0 = r5.K
            if (r0 != 0) goto L3e
            android.content.Context r0 = r5.L
        L3e:
            X.0qI5 r1 = r1.LIZ(r0, r3, r2, r4)
            if (r1 != 0) goto L4f
        L44:
            X.11Wg r1 = new X.11Wg
            android.app.Activity r0 = r5.K
            if (r0 != 0) goto L4c
            android.content.Context r0 = r5.L
        L4c:
            r1.<init>(r0, r2, r4, r3)
        L4f:
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r0 = r5.N
            r1.LJI = r0
            r5.f3414Y = r1
        L55:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            X.0qAZ r0 = r5.f3414Y
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        L5e:
            r1 = r4
            goto L2d
        L60:
            r2 = r4
            goto L27
        L62:
            r1 = r4
        L63:
            r2 = r4
            goto L21
        L65:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1543290q9c.LJII():kotlin.Pair");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1543290q9c(ContextProviderFactory bulletCoreContextProviderFactory) {
        super(bulletCoreContextProviderFactory);
        Intrinsics.checkNotNullParameter(bulletCoreContextProviderFactory, "bulletCoreContextProviderFactory");
    }

    @Override // X.AbstractC1543270q9a, X.InterfaceC1541530q6m
    public final ViewGroup provideRootContainer(Context context) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SifGradualChangeLinearLayout sifGradualChangeLinearLayout;
        SifOpenURLHintLayout sifOpenURLHintLayout;
        boolean zAreEqual;
        boolean zAreEqual2;
        IHostContextDepend iHostContextDepend;
        Application application;
        Context applicationContext;
        SifOpenURLHintLayout sifOpenURLHintLayout2;
        BooleanParam shouldFullScreen;
        BooleanParam transStatusBar;
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup viewGroupProvideRootContainer = super.provideRootContainer(context);
        View view = this.f3411J;
        FrameLayout frameLayout = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ybn);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean booleanQueryParameter = true;
        this.f = true;
        View view2 = this.f3411J;
        if (view2 != null) {
            sifGradualChangeLinearLayout = (SifGradualChangeLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ybf);
        } else {
            sifGradualChangeLinearLayout = null;
        }
        this.C1 = sifGradualChangeLinearLayout;
        View view3 = this.f3411J;
        if (view3 != null) {
            sifOpenURLHintLayout = (SifOpenURLHintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ybl);
        } else {
            sifOpenURLHintLayout = null;
        }
        this.g1 = sifOpenURLHintLayout;
        View view4 = this.f3411J;
        if (view4 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.ya__res_0x7f0a9ef7);
        }
        this.p1 = frameLayout;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        String TAG = H1;
        if (this.f3412O != null) {
            BDXPageModel bDXPageModel = this.z;
            if (bDXPageModel != null && (transStatusBar = bDXPageModel.getTransStatusBar()) != null) {
                zAreEqual = Intrinsics.areEqual(transStatusBar.getValue(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (!zAreEqual) {
                BDXPageModel bDXPageModel2 = this.z;
                if (bDXPageModel2 != null && (shouldFullScreen = bDXPageModel2.getShouldFullScreen()) != null) {
                    zAreEqual2 = Intrinsics.areEqual(shouldFullScreen.getValue(), Boolean.TRUE);
                } else {
                    zAreEqual2 = false;
                }
                if (!zAreEqual2) {
                    try {
                        Bundle bundle = this.P;
                        if (bundle != null) {
                            booleanQueryParameter = bundle.getBoolean("bundle_nav_bar_status_padding", true);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sif.con.SifAdRootContainer", "updateHintLayout", "java/lang/Throwable", ProfileManager.VERSION);
                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                        SifLogger.e(TAG, "origin bundle parse failed", th);
                    }
                    try {
                        booleanQueryParameter = Uri.parse(this.f3412O).getBooleanQueryParameter("bundle_nav_bar_status_padding", booleanQueryParameter);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.sif.con.SifAdRootContainer", "updateHintLayout", "java/lang/Throwable", ProfileManager.VERSION);
                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                        SifLogger.e(TAG, "origin url parse failed", th2);
                    }
                    if (booleanQueryParameter && (iHostContextDepend = C1544500qBZ.LIZLLL) != null && (application = iHostContextDepend.getApplication()) != null && (applicationContext = application.getApplicationContext()) != null && (sifOpenURLHintLayout2 = this.g1) != null) {
                        sifOpenURLHintLayout2.setPadding(0, C452130HhQ.LIZ(applicationContext), 0, 0);
                    }
                }
            }
        }
        return viewGroupProvideRootContainer;
    }

    @Override // X.AbstractC1543270q9a, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadStart(uri, iBulletContainer);
        int i = this.y1 + 1;
        this.y1 = i;
        if (i > 1) {
            this.x1 = true;
        }
    }

    @Override // X.AbstractC1543270q9a, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        UIColorParam uIColorParamLIZJ;
        Integer value;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadUriSuccess(uri, iKitViewService);
        final SSWebView sSWebView = this.H;
        if (sSWebView != null) {
            sSWebView.setWebScrollListener(new SSWebView.WebScrollListener() { // from class: X.0q9y
                @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebScrollListener
                public final void onScrollChanged(int i, int i2, int i3, int i4) {
                    InterfaceC1544340qBJ interfaceC1544340qBJ;
                    SifGradualChangeLinearLayout sifGradualChangeLinearLayout = this.a.C1;
                    if (sifGradualChangeLinearLayout != null) {
                        sifGradualChangeLinearLayout.onScrollChanged(i, i2, i3, i4);
                    }
                    String TAG = C1543290q9c.H1;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onScrollChanged l:");
                    sb.append(i);
                    sb.append(", t:");
                    sb.append(i2);
                    sb.append(", oldl:");
                    sb.append(i3);
                    sb.append(", oldt:");
                    sb.append(i4);
                    sb.append(", scrollX:");
                    sb.append(sSWebView.getScrollX());
                    sb.append(", scrollY:");
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(sSWebView));
                    SifLogger.d(TAG, StringBuilderCache.release(sb));
                    C1543430q9q c1543430q9q = this.a.Z;
                    if (c1543430q9q != null && (interfaceC1544340qBJ = c1543430q9q.LIZLLL) != null) {
                        interfaceC1544340qBJ.onScrollChanged(i, i2, i3, i4, sSWebView.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(sSWebView));
                    }
                }
            });
        }
        BDXContainerModel bDXContainerModel = this.y;
        if (bDXContainerModel != null && (uIColorParamLIZJ = bDXContainerModel.LIZJ()) != null && (value = uIColorParamLIZJ.getValue()) != null) {
            int iIntValue = value.intValue();
            SifGradualChangeLinearLayout sifGradualChangeLinearLayout = this.C1;
            if (sifGradualChangeLinearLayout != null) {
                sifGradualChangeLinearLayout.setBackgroundColor(iIntValue);
            }
        }
    }

    @Override // X.AbstractC1543270q9a, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) throws JSONException, Resources.NotFoundException {
        KitType kitType;
        C1548490qI0 c1548490qI0;
        TextView textView;
        KitType kitType2;
        KitType kitType3;
        CharSequence text;
        Resources resources;
        CharSequence text2;
        Resources resources2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onKitViewCreate(uri, iKitViewService);
        C0W9Z c0w9zLIZ = null;
        StringParam stringParam = null;
        try {
            View view = this.f3411J;
            if (view != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ya__res_0x7f0a9efa);
            } else {
                textView = null;
            }
            if (iKitViewService == null) {
                kitType2 = null;
            } else {
                kitType2 = iKitViewService.getKitType();
            }
            if (kitType2 == KitType.LYNX) {
                if (textView != null) {
                    Context context = this.L;
                    if (context != null && (resources2 = context.getResources()) != null) {
                        text2 = resources2.getText(R.string.__res_0x7f1122d4);
                    } else {
                        text2 = null;
                    }
                    textView.setText(text2);
                }
            } else {
                if (iKitViewService == null) {
                    kitType3 = null;
                } else {
                    kitType3 = iKitViewService.getKitType();
                }
                if (kitType3 == KitType.WEB && textView != null) {
                    Context context2 = this.L;
                    if (context2 != null && (resources = context2.getResources()) != null) {
                        text = resources.getText(R.string.__res_0x7f1122d5);
                    } else {
                        text = null;
                    }
                    textView.setText(text);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sif.con.SifAdRootContainer", "okivc", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (iKitViewService != null) {
            kitType = iKitViewService.getKitType();
        } else {
            kitType = null;
        }
        if (kitType == KitType.WEB && (c1548490qI0 = this.F) != null) {
            Activity activity = this.K;
            if (activity != null) {
                C1544440qBT.LIZIZ(activity);
            }
            SSWebView sSWebView = this.H;
            if (sSWebView != null) {
                C1543710qAI c1543710qAI = new C1543710qAI();
                StringParam stringParam2 = c1548490qI0.LIZ;
                if (stringParam2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bundleOriginUrl");
                } else {
                    stringParam = stringParam2;
                }
                String value = stringParam.getValue();
                if (value == null) {
                    value = "";
                }
                c1543710qAI.LIZLLL = value;
                c1543710qAI.LIZIZ = c1548490qI0.LIZJ();
                c1543710qAI.LIZJ = c1548490qI0.LJIIIZ();
                c1543710qAI.LIZ = sSWebView;
                c0w9zLIZ = C1544440qBT.LIZ(c1543710qAI);
            }
            this.u1 = c0w9zLIZ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d9  */
    @Override // X.AbstractC1543270q9a, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoadModelSuccess(android.net.Uri r11, com.bytedance.ies.bullet.service.base.IKitViewService r12, com.bytedance.ies.bullet.service.schema.SchemaModelUnion r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1543290q9c.onLoadModelSuccess(android.net.Uri, com.bytedance.ies.bullet.service.base.IKitViewService, com.bytedance.ies.bullet.service.schema.SchemaModelUnion):void");
    }
}
