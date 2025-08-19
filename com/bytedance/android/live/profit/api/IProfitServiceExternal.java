package com.bytedance.android.live.profit.api;

import X.C12M5;
import X.C2520509nU;
import X.InterfaceC1576470r18;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import io.reactivex.Single;

@ServiceLookup("com.bytedance.android.live.revenue.service.profit.ProfitServiceWrapper")
/* loaded from: classes25.dex */
public interface IProfitServiceExternal extends IService {
    InterfaceC1576470r18 getPrivilegeSlardarMonitor();

    void showVipEmojiTemplatePanel(String str, String str2);

    Single<C12M5<C2520509nU>> uploadVipCustomEmoji(int i, String str, MultipartTypedOutput multipartTypedOutput);
}
