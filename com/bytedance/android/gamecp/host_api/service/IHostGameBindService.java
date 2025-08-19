package com.bytedance.android.gamecp.host_api.service;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import java.util.Map;

/* loaded from: classes35.dex */
public interface IHostGameBindService extends IBaseHostService {
    void openLoadingAuthDialog(FragmentActivity fragmentActivity, Map<String, Object> map, IHostOpenAuthListener iHostOpenAuthListener);

    void showTencentBindPage(Context context, Map<String, Object> map, IGameBindPanelActionListener iGameBindPanelActionListener);
}
