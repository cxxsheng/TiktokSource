package com.bytedance.android.ec.host.api.ug;

import android.app.Activity;
import android.view.ViewGroup;

/* loaded from: classes7.dex */
public interface IECUGHostService {
    void addDeeplinkBackView(ViewGroup viewGroup, Activity activity, String str);

    void removeDeeplinkBackView(ViewGroup viewGroup, Activity activity, String str);
}
