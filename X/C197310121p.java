package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.gamecp.common.setting.LiveInfraSettingKeys;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.121p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197310121p extends AbstractC197420125v {
    public static final TokenCert c = TokenCert.Companion.with("bpea-gmcp_xplay_support_camera_and_album");

    @Override // X.AbstractC197420125v
    public final void LJFF() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C197310121p(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
    }

    public static C837280WmB LJIIJ(Context context, String str) {
        if (context == null) {
            return null;
        }
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1135b3);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
        String strLJIIJJI = C826900WPd.LJIIJJI(R.string.__res_0x7f1135b2, C197308121n.LIZ(context, str));
        Intrinsics.checkNotNullExpressionValue(strLJIIJJI, "getString(...)");
        return new C837280WmB(strLJIIJ, strLJIIJJI);
    }

    @Override // X.AbstractC197420125v
    public final void LJII(Integer num, String str, boolean z) {
        InterfaceC197421125w interfaceC197421125w;
        if (z && (interfaceC197421125w = this.a.LIZ) != null) {
            final Context context = interfaceC197421125w.context();
            IXPlayApiForLive iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF();
            if (iXPlayApiForLiveLJFF != null) {
                iXPlayApiForLiveLJFF.setPermissionDelegate(new IXPlayApiForLive.CloudGamePermissionDelegate() { // from class: X.121q
                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.CloudGamePermissionDelegate
                    public final void onRequestCameraPermission(int i, Function1<? super Boolean, Unit> requestResultListener) throws NoSuchFieldException {
                        C837280WmB c837280WmBLJIIJ;
                        Intrinsics.checkNotNullParameter(requestResultListener, "requestResultListener");
                        if (i == 4) {
                            String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f11347b);
                            Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
                            String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f11347a);
                            Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "getString(...)");
                            c837280WmBLJIIJ = new C837280WmB(strLJIIJ, strLJIIJ2);
                        } else {
                            C197310121p c197310121p = this.LIZ;
                            Context context2 = context;
                            c197310121p.getClass();
                            c837280WmBLJIIJ = C197310121p.LJIIJ(context2, "android.permission.CAMERA");
                        }
                        this.LIZ.LJIIJJI(requestResultListener, C197310121p.c, c837280WmBLJIIJ, "android.permission.CAMERA");
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.CloudGamePermissionDelegate
                    public final void onRequestReadPermission(int i, Function1<? super Boolean, Unit> requestResultListener) throws NoSuchFieldException {
                        C837280WmB c837280WmBLJIIJ;
                        Intrinsics.checkNotNullParameter(requestResultListener, "requestResultListener");
                        if (i == 0) {
                            String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f11350a);
                            Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
                            String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f113509);
                            Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "getString(...)");
                            c837280WmBLJIIJ = new C837280WmB(strLJIIJ, strLJIIJ2);
                        } else {
                            C197310121p c197310121p = this.LIZ;
                            Context context2 = context;
                            c197310121p.getClass();
                            c837280WmBLJIIJ = C197310121p.LJIIJ(context2, "android.permission.READ_EXTERNAL_STORAGE");
                        }
                        this.LIZ.LJIIJJI(requestResultListener, C197310121p.c, c837280WmBLJIIJ, "android.permission.READ_EXTERNAL_STORAGE");
                    }

                    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.CloudGamePermissionDelegate
                    public final void onRequestWritePermission(int i, Function1<? super Boolean, Unit> requestResultListener) throws NoSuchFieldException {
                        C837280WmB c837280WmBLJIIJ;
                        Intrinsics.checkNotNullParameter(requestResultListener, "requestResultListener");
                        if (i == 2) {
                            String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f113497);
                            Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
                            String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f113496);
                            Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "getString(...)");
                            c837280WmBLJIIJ = new C837280WmB(strLJIIJ, strLJIIJ2);
                        } else {
                            C197310121p c197310121p = this.LIZ;
                            Context context2 = context;
                            c197310121p.getClass();
                            c837280WmBLJIIJ = C197310121p.LJIIJ(context2, "android.permission.WRITE_EXTERNAL_STORAGE");
                        }
                        this.LIZ.LJIIJJI(requestResultListener, C197310121p.c, c837280WmBLJIIJ, "android.permission.WRITE_EXTERNAL_STORAGE");
                    }
                });
            }
        }
    }

    public final void LJIIJJI(final Function1<? super Boolean, Unit> function1, TokenCert tokenCert, C0WW6 c0ww6, final String str) throws NoSuchFieldException {
        Activity activity;
        boolean zLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request permission: ");
        sb.append(str);
        C197347123a.LIZLLL("CloudGamePermissionHelper", StringBuilderCache.release(sb));
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        Context context = null;
        if (interfaceC197421125w != null) {
            context = interfaceC197421125w.context();
        }
        if ((context instanceof Activity) && (activity = (Activity) context) != null && c0ww6 != null) {
            if (Intrinsics.areEqual(str, "android.permission.CAMERA")) {
                if (LiveInfraSettingKeys.LIVE_EZPERMISSION_QUERY.getValue().booleanValue() && !C936210aMS.LIZ()) {
                    zLIZJ = HostProxy.getHostService().getHostAction().isGranted(activity, "android.permission.CAMERA");
                } else {
                    Map<String, InterfaceC1791350wbi> map = C1791320wbf.LIZIZ;
                    if (!C1791360wbj.LIZ.LIZIZ()) {
                        zLIZJ = C19591111e6.LJ(activity, "android.permission.CAMERA");
                    } else {
                        zLIZJ = C1776950wEU.LIZIZ(tokenCert);
                    }
                }
            } else if (Intrinsics.areEqual(str, "android.permission.RECORD_AUDIO")) {
                if (LiveInfraSettingKeys.LIVE_EZPERMISSION_QUERY.getValue().booleanValue() && !C936210aMS.LIZ()) {
                    zLIZJ = HostProxy.getHostService().getHostAction().isGranted(activity, "android.permission.RECORD_AUDIO");
                } else {
                    Map<String, InterfaceC1791350wbi> map2 = C1791320wbf.LIZIZ;
                    if (!C1791360wbj.LIZ.LIZIZ()) {
                        zLIZJ = C19591111e6.LJ(activity, "android.permission.RECORD_AUDIO");
                    } else {
                        zLIZJ = C1777010wEa.LIZIZ(tokenCert);
                    }
                }
            } else {
                zLIZJ = C197308121n.LIZJ(activity, str);
            }
            if (zLIZJ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("already have permission: ");
                sb2.append(str);
                C197347123a.LIZLLL("CloudGamePermissionHelper", StringBuilderCache.release(sb2));
                function1.invoke(Boolean.TRUE);
                return;
            }
            TokenCert tokenCert2 = C828650WVw.LIZ;
            C19717611yV c19717611yV = new C19717611yV(activity);
            c19717611yV.LIZJ = c0ww6;
            c19717611yV.LIZ(new InterfaceC2273531Ds4() { // from class: X.0Ud3
                @Override // X.InterfaceC2273531Ds4
                public final void LIZ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("permission deny: ");
                    sb3.append(str);
                    C197347123a.LIZLLL("CloudGamePermissionHelper", StringBuilderCache.release(sb3));
                    function1.invoke(Boolean.FALSE);
                }

                @Override // X.InterfaceC2273531Ds4
                public final void LIZJ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("permission grant: ");
                    sb3.append(str);
                    C197347123a.LIZLLL("CloudGamePermissionHelper", StringBuilderCache.release(sb3));
                    function1.invoke(Boolean.TRUE);
                }
            }, tokenCert, str);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("dialoga is null: ");
        sb3.append(c0ww6);
        sb3.append(" or activity is null, fail to request permission: ");
        sb3.append(str);
        C197347123a.LIZLLL("CloudGamePermissionHelper", StringBuilderCache.release(sb3));
        function1.invoke(Boolean.FALSE);
    }
}
