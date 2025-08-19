package com.bytedance.android.live.soloktv;

import X.C652510Pbq;
import X.C653560PdX;
import X.C653580PdZ;
import X.C654040PeJ;
import X.InterfaceC1162704Zy;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.soloktv.util.SoloKtvSettingHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class SoloKtvService implements ISoloKtvService {
    public SoloKtvService() {
        ServiceManager.registerService(ISoloKtvService.class, this);
    }

    @Override // com.bytedance.android.live.soloktv.ISoloKtvService, com.bytedance.android.live.soloktv.IPlatformSoloKtvService
    public boolean isInSoloKtvPage() {
        Integer value;
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1 = C652510Pbq.LIZ().dl1();
        if (interfaceC1162704ZyDl1 == null || (value = interfaceC1162704ZyDl1.getValue()) == null || value.intValue() <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.soloktv.ISoloKtvService, com.bytedance.android.live.soloktv.IPlatformSoloKtvService
    public void onGuestLinkPermit() {
        int iIntValue;
        Integer value;
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1 = C652510Pbq.LIZ().dl1();
        if (interfaceC1162704ZyDl1 != null && (value = interfaceC1162704ZyDl1.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        if (((Boolean) SoloKtvSettingHelper.LIZJ.getValue()).booleanValue()) {
            if (iIntValue > 0) {
                C653560PdX c653560PdX = C653560PdX.LIZ;
                ActivityUtil.LIZ.getClass();
                Activity activityLIZLLL = ActivityUtil.LIZLLL();
                c653560PdX.getClass();
                if (!C653560PdX.LJII(activityLIZLLL)) {
                    ToastUtil.centerToast(R.string.__res_0x7f11af9e);
                }
            }
        } else if (iIntValue > 0) {
            ToastUtil.centerToast(R.string.__res_0x7f11af9e);
        }
        RxBus.LIZJ().LIZ(C654040PeJ.LIZ);
    }

    @Override // com.bytedance.android.live.soloktv.ISoloKtvService
    public void enterSoloKtvMainActivity(Context context, String str, Long l, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) SoloKtvActivity.class);
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("source", str);
        }
        if (l != null) {
            bundle.putLong("song_id", l.longValue());
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
        }
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
