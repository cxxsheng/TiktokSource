package com.byted.mgl.merge.service.api.share;

import android.app.Activity;
import android.content.Context;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes4.dex */
public interface BdpShareService extends IBdpService {
    void addShareInfo(Pair<String, List<Object>> pair);

    void clearShareInfo();

    void generateShareImgWithIcon(Context context, String str, String str2, BdpGenerateShareImgCallback bdpGenerateShareImgCallback);

    Pair<String, List<Object>> getNextShareInfo();

    boolean isBlockChannelDefault(String str, boolean z);

    boolean isSupportPictureToken();

    void openShareDialog(Activity activity, BdpShareBaseInfo bdpShareBaseInfo, BdpShareDialogCallback bdpShareDialogCallback, boolean z);

    void openShareDialog(Activity activity, BdpShareBaseInfo bdpShareBaseInfo, String[] strArr, BdpShareDialogCallback bdpShareDialogCallback, boolean z);

    void registerShareCallback(BdpShareCallback bdpShareCallback);

    boolean share(Activity activity, BdpShareBaseInfo bdpShareBaseInfo, BdpShareCallback bdpShareCallback);
}
