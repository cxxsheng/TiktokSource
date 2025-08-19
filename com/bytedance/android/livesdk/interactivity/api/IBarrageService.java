package com.bytedance.android.livesdk.interactivity.api;

import X.AbstractC1760206o9;
import X.AbstractC1760306oA;
import X.C04W5;
import X.C07IN;
import X.C1598800rb9;
import X.C1607310ros;
import X.InterfaceC1092620eQj;
import X.InterfaceC1599400rc7;
import X.InterfaceC1674906aO;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import java.util.HashMap;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.BarrageService")
/* loaded from: classes34.dex */
public interface IBarrageService extends IService {
    void addBarrageToScreen(C1598800rb9 c1598800rb9);

    InterfaceC1599400rc7 createBarrageContext();

    AbstractC1760206o9<C1607310ros, Object> createShowCarnivalRedPacketEggMethod();

    AbstractC1760306oA<C07IN, Object> createShowCarnivalTrayContentMethod();

    void openPortraitSimpleBarrageSettingDialog(Context context, C04W5 c04w5);

    Class<? extends Widget> provideCarnivalManagerWidget();

    Widget provideChatCarnivalWidget();

    InterfaceC1092620eQj provideILivePreviewBarrageService();

    Widget provideLandscapeBarrageWidget();

    Widget provideLandscapeCarnivalWidget();

    Widget providePortraitBarrageWidget();

    AbsMergeWidget providePortraitSimpleBarrageWidget();

    Class<? extends AbsMergeWidget> providePortraitSimpleBarrageWidgetClass();

    InterfaceC1674906aO showLandscapeBarrageSettingDialog(Context context, DataCenter dataCenter, HashMap<String, String> map);

    void showVSLandscapeBarrageSettingDialog(Context context, DataCenter dataCenter, String str);
}
