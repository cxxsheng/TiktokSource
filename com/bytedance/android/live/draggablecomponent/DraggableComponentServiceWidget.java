package com.bytedance.android.live.draggablecomponent;

import X.C052F;
import X.C06O6;
import X.C06O9;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes34.dex */
public final class DraggableComponentServiceWidget extends RoomRecyclableWidget implements C06O9 {
    public DraggableComponentPresenter a;
    public final Map<C052F, C06O6> b = new LinkedHashMap();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        DraggableComponentPresenter draggableComponentPresenter = this.a;
        if (draggableComponentPresenter != null) {
            draggableComponentPresenter.detachView();
        }
        ((LinkedHashMap) this.b).clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        DraggableComponentPresenter draggableComponentPresenter = new DraggableComponentPresenter(this.dataCenter);
        draggableComponentPresenter.attachView(this);
        DataCenter dataCenter = draggableComponentPresenter.b;
        IMessageManager iMessageManager = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        }
        draggableComponentPresenter.e = iMessageManager;
        if (iMessageManager != null) {
            Iterator<T> it = draggableComponentPresenter.f.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                IMessageManager iMessageManager2 = draggableComponentPresenter.e;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(iIntValue, draggableComponentPresenter);
                }
            }
        } else {
            DataCenter dataCenter2 = draggableComponentPresenter.b;
            if (dataCenter2 != null) {
                dataCenter2.observe("data_message_manager", draggableComponentPresenter);
            }
        }
        this.a = draggableComponentPresenter;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x013c  */
    @Override // X.C06O9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z8(X.C06OA r11) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.draggablecomponent.DraggableComponentServiceWidget.Z8(X.06OA):void");
    }
}
