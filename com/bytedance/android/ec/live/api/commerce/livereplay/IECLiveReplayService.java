package com.bytedance.android.ec.live.api.commerce.livereplay;

import android.content.Context;
import com.bytedance.android.ec.live.api.commerce.IECExternalWidget;
import com.bytedance.android.ec.model.live.model.IBTMInfo;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;

/* loaded from: classes7.dex */
public interface IECLiveReplayService {
    IECExternalWidget getECProductWidget(Context context, ILiveRoomInfo iLiveRoomInfo, String str, long j, IBTMInfo iBTMInfo, IECLiveReplayParams iECLiveReplayParams);
}
