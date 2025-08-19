package com.bytedance.android.ec.adapter.api.livereplay;

import android.content.Context;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalWidget;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;

/* loaded from: classes7.dex */
public interface IECLiveReplayService {
    IECExternalWidget getECProductWidget(Context context, ILiveRoomInfo iLiveRoomInfo, String str, long j, IECLiveReplayParams iECLiveReplayParams);
}
