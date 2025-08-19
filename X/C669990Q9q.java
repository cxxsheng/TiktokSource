package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.share.PosterUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.manager.TimonMediaInternal;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS134S0400000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C669990Q9q {
    public boolean LIZ;

    public final void LIZIZ(Context context, Bitmap bitmap, C0C3W c0c3w) {
        boolean z = true;
        this.LIZ = true;
        String strSaveImg = PosterUtils.saveImg(context, bitmap, "adventure");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("savePic imgPath: ");
        sb.append(strSaveImg);
        ALogger.i("CaptureLynxCardManager", StringBuilderCache.release(sb));
        if (strSaveImg.length() != 0) {
            z = false;
        }
        if (z) {
            UpdateLinkmicStatusResultModel.Code code = UpdateLinkmicStatusResultModel.Code.Failed;
            String string = context.getResources().getString(R.string.__res_0x7f11ae78);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c0c3w.LIZ(code, string, null);
        } else {
            UpdateLinkmicStatusResultModel.Code code2 = UpdateLinkmicStatusResultModel.Code.Success;
            String string2 = context.getResources().getString(R.string.__res_0x7f11ae7a);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c0c3w.LIZ(code2, string2, null);
        }
        this.LIZ = false;
    }

    public final void LIZ(View view, String str, final C0Q39 callback) {
        View viewFindViewByName;
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("captureCardView viewName: ");
        sb.append(str);
        ALogger.i("CaptureLynxCardManager", StringBuilderCache.release(sb));
        if (view != null && (view instanceof LynxView)) {
            if (str != null && str.length() != 0) {
                viewFindViewByName = ((LynxView) view).findViewByName(str);
            } else {
                viewFindViewByName = view;
            }
            if (viewFindViewByName != null) {
                viewFindViewByName.setDrawingCacheEnabled(true);
                viewFindViewByName.buildDrawingCache();
                final Bitmap drawingCache = viewFindViewByName.getDrawingCache();
                if (drawingCache != null) {
                    final Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (!this.LIZ) {
                        if (((Boolean) C0Q6W.K.getValue(null, C0Q6W.LIZ[268])).booleanValue()) {
                            Activity activityLIZ = C1295704vQ.LIZ(context);
                            if (activityLIZ != null) {
                                TimonMedia.withWritePermission(activityLIZ, new TimonMedia.ExtraInfo("bpea-live_CaptureLynxCardManager_doSavePicBefore", true, true, null, false), TimonMediaInternal.LIZIZ.getNO_OP_CALLBACK$permission_keeper_storage_release(), new ALambdaS134S0400000_15(this, context, drawingCache, callback, 0));
                                return;
                            }
                            return;
                        }
                        Activity activityLIZ2 = C1295704vQ.LIZ(context);
                        SettingKey<Boolean> settingKey = C0WW3.LIZ;
                        new C21244117y8(activityLIZ2).LIZJ(new InterfaceC1774330wAG() { // from class: X.0Q9p
                            @Override // X.InterfaceC1774330wAG
                            public final void LIZ(String... permissions) throws Resources.NotFoundException {
                                Intrinsics.checkNotNullParameter(permissions, "permissions");
                                C0C3W c0c3w = callback;
                                UpdateLinkmicStatusResultModel.Code code = UpdateLinkmicStatusResultModel.Code.Failed;
                                String string = context.getResources().getString(R.string.__res_0x7f11ae79);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                c0c3w.LIZ(code, string, null);
                            }

                            @Override // X.InterfaceC1774330wAG
                            public final void LIZJ(String... permissions) {
                                Intrinsics.checkNotNullParameter(permissions, "permissions");
                                this.LIZ.LIZIZ(context, drawingCache, callback);
                            }
                        }, "android.permission.WRITE_EXTERNAL_STORAGE");
                    }
                }
            }
        }
    }
}
