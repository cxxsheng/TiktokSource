package com.bytedance.android.live.broadcast.jsb;

import X.C1421590mzK;
import X.C1441190nUw;
import X.C1627510sLS;
import X.C183P;
import X.InterfaceC1485280oe3;
import X.InterfaceC1616790s4A;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.ChooseLimitUserRootFragment;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.OpenLiveVisiblePageSchemaModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenLiveVisiblePageActionHandler implements IBaseSchemaHandler<OpenLiveVisiblePageSchemaModel> {
    public static final C1421590mzK Companion = new Object() { // from class: X.0mzK
    };
    public Disposable disposable;

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host;
        if (uri != null && (host = uri.getHost()) != null) {
            return host.equals("webcast_open_live_visible_page");
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logVisibleSettingToastShow(com.bytedance.android.live.base.model.user.IUser r6, java.lang.String r7) {
        /*
            r5 = this;
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            if (r6 == 0) goto Ld
            java.lang.String r1 = r6.getIdString()
            if (r1 != 0) goto Lf
        Ld:
            java.lang.String r1 = "0"
        Lf:
            java.lang.String r0 = "anchor_id"
            r4.put(r0, r1)
            r0 = 11
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            boolean r0 = r6 instanceof com.bytedance.android.live.base.model.user.User
            if (r0 == 0) goto L46
            com.bytedance.android.live.base.model.user.User r6 = (com.bytedance.android.live.base.model.user.User) r6
        L20:
            r3 = 0
            if (r6 == 0) goto L44
            int r1 = r6.getSecret()
            r0 = 1
            if (r1 != r0) goto L44
        L2a:
            java.lang.String r1 = com.bytedance.android.live.broadcast.api.model.StartLiveVisibilityRange.LIZIZ(r2, r0)
            java.lang.String r0 = "visible_range"
            r4.put(r0, r1)
            java.lang.String r0 = "toast_text"
            r4.put(r0, r7)
            com.bytedance.android.livesdk.log.ILiveLogger r2 = X.C2359291HGy.LIZLLL()
            java.lang.String r1 = "livesdk_live_visible_range_setting_submit"
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r2.sendLog(r1, r4, r0)
            return
        L44:
            r0 = 0
            goto L2a
        L46:
            r6 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.jsb.OpenLiveVisiblePageActionHandler.logVisibleSettingToastShow(com.bytedance.android.live.base.model.user.IUser, java.lang.String):void");
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, OpenLiveVisiblePageSchemaModel openLiveVisiblePageSchemaModel) {
        boolean z;
        StartLiveVisibilityContext startLiveVisibilityContext;
        FragmentActivity fragmentActivity;
        IUser currentUser;
        String scene;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4AMl1;
        PublishSubject publishSubjectOnEvent;
        FragmentActivity fragmentActivity2;
        FragmentManager supportFragmentManager;
        User user;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open live visible page, ");
        sb.append(openLiveVisiblePageSchemaModel);
        ALogger.i("OpenLiveVisiblePageActionHandler", StringBuilderCache.release(sb));
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        boolean z2 = false;
        if (iHostBusiness != null && iHostBusiness.usingVideoRecordFragment()) {
            z = true;
        } else {
            z = false;
        }
        Disposable disposableSubscribe = null;
        if (z) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(StartLiveVisibilityContext.class);
            if (!(c1627510sLSLJFF instanceof StartLiveVisibilityContext)) {
                c1627510sLSLJFF = null;
            }
            startLiveVisibilityContext = (StartLiveVisibilityContext) c1627510sLSLJFF;
        } else if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            startLiveVisibilityContext = (StartLiveVisibilityContext) C183P.LIZJ(fragmentActivity, null).LIZ(StartLiveVisibilityContext.class);
        } else {
            startLiveVisibilityContext = null;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        if (startLiveVisibilityContext != null) {
            startLiveVisibilityContext.El1();
        }
        if (openLiveVisiblePageSchemaModel != null) {
            scene = openLiveVisiblePageSchemaModel.getScene();
        } else {
            scene = null;
        }
        if (Intrinsics.areEqual(scene, "try")) {
            C1441190nUw c1441190nUw = ChooseLimitUserRootFragment.Companion;
            if ((currentUser instanceof User) && (user = (User) currentUser) != null && user.getSecret() == 1) {
                z2 = true;
            }
            c1441190nUw.getClass();
            ChooseLimitUserRootFragment chooseLimitUserRootFragmentLIZ = C1441190nUw.LIZ(startLiveVisibilityContext, NitaOptAB.OPEN_ALL, z2, null);
            if ((context instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity2.getSupportFragmentManager()) != null) {
                chooseLimitUserRootFragmentLIZ.show(supportFragmentManager, "OpenLiveVisiblePageActionHandler");
            }
            if (startLiveVisibilityContext != null && (interfaceC1616790s4AMl1 = startLiveVisibilityContext.ml1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AMl1.onEvent()) != null) {
                disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, currentUser, 16), 96));
            }
            this.disposable = disposableSubscribe;
        }
        return true;
    }
}
