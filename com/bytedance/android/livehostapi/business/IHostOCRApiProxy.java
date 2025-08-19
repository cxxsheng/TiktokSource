package com.bytedance.android.livehostapi.business;

import X.InterfaceC1416040mqN;
import X.InterfaceC1416170mqa;
import X.InterfaceC1416230mqg;
import X.InterfaceC1416620mrJ;
import X.InterfaceC1416750mrW;
import X.InterfaceC2219301Bmn;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bytedance.android.live.base.IService;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface IHostOCRApiProxy extends IService, InterfaceC1416230mqg, InterfaceC1416170mqa {

    public interface ICertDialogDependProxy {
        ICertLoadingDialogProxy showloading(Context context, String str);
    }

    /* loaded from: classes43.dex */
    public interface ICertLoadingDialogProxy {
        void dismiss();

        void show();
    }

    /* loaded from: classes43.dex */
    public interface PermissionCallbackProxy {
        void onRequest(boolean z);
    }

    JSONObject convertOCRData(Context context, int i, String str, int i2, int i3);

    void doOCRDetect(Context context, String str, int i, HashMap<String, String> map, InterfaceC1416620mrJ interfaceC1416620mrJ);

    void enableBoe(boolean z);

    Intent getTakeOCRPhotoIntent(Activity activity, String str);

    /* synthetic */ boolean isSDKReady();

    void keepUriPhoto(Context context, String str, Uri uri);

    void setTheme(HashMap<String, Object> map);

    void startBytedCert(Activity activity, HashMap<String, String> map, InterfaceC1416750mrW interfaceC1416750mrW);

    void startFaceLiveness(Context context, Drawable drawable, Drawable drawable2, HashMap<String, String> map, ICertDialogDependProxy iCertDialogDependProxy, InterfaceC1416040mqN interfaceC1416040mqN);

    void startFaceLiveness(Context context, HashMap<String, String> map, String str, String str2, InterfaceC1416040mqN interfaceC1416040mqN);

    boolean startTakeOCRPhoto(Activity activity, String str, int i, PermissionCallbackProxy permissionCallbackProxy);

    /* synthetic */ void tryPreload(Context context, boolean z, InterfaceC2219301Bmn interfaceC2219301Bmn);
}
