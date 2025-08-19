package com.bytedance.android.live.core.utils;

import X.C1781330wLY;
import Y.AObjectS340S0200000_35;
import Y.AObjectS41S0000000_35;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.bytedance.android.live.core.utils.TTLiveFileProvider;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public class TTLiveFileProvider extends FileProvider {
    public static boolean useHostProvider;

    public static /* synthetic */ Uri lambda$getUri$2() {
        return null;
    }

    public static void initProvider(String str) {
        if (!TextUtils.isEmpty(str)) {
            useHostProvider = true;
            if (!TextUtils.isEmpty(str)) {
                C1781330wLY.LIZ = str;
            }
        }
    }

    public static Uri lambda$getUri$0(Context context, File file) {
        return C1781330wLY.LIZJ.LIZ(context, file);
    }

    public static Uri lambda$getUri$1(Context context, File file) {
        return C1781330wLY.LIZJ.LIZ(context, file);
    }

    public static /* synthetic */ CallResult lambda$getUri$3(Context context, File file, CallScope callScope) {
        callScope.on(4, new AObjectS340S0200000_35(context, file, 0));
        callScope.on(6, new AObjectS340S0200000_35(context, file, 1));
        return callScope.onDefault(new AObjectS41S0000000_35(0));
    }

    public static Uri getUri(final Context context, String str, final File file) {
        boolean zIsDouyinPreInstall;
        if (ServiceManager.getService(IHostBusiness.class) != null) {
            zIsDouyinPreInstall = ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).isDouyinPreInstall();
        } else {
            zIsDouyinPreInstall = false;
        }
        Uri uri = (Uri) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0wLZ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TTLiveFileProvider.lambda$getUri$3(context, file, (CallScope) obj);
            }
        });
        if (uri != null) {
            return uri;
        }
        if (!LiveFlavorUtils.isDylite && !zIsDouyinPreInstall) {
            return FileProvider.getUriForFile(context, str, file);
        }
        return C1781330wLY.LIZJ.LIZ(context, file);
    }
}
