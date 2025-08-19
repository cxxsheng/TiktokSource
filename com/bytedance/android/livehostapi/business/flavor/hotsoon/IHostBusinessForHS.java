package com.bytedance.android.livehostapi.business.flavor.hotsoon;

import X.C15BK;
import X.C15BR;
import X.InterfaceC808780VhJ;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;

/* loaded from: classes38.dex */
public interface IHostBusinessForHS extends IService, C15BR {
    boolean isEnablePersonalRecommend();

    void openLiveCommonVerifyActivity(Context context, Intent intent);

    void openTaobaoApp(Context context, String str, C15BK c15bk);

    void openVideoDetailPage(String str, String str2);

    void requestForShoppingAccess(Context context, String str);

    void showVcdContentGrant(FragmentActivity fragmentActivity, String str, String str2, InterfaceC808780VhJ interfaceC808780VhJ);

    void showVcdRelationshipGrant(FragmentActivity fragmentActivity, String str, String str2, InterfaceC808780VhJ interfaceC808780VhJ);

    boolean tryOpenAdByOpenUrl(Context context, long j, String str, String str2);
}
