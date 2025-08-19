package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qrI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570370qrI extends IBulletLifeCycle.Base implements InterfaceC863920Xo3 {
    public long a;
    public WeakReference<InterfaceC1570390qrK> b;

    @Override // X.InterfaceC863920Xo3
    public final void LJIJI(Context context, Aweme aweme) {
        LJJIIZI(context, aweme, null, "search");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onKitViewCreate(uri, iKitViewService);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("h5_anchor_webview_ready", MapsKt__MapsJVMKt.mapOf(new Pair("time", String.valueOf(jCurrentTimeMillis))));
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        String resFrom;
        InterfaceC1570390qrK interfaceC1570390qrK;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadUriSuccess(uri, iKitViewService);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
        WeakReference<InterfaceC1570390qrK> weakReference = this.b;
        if (weakReference != null && (interfaceC1570390qrK = weakReference.get()) != null) {
            resFrom = interfaceC1570390qrK.getResFrom();
        } else {
            resFrom = null;
        }
        boolean zAreEqual = Intrinsics.areEqual("gecko", resFrom);
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("h5_anchor_template_loaded", MapsKt__MapsKt.mapOf(new Pair("time", String.valueOf(jCurrentTimeMillis)), new Pair("is_gecko", String.valueOf(zAreEqual ? 1 : 0))));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZI(android.content.Context r8, com.ss.android.ugc.aweme.feed.model.Aweme r9, com.ss.android.ugc.aweme.feed.model.VideoItemParams r10, java.lang.String r11) {
        /*
            r7 = this;
            X.0ksc r0 = X.C1340550ksc.LIZ
            r0.getClass()
            java.lang.String r2 = X.C1340550ksc.LJFF(r9)
            r6 = 0
            if (r2 == 0) goto L5e
            java.lang.String r4 = "url"
            android.net.Uri r3 = android.net.Uri.parse(r2)     // Catch: java.lang.Exception -> L51
            if (r3 == 0) goto L5e
            java.lang.String r0 = r3.getQueryParameter(r4)     // Catch: java.lang.Exception -> L51
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L51
            if (r1 == 0) goto L5e
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()     // Catch: java.lang.Exception -> L51
            java.lang.String r5 = r0.getCurUserId()     // Catch: java.lang.Exception -> L51
            if (r5 != 0) goto L2e
            java.lang.String r0 = "odin_id"
            java.lang.String r5 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L51
        L2e:
            android.net.Uri r0 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.removeQueryParameterSafely(r3, r4)     // Catch: java.lang.Exception -> L51
            android.net.Uri$Builder r3 = r0.buildUpon()     // Catch: java.lang.Exception -> L51
            android.net.Uri$Builder r1 = r1.buildUpon()     // Catch: java.lang.Exception -> L51
            java.lang.String r0 = "aweme_uid"
            android.net.Uri$Builder r0 = r1.appendQueryParameter(r0, r5)     // Catch: java.lang.Exception -> L51
            android.net.Uri r0 = r0.build()     // Catch: java.lang.Exception -> L51
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L51
            android.net.Uri$Builder r0 = r3.appendQueryParameter(r4, r0)     // Catch: java.lang.Exception -> L51
            java.lang.String r2 = r0.toString()     // Catch: java.lang.Exception -> L51
            goto L5f
        L51:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com1.xi.xig7"
            java.lang.String r0 = "appre3p"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r3)
            goto L5f
        L5e:
            r2 = r6
        L5f:
            com.bytedance.ies.android.base.runtime.depend.IAppLogDepend r1 = X.C1544500qBZ.LIZIZ
            if (r1 == 0) goto L68
            java.lang.String r0 = "h5_anchor_entry_click"
            r1.onEventV3Map(r0, r6)
        L68:
            long r0 = java.lang.System.currentTimeMillis()
            r7.a = r0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            X.C1280460jJh.c = r0
            boolean r0 = r8 instanceof android.app.Activity
            if (r0 == 0) goto Le7
            if (r2 == 0) goto Le7
            X.0qUV r1 = new X.0qUV
            r0 = r8
            androidx.core.app.ComponentActivity r0 = (androidx.core.app.ComponentActivity) r0
            r1.<init>(r2, r0, r9)
            com.ss.android.ugc.aweme.commercialize.views.IAnchorLightWebPageViewService r0 = com.ss.android.ugc.aweme.commercialize.views.AnchorLightWebPageViewServiceImpl.LIZ()
            android.app.Activity r8 = (android.app.Activity) r8
            X.0qU7 r4 = r0.LJFF(r8, r1)
            boolean r0 = r4.s
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.commercialize.views.IAnchorLightWebPageViewService r0 = com.ss.android.ugc.aweme.commercialize.views.AnchorLightWebPageViewServiceImpl.LIZ()
            r0.LJ(r8, r1)
            r4.LIZLLL()
        L9a:
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r4)
            r7.b = r0
            r4.LIZ(r7)
            r5 = 0
            r4.setTitleBarVisible(r5)
            com.ss.android.ugc.aweme.commercialize.views.IAnchorLightWebPageViewService r0 = com.ss.android.ugc.aweme.commercialize.views.AnchorLightWebPageViewServiceImpl.LIZ()
            r0.show(r8, r11)
            com.bytedance.ies.abmock.SettingsManager r3 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.Class<com.ss.android.ugc.aweme.commercialize.xigua.AwemeToXiguaSettings$CommonConfig> r2 = com.ss.android.ugc.aweme.commercialize.xigua.AwemeToXiguaSettings.CommonConfig.class
            com.ss.android.ugc.aweme.commercialize.xigua.AwemeToXiguaSettings$CommonConfig r1 = com.ss.android.ugc.aweme.commercialize.xigua.AwemeToXiguaSettings.LIZ
            java.lang.String r0 = "aweme_to_xigua"
            java.lang.Object r0 = r3.getValueSafely(r0, r2, r1)
            com.ss.android.ugc.aweme.commercialize.xigua.AwemeToXiguaSettings$CommonConfig r0 = (com.ss.android.ugc.aweme.commercialize.xigua.AwemeToXiguaSettings.CommonConfig) r0
            if (r0 == 0) goto Lc2
            r1 = r0
        Lc2:
            boolean r0 = r1.getInteractiveOptEnabled()
            if (r0 == 0) goto Le7
            if (r10 == 0) goto Le7
            com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate r1 = r10.mContentConsumptionViewHolderDelegate
            if (r1 == 0) goto Le7
            r0 = 88
            kotlin.jvm.internal.AFLambdaS391S0000000_33 r0 = kotlin.jvm.internal.AFLambdaS391S0000000_33.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS391S0000000_33 r0 = (kotlin.jvm.internal.AFLambdaS391S0000000_33) r0
            com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener r1 = r1.getOnShowHeightChangeListener(r0)
            if (r1 == 0) goto Le7
            r4.setSheetBackgrundColor(r5)
            X.0qrJ r0 = new X.0qrJ
            r0.<init>()
            r4.setVisibleChangeListener(r0)
        Le7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1570370qrI.LJJIIZI(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.VideoItemParams, java.lang.String):void");
    }
}
