package com.bytedance.android.live.layer.api;

import X.InterfaceC1610706Cg;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import io.reactivex.Observable;
import kotlin.Deprecated;

/* loaded from: classes39.dex */
public interface ILiveRevLinkLayerService extends InterfaceC1610706Cg {
    Class<? extends Widget> getAnchorLinkWidget();

    @Deprecated(message = "api模块调用了网络接口，临时通过service转接给impl，后续调用端下沉后删除该接口，不要新增调用")
    Observable<ExtraResponse<IAnchorLinkUserList, Extra>> getLinkAnchorList(long j, long j2, long j3, long j4, int i, boolean z, String str, long j5);

    void loadAnchorLinkContextWidget(WidgetManager widgetManager);

    @Deprecated(message = "api模块调用了网络接口，临时通过service转接给impl，后续调用端下沉后删除该接口，不要新增调用")
    Observable<ExtraResponse<Object, Extra>> sendSignalV3(long j, String str, int i);
}
