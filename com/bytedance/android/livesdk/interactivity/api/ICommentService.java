package com.bytedance.android.livesdk.interactivity.api;

import X.C1428380nAH;
import X.C1575460qzV;
import X.C1627510sLS;
import X.C941030aUE;
import X.InterfaceC1577010r20;
import X.InterfaceC1577020r21;
import X.InterfaceC1577120r2B;
import X.InterfaceC1584730rES;
import X.InterfaceC945740abp;
import androidx.core.util.Consumer;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.message.IHotGatherMessage;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.model.IChatResult;
import com.bytedance.android.livesdk.interactivity.api.comment.CommonInputParams;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AICloneConvItem;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.CommentService")
/* loaded from: classes27.dex */
public interface ICommentService extends IService {
    InterfaceC1584730rES createCommonInputDialog(CommonInputParams commonInputParams);

    InterfaceC1577010r20 createInputDialog(C1575460qzV c1575460qzV, InterfaceC1577020r21 interfaceC1577020r21, LinkedList<IHotGatherMessage> linkedList, boolean z);

    InterfaceC1577120r2B getAIEntranceManager(C1627510sLS c1627510sLS, DataCenter dataCenter, List<AICloneConvItem> list);

    InterfaceC945740abp getCommentJsFactory();

    Class<? extends LiveRecyclableWidget> getCommentWidgetClass();

    Map<String, String> getLiveAnchorChooseButtonReportParam(String str);

    Class<? extends LiveRecyclableWidget> getMediaLandScapeCommentWidgetClass();

    Class<? extends LiveRecyclableWidget> getVSLandscapeCommentWidgetClass();

    Class<? extends LiveRecyclableWidget> getVSSpiltLandscapeCommentWidgetClass();

    void inputActivityEmoji(long j, String str, Map<String, String> map);

    void inputFusionEmoji(long j, String str, String str2, Map<String, String> map);

    Observable<C941030aUE<IChatResult>> sendCommentChat(IRoom iRoom, String str);

    void startInteractivityShare(C1428380nAH c1428380nAH, Consumer<Boolean> consumer);
}
