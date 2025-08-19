package com.bytedance.android.ec.common.api.entranceinfo;

import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import java.util.List;

/* loaded from: classes53.dex */
public interface IEntranceInfoService {
    List<String> fetchFilteredEntranceInfo(List<String> list);

    String filterEntranceInfoInLocalTest(String str);

    IEntranceInfo initEntranceInfo(EntranceInfoScene entranceInfoScene, String str);
}
