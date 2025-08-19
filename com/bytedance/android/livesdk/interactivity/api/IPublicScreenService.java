package com.bytedance.android.livesdk.interactivity.api;

import X.AbstractC1587520rIx;
import X.C1578470r4M;
import X.C1589080rLT;
import X.InterfaceC1548805v9;
import X.InterfaceC1548905vA;
import X.InterfaceC1585630rFu;
import X.InterfaceC1587000rI7;
import X.InterfaceC1588860rL7;
import X.InterfaceC1591810rPs;
import X.InterfaceC1593430rSU;
import X.InterfaceC1594660rUT;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.PublicScreenService")
/* loaded from: classes27.dex */
public interface IPublicScreenService extends IService {
    InterfaceC1548805v9 createAnchorPublicScreenConfigDialog(boolean z, Integer num);

    AbsPSHighlightComp createFastHighlightComp(String str, InterfaceC1594660rUT interfaceC1594660rUT, Context context, DataCenter dataCenter, Function1<? super C1589080rLT, Unit> function1);

    View createFloatTextMessageView(DataCenter dataCenter, Context context, boolean z);

    View createFloatTextMessageView(DataCenter dataCenter, Context context, boolean z, boolean z2, Function1<? super List<? extends AbstractC1587520rIx<?>>, Unit> function1);

    InterfaceC1593430rSU createIInteractUIDelegate(InterfaceC1591810rPs interfaceC1591810rPs, DataCenter dataCenter);

    View createMessageViewInPSOperatePanel(Context context, C1578470r4M c1578470r4M);

    InterfaceC1587000rI7 createPSAudienceOperateManager(MiddlewareRoomContext middlewareRoomContext);

    InterfaceC1588860rL7<AbstractC1587520rIx<?>> createPublicScreenProcessor();

    InterfaceC1548905vA createPublicScreenStyleSettingDialog(DataCenter dataCenter, String str);

    void destroyAll();

    Class<? extends LiveRecyclableWidget> getLandscapePublicScreenService();

    AbstractC1587520rIx<?> getTextMessage(IBaseLiveMessage iBaseLiveMessage, MessageSceneType messageSceneType);

    Class<? extends LiveRecyclableWidget> getTextWidget(DataCenter dataCenter);

    Integer getVSMessageBackgroundColor();

    void loadPubicScreenPlugins(InterfaceC1585630rFu interfaceC1585630rFu, DataCenter dataCenter, InterfaceC1591810rPs interfaceC1591810rPs, Context context);

    void renderLiveMessageWithPublicScreenProcessor(IBaseLiveMessage iBaseLiveMessage, NoMoreSpaceTextView noMoreSpaceTextView, InterfaceC1588860rL7<AbstractC1587520rIx<?>> interfaceC1588860rL7);

    void showPicPreviewDialogFragment(String str, Context context);
}
