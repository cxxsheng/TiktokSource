package com.bytedance.android.ec.host.api.opt;

import android.view.Window;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes53.dex */
public interface IFpsMonitorService {
    void LIZ(Object obj, String str, String str2);

    void setWindow(String str, Window window);

    void start(String str);

    void startRecyclerView(String str, RecyclerView recyclerView);

    void stop(String str);
}
