package com.bytedance.android.gamecp.host_api.business;

import X.C12CX;
import X.C1919160zvr;
import X.C19630011kN;
import X.C19716211yH;
import X.C19716311yI;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import com.bytedance.android.gamecp.host_api.service.IBaseHostService;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IHostBusiness extends IBaseHostService {
    void LIZLLL();

    void LJ(Activity activity, String str);

    void LJII(Activity activity, C12CX c12cx, Map<String, String> map);

    Dialog LJIIJJI(Context context, String str, CharSequence charSequence, String str2, DialogInterface.OnClickListener onClickListener, String str3, DialogInterface.OnClickListener onClickListener2);

    void LJIILL(Context context);

    void LJJLI(String str, C1919160zvr c1919160zvr, C19630011kN c19630011kN);

    void LJJZZI(Context context, JSONObject jSONObject, C19716311yI c19716311yI);

    void LLILIL(Context context, JSONObject jSONObject, C19716211yH c19716211yH);

    boolean hasToolbarShow();

    boolean isEnablePersonalRecommend();

    boolean isSideBarPageInMain();

    void preloadMiniApp(String str);

    void registerEvent(String str);

    void showCloudGameIconAnim(String str, Bitmap bitmap, Map<String, String> map);
}
