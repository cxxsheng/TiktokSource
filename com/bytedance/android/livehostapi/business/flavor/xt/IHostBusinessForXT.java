package com.bytedance.android.livehostapi.business.flavor.xt;

import X.C15BK;
import X.C15BR;
import X.C15BS;
import X.C15BU;
import X.C15BW;
import android.app.Dialog;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.business.depend.floatwindow.FloatWindowContext;

/* loaded from: classes38.dex */
public interface IHostBusinessForXT extends IService, C15BR {
    boolean hasFloatWindowPermission();

    void openTaobaoApp(Context context, String str, C15BK c15bk);

    void requestForShoppingAccess(Context context, String str);

    Dialog showDialog(Context context, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, C15BS c15bs, CharSequence charSequence4, C15BS c15bs2, C15BU c15bu);

    void showToutiaoFloatWindow(FloatWindowContext floatWindowContext, C15BW c15bw);

    boolean tryOpenAdByOpenUrl(Context context, long j, String str, String str2);
}
