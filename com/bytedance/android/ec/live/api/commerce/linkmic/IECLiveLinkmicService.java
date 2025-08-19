package com.bytedance.android.ec.live.api.commerce.linkmic;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.bytedance.android.ec.live.api.commerce.IECExternalWidget;
import com.bytedance.android.ec.model.live.model.ILinkmicInfo;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;

/* loaded from: classes7.dex */
public interface IECLiveLinkmicService {
    IECExternalWidget createECLinkmicExplainCardWidget(Context context, ILiveRoomInfo iLiveRoomInfo, ILinkmicInfo iLinkmicInfo);

    LiveData<Boolean> getECLinkmicExplainCardState(String str);
}
