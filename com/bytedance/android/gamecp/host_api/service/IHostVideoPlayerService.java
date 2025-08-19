package com.bytedance.android.gamecp.host_api.service;

import android.content.Context;

/* loaded from: classes35.dex */
public interface IHostVideoPlayerService extends IBaseHostService {
    void LJLL(int i, long j, Object obj);

    boolean LJZL(Object obj);

    void onGameDetailDialogStateChange(Context context, boolean z);

    void pauseVideoPlaying(Object obj);

    void recoverVideoPlay(Object obj);
}
