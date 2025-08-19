package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.router.RouterService;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.feed.danmaku.setting.DanmakuReportSchemaSetting;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wdy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832190Wdy {
    public static C0WYE LIZIZ;
    public static final C832190Wdy LIZ = new C832190Wdy();
    public static WeakReference<InterfaceC832170Wdw> LIZJ = new WeakReference<>(null);
    public static final C832160Wdv LIZLLL = new JsEventSubscriber() { // from class: X.0Wdv
        /* JADX WARN: Removed duplicated region for block: B:10:0x0024 A[PHI: r2
          0x0024: PHI (r2v5 java.lang.String) = (r2v0 java.lang.String), (r2v6 java.lang.String) binds: [B:7:0x001a, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00a5  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x0104  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0119  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x014a  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x014c  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x014f  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x0152  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x015e  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001c A[PHI: r2
          0x001c: PHI (r2v6 java.lang.String) = (r2v0 java.lang.String), (r2v7 java.lang.String) binds: [B:7:0x001a, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r22) {
            /*
                Method dump skipped, instructions count: 356
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C832160Wdv.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
        }
    };

    public static void LIZ(final FragmentActivity fragmentActivity, C0WYE c0wye, final InterfaceC832170Wdw interfaceC832170Wdw) {
        Uri uriBuild;
        LIZIZ = c0wye;
        LIZJ = new WeakReference<>(interfaceC832170Wdw);
        String str = c0wye.LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = c0wye.LIZLLL;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = c0wye.LJ;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = c0wye.LJI;
        if (str5 != null) {
            str2 = str5;
        }
        Integer num = c0wye.LJII;
        String string = Uri.parse(DanmakuReportSchemaSetting.LIZIZ).buildUpon().appendQueryParameter("report_type", "danmu").appendQueryParameter("enter_from", str).appendQueryParameter("object_id", str3).appendQueryParameter("owner_id", str4).appendQueryParameter("hide_nav_bar", ProfileManager.VERSION).appendQueryParameter("content_text", str2).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (num != null && num.intValue() == 2) {
            uriBuild = Uri.parse(DanmakuReportSchemaSetting.LIZLLL).buildUpon().appendQueryParameter("url", string).build();
        } else if (num != null) {
            if (num.intValue() == 1) {
                Uri.Builder builderAppendQueryParameter = Uri.parse(DanmakuReportSchemaSetting.LIZJ).buildUpon().appendQueryParameter("url", string);
                if (C830540WbJ.LIZ()) {
                    builderAppendQueryParameter.appendQueryParameter("mask_color", "57000000");
                }
                uriBuild = builderAppendQueryParameter.build();
            } else if (num.intValue() == 3) {
                Uri.Builder builderAppendQueryParameter2 = Uri.parse(DanmakuReportSchemaSetting.LJ).buildUpon().appendQueryParameter("url", string);
                if (C830540WbJ.LIZ()) {
                    builderAppendQueryParameter2.appendQueryParameter("mask_color", "57000000");
                }
                uriBuild = builderAppendQueryParameter2.build();
            } else {
                return;
            }
        } else {
            return;
        }
        if (uriBuild == null || fragmentActivity == null) {
            return;
        }
        RouterService routerService = (RouterService) StandardServiceManager.INSTANCE.get(RouterService.class);
        if (routerService != null) {
            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
            routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0Wdx
                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onClose(IBulletUIComponent component) {
                    Integer num2;
                    Integer num3;
                    FragmentActivity fragmentActivity2;
                    Intrinsics.checkNotNullParameter(component, "component");
                    InterfaceC832170Wdw interfaceC832170Wdw2 = interfaceC832170Wdw;
                    if (interfaceC832170Wdw2 != null) {
                        interfaceC832170Wdw2.LIZIZ();
                    }
                    C832190Wdy c832190Wdy = C832190Wdy.LIZ;
                    Context context = fragmentActivity;
                    C0WYE c0wye2 = C832190Wdy.LIZIZ;
                    if (c0wye2 != null && (num3 = c0wye2.LJII) != null && num3.intValue() == 2) {
                        Activity activityLIZ = C0WV8.LIZ(context);
                        if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) activityLIZ) != null) {
                            C830390Wb4.LIZ(fragmentActivity2).c.postValue(Boolean.FALSE);
                        }
                    } else {
                        C0WYE c0wye3 = C832190Wdy.LIZIZ;
                        if (c0wye3 != null && (num2 = c0wye3.LJII) != null && num2.intValue() == 1) {
                            DialogShowingManager.Companion.getInstance(context).setDanmakuReportPanelShowing(false);
                        }
                    }
                    EventCenter.unregisterJsEventSubscriber("report_result", C832190Wdy.LIZLLL);
                }

                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onOpen(IBulletUIComponent component) {
                    Integer num2;
                    Integer num3;
                    FragmentActivity fragmentActivity2;
                    Intrinsics.checkNotNullParameter(component, "component");
                    InterfaceC832170Wdw interfaceC832170Wdw2 = interfaceC832170Wdw;
                    if (interfaceC832170Wdw2 != null) {
                        interfaceC832170Wdw2.LIZJ();
                    }
                    C832190Wdy c832190Wdy = C832190Wdy.LIZ;
                    Context context = fragmentActivity;
                    C0WYE c0wye2 = C832190Wdy.LIZIZ;
                    if (c0wye2 != null && (num3 = c0wye2.LJII) != null && num3.intValue() == 2) {
                        Activity activityLIZ = C0WV8.LIZ(context);
                        if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) activityLIZ) != null) {
                            C830390Wb4.LIZ(fragmentActivity2).c.postValue(Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    C0WYE c0wye3 = C832190Wdy.LIZIZ;
                    if (c0wye3 == null || (num2 = c0wye3.LJII) == null || num2.intValue() != 1) {
                        return;
                    }
                    DialogShowingManager.Companion.getInstance(context).setDanmakuReportPanelShowing(true);
                }
            });
            routerService.open(fragmentActivity, uriBuild, routerOpenConfig);
        }
        EventCenter.registerJsEventSubscriber("report_result", LIZLLL);
    }
}
