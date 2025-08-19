package com.bytedance.android.ec.adapter.api.linkmic;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalWidget;
import com.bytedance.android.ec.model.live.model.ILinkmicInfo;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;

/* loaded from: classes7.dex */
public interface IECLiveLinkmicService {
    IECExternalWidget createECLinkmicExplainCardWidget(Context context, ILiveRoomInfo iLiveRoomInfo, ILinkmicInfo iLinkmicInfo);

    LiveData<Boolean> getECLinkmicExplainCardState(String str);
}
