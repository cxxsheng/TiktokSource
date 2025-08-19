package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import com.bytedance.android.live.browser.jsbridge.newmethods.ClipScreenResultModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.share.PosterUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nid, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449680nid extends AbstractC1411370miq<C1449700nif, ClipScreenResultModel> {
    public final View a;
    public final TokenCert b = TokenCert.Companion.with("bpea-live_clipScreen_jsb_clip_screen_method");

    public C1449680nid(View view) {
        this.a = view;
    }

    public static ClipScreenResultModel LJIIIIZZ(boolean z) {
        ClipScreenResultModel.Code code;
        ClipScreenResultModel clipScreenResultModel = new ClipScreenResultModel();
        if (z) {
            code = ClipScreenResultModel.Code.Success;
        } else {
            code = ClipScreenResultModel.Code.Failed;
        }
        clipScreenResultModel.LIZIZ(code);
        clipScreenResultModel.LIZJ(new C1449710nig());
        return clipScreenResultModel;
    }

    public final void LJIIIZ(Context context, C1449700nif c1449700nif) {
        UtilityKotlinExtentionsKt.LJIIJ(0);
        PosterUtils posterUtils = PosterUtils.INSTANCE;
        View view = this.a;
        Double dLIZJ = c1449700nif.LIZJ();
        Intrinsics.checkNotNull(dLIZJ);
        int iLJIIIZ = (int) UtilityKotlinExtentionsKt.LJIIIZ((float) dLIZJ.doubleValue());
        Double dLIZLLL = c1449700nif.LIZLLL();
        Intrinsics.checkNotNull(dLIZLLL);
        int iLJIIIZ2 = (int) UtilityKotlinExtentionsKt.LJIIIZ((float) dLIZLLL.doubleValue());
        Double dLIZIZ = c1449700nif.LIZIZ();
        Intrinsics.checkNotNull(dLIZIZ);
        int iLJIIIZ3 = (int) UtilityKotlinExtentionsKt.LJIIIZ((float) dLIZIZ.doubleValue());
        Double dLIZ = c1449700nif.LIZ();
        Intrinsics.checkNotNull(dLIZ);
        Uri uriClipBitmapAndSave = posterUtils.clipBitmapAndSave(context, "clip_screen_method", view, iLJIIIZ, iLJIIIZ2, iLJIIIZ3, (int) UtilityKotlinExtentionsKt.LJIIIZ((float) dLIZ.doubleValue()));
        if (uriClipBitmapAndSave != null) {
            ClipScreenResultModel clipScreenResultModelLJIIIIZZ = LJIIIIZZ(true);
            C1449710nig c1449710nigLIZ = clipScreenResultModelLJIIIIZZ.LIZ();
            if (c1449710nigLIZ != null) {
                c1449710nigLIZ.LIZIZ(1);
                c1449710nigLIZ.LIZ(uriClipBitmapAndSave.toString());
            }
            finishWithResult(clipScreenResultModelLJIIIIZZ);
            return;
        }
        finishWithResult(LJIIIIZZ(false));
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        final C1449700nif params = (C1449700nif) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (params.LIZJ() != null && params.LIZLLL() != null && params.LIZIZ() != null && params.LIZ() != null && this.a != null) {
            final Context context2 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            TokenCert tokenCert = this.b;
            if (Build.VERSION.SDK_INT < 29 && !C197309121o.LJ(context2, "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE")) {
                Activity activityLIZ = C1295704vQ.LIZ(context2);
                SettingKey<Boolean> settingKey = C0WW3.LIZ;
                new C21244117y8(activityLIZ).LIZIZ(new InterfaceC1774330wAG() { // from class: X.0nie
                    @Override // X.InterfaceC1774330wAG
                    public final void LIZJ(String... permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        this.LIZ.LJIIIZ(context2, params);
                    }

                    @Override // X.InterfaceC1774330wAG
                    public final void LIZ(String... permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        C1449680nid c1449680nid = this.LIZ;
                        c1449680nid.getClass();
                        ClipScreenResultModel clipScreenResultModelLJIIIIZZ = C1449680nid.LJIIIIZZ(false);
                        C1449710nig c1449710nigLIZ = clipScreenResultModelLJIIIIZZ.LIZ();
                        if (c1449710nigLIZ != null) {
                            c1449710nigLIZ.LIZIZ(2);
                        }
                        c1449680nid.finishWithResult(clipScreenResultModelLJIIIIZZ);
                    }
                }, null, tokenCert, "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
                return;
            }
            LJIIIZ(context2, params);
            return;
        }
        finishWithResult(LJIIIIZZ(false));
    }
}
