package com.bytedance.android.livehostapi.business.castscreen.interfaces;

import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayInfo;

/* loaded from: classes34.dex */
public interface ILiveCastGetPlayInfoCallback {

    /* renamed from: com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastGetPlayInfoCallback$-CC, reason: invalid class name */
    /* loaded from: classes44.dex */
    public final /* synthetic */ class CC {
    }

    void error(int i, String str);

    void setPlayInfo(LiveCastPlayInfo liveCastPlayInfo);

    void setPlayInfo(LiveCastPlayInfo liveCastPlayInfo, String str);
}
