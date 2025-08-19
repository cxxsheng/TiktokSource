package com.bytedance.android.gamecp.host_api.service.depend;

import androidx.fragment.app.DialogFragment;

/* loaded from: classes35.dex */
public interface ILiveRoomLandScapeService {
    void dismissDialog(String str);

    void showDialog(String str, DialogFragment dialogFragment, Integer num);

    public static final class DefaultImpls {
        public static /* synthetic */ void showDialog$default(ILiveRoomLandScapeService iLiveRoomLandScapeService, String str, DialogFragment dialogFragment, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    num = -1;
                }
                iLiveRoomLandScapeService.showDialog(str, dialogFragment, num);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showDialog");
        }
    }
}
