package com.bytedance.android.ec.host.api.hybrid;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.host.api.ui.xelement.ECMediaType;
import com.bytedance.android.ec.host.api.ui.xelement.IECGiftListView;
import com.bytedance.android.ec.host.api.ui.xelement.IECGiftVideoBoxView;
import com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView;
import com.bytedance.android.ec.host.api.ui.xelement.IECVideoBoxView;
import java.util.HashMap;

/* loaded from: classes7.dex */
public interface IECLynxHostService {
    void enterDetailByMediaWrapper(HashMap<String, Object> map, View view, Context context, ECMediaType eCMediaType, String str, String str2, String str3);

    IECGiftListView getECGiftListView(Context context);

    IECGiftVideoBoxView getECGiftVideoBoxView(Context context);

    IECLiveBoxView getECLiveBoxView(Context context);

    IECVideoBoxView getECVideoBoxView(Context context, boolean z);

    View getViewForContainerID(String str);
}
