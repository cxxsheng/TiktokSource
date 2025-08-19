package X;

import android.text.TextUtils;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.goldbooster.ExtKt;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0fnL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145080fnL {
    public final PopupStruct LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final ArrayList<String> LIZLLL;

    public static boolean LIZIZ(String str) {
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
            return false;
        }
        return true;
    }

    public final void LIZ(final int i) {
        if (i >= this.LIZLLL.size()) {
            ExtKt.LJ(this.LIZIZ);
            return;
        }
        String str = this.LIZLLL.get(i);
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        String str2 = str;
        if (!TextUtils.isEmpty(FrescoHelper.getImageFilePath(str2))) {
            LIZ(i + 1);
        } else {
            FrescoHelper.LJIJI(str2, new BaseRequestListener() { // from class: X.0fnN
                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestCancellation(String str3) {
                    ExtKt.LJ(this.LIZ.LIZJ);
                    IGoldBoosterDialog iGoldBoosterDialogLIZ = GoldBoosterDialogDowngradeImpl.LIZ();
                    PopType popType = PopType.POP_TYPE_DYNAMIC;
                    String key = this.LIZ.LIZ.getKey();
                    if (key == null) {
                        key = "";
                    }
                    iGoldBoosterDialogLIZ.mobResourceFailureEvent("request_cancel", "img", new C0WJ2(popType, key, -1));
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestSuccess(ImageRequest imageRequest, String str3, boolean z) {
                    this.LIZ.LIZ(i + 1);
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestFailure(ImageRequest imageRequest, String str3, Throwable th, boolean z) {
                    ExtKt.LJ(this.LIZ.LIZJ);
                    IGoldBoosterDialog iGoldBoosterDialogLIZ = GoldBoosterDialogDowngradeImpl.LIZ();
                    PopType popType = PopType.POP_TYPE_DYNAMIC;
                    String key = this.LIZ.LIZ.getKey();
                    if (key == null) {
                        key = "";
                    }
                    iGoldBoosterDialogLIZ.mobResourceFailureEvent("request_failure", "img", new C0WJ2(popType, key, -1));
                }
            });
        }
    }

    public C1145080fnL(PopupStruct popup, Function0<Unit> onSuccess, Function0<Unit> onFailed) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        this.LIZ = popup;
        this.LIZIZ = onSuccess;
        this.LIZJ = onFailed;
        this.LIZLLL = new ArrayList<>();
        new AtomicInteger();
    }
}
