package com.bytedance.android.live.room.api;

import X.C1627510sLS;
import X.C1GQ6;
import X.InterfaceC1604950rl4;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;

@ServiceLookup("com.bytedance.android.live.service.LiveProfileProxyService")
/* loaded from: classes27.dex */
public interface ILiveExperienceProxyService extends IService {
    void collectReportTask(Map<String, Object> map);

    void repotTopSpaceHeight(int i);

    void requestRankBackend(C1627510sLS c1627510sLS, long j, LifecycleOwner lifecycleOwner, InterfaceC1604950rl4 interfaceC1604950rl4);

    void scheduleP0WidgetLoadTask(C1627510sLS c1627510sLS, C1GQ6 c1gq6, View view);

    void showUserDialog(int i, Context context, DataCenter dataCenter, IRoom iRoom);

    View tryNitaInflate(String str, int i, String str2, Activity activity, ViewGroup viewGroup, boolean z, LayoutInflater layoutInflater);
}
