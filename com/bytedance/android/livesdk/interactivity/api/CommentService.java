package com.bytedance.android.livesdk.interactivity.api;

import X.C1428380nAH;
import X.C1575460qzV;
import X.C1576440r15;
import X.C1577650r32;
import X.C1578090r3k;
import X.C1627510sLS;
import X.C1674706aM;
import X.C1727906iw;
import X.C1728006ix;
import X.C941030aUE;
import X.InterfaceC1576960r1v;
import X.InterfaceC1576970r1w;
import X.InterfaceC1577010r20;
import X.InterfaceC1577020r21;
import X.InterfaceC1577120r2B;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1584730rES;
import X.InterfaceC1702406ep;
import X.InterfaceC945740abp;
import X.ViewOnClickListenerC1575330qzI;
import android.content.Context;
import androidx.core.util.Consumer;
import com.bytedance.android.live.base.model.message.IHotGatherMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.IChatResult;
import com.bytedance.android.livesdk.interactivity.api.comment.CommonInputParams;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AICloneConvItem;
import com.bytedance.android.livesdk.interactivity.comment.LiveInputDialogFragment;
import com.bytedance.android.livesdk.interactivity.comment.VSLandscapeCommentWidget;
import com.bytedance.android.livesdk.interactivity.comment.input.LiveCommonInputDialog;
import com.bytedance.android.livesdk.interactivity.comment.js.CommentIJavaMethod;
import com.bytedance.android.livesdk.interactivity.comment.plugin.InteractivityShareUtils;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class CommentService implements ICommentService {
    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public Class<? extends LiveRecyclableWidget> getCommentWidgetClass() {
        return ViewOnClickListenerC1575330qzI.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public Class<? extends LiveRecyclableWidget> getMediaLandScapeCommentWidgetClass() {
        return C1728006ix.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public Class<? extends LiveRecyclableWidget> getVSLandscapeCommentWidgetClass() {
        return VSLandscapeCommentWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public Class<? extends LiveRecyclableWidget> getVSSpiltLandscapeCommentWidgetClass() {
        return C1727906iw.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public InterfaceC945740abp getCommentJsFactory() {
        return new InterfaceC945740abp() { // from class: X.0r22
            @Override // X.InterfaceC945740abp
            public final Map<String, IJavaMethod> LIZ(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
                HashMap map = new HashMap();
                map.put("crossplatformComment", new CommentIJavaMethod());
                return map;
            }
        };
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public InterfaceC1584730rES createCommonInputDialog(CommonInputParams commonInputParams) {
        return LiveCommonInputDialog.newInstance(commonInputParams);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public Map<String, String> getLiveAnchorChooseButtonReportParam(String str) {
        return ((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).getLiveAnchorChooseButtonReportParam(str);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public void startInteractivityShare(C1428380nAH c1428380nAH, Consumer<Boolean> consumer) {
        InteractivityShareUtils.LIZ(c1428380nAH, consumer);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public Observable<C941030aUE<IChatResult>> sendCommentChat(IRoom iRoom, String str) {
        String commonLabels;
        if (iRoom.castToOrNull(ICommunityRoom.class) == null) {
            commonLabels = null;
        } else {
            commonLabels = ((ICommunityRoom) iRoom.castToOrNull(ICommunityRoom.class)).getCommonLabels();
        }
        return new C1576440r15(iRoom.getId(), str, 0, iRoom.getRequestId(), commonLabels, null, null).LIZ(null, null, false);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public void inputActivityEmoji(long j, String str, Map<String, String> map) {
        InterfaceC1702406ep<InterfaceC1576970r1w> interfaceC1702406epQl;
        InterfaceC1576970r1w value;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(null, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epQl = interfaceC1583400rCJLIZ.ql()) != null && (value = interfaceC1702406epQl.getValue()) != null) {
            value.inputActivityEmoji(j, str, map);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public InterfaceC1577120r2B getAIEntranceManager(C1627510sLS c1627510sLS, DataCenter dataCenter, List<AICloneConvItem> list) {
        ArrayList arrayList;
        C1577650r32 c1577650r32 = new C1577650r32(dataCenter, c1627510sLS);
        Intrinsics.checkNotNullParameter(list, "list");
        c1577650r32.g = list;
        StringBuilder sb = new StringBuilder("aiCloneList:");
        List<AICloneConvItem> list2 = c1577650r32.g;
        if (list2 != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((AICloneConvItem) it.next()).getConvItem());
            }
        } else {
            arrayList = null;
        }
        sb.append(arrayList);
        ALogger.i("AICloneTag", sb.toString());
        return c1577650r32;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public InterfaceC1577010r20 createInputDialog(C1575460qzV c1575460qzV, InterfaceC1577020r21 interfaceC1577020r21, LinkedList<IHotGatherMessage> linkedList, boolean z) {
        return LiveInputDialogFragment.newInstance(c1575460qzV, interfaceC1577020r21);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.ICommentService
    public void inputFusionEmoji(long j, String str, String str2, Map<String, String> map) {
        InterfaceC1576960r1v interfaceC1576960r1vLIZLLL = C1578090r3k.LIZLLL();
        if (interfaceC1576960r1vLIZLLL != null) {
            interfaceC1576960r1vLIZLLL.LIZLLL(j, str, str2);
        }
    }
}
