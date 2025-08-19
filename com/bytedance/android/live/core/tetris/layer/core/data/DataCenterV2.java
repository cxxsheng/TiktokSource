package com.bytedance.android.live.core.tetris.layer.core.data;

import X.C072Z;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes34.dex */
public class DataCenterV2 extends DataCenter {
    public final Map<Observer<KVData>, Set<String>> a = new HashMap();

    @Override // com.bytedance.ies.sdk.widgets.DataCenter, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ((HashMap) this.a).clear();
    }

    @Override // com.bytedance.ies.sdk.widgets.DataCenter
    public final DataCenter removeObserver(Observer<KVData> observer) {
        Set set = (Set) ((HashMap) this.a).remove(observer);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                super.removeObserver((String) it.next(), observer);
            }
        }
        return this;
    }

    @Override // com.bytedance.ies.sdk.widgets.DataCenter
    public final DataCenter observe(String str, Observer<KVData> observer) {
        super.observe(str, observer);
        al1(str, observer);
        return this;
    }

    @Override // com.bytedance.ies.sdk.widgets.DataCenter
    public final DataCenter observeForever(String str, Observer<KVData> observer) {
        super.observeForever(str, observer);
        al1(str, observer);
        return this;
    }

    public static DataCenter create(ViewModelProvider viewModelProvider, LifecycleOwner lifecycleOwner) {
        DataCenter dataCenter;
        int i = C072Z.LIZ;
        if ((C072Z.LIZ & 1) > 0) {
            dataCenter = (DataCenter) viewModelProvider.get(DataCenterV2.class);
        } else {
            dataCenter = (DataCenter) viewModelProvider.get(DataCenter.class);
        }
        dataCenter.lifecycleOwner = lifecycleOwner;
        return dataCenter;
    }

    public final void al1(String str, Observer<KVData> observer) {
        if (str != null && observer != null) {
            Set hashSet = (Set) ((HashMap) this.a).get(observer);
            if (hashSet == null) {
                hashSet = new HashSet();
            }
            hashSet.add(str);
            ((HashMap) this.a).put(observer, hashSet);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.DataCenter
    public final DataCenter removeObserver(String str, Observer<KVData> observer) {
        if (observer != null && str != null) {
            Set set = (Set) ((HashMap) this.a).get(observer);
            if (set != null) {
                set.remove(str);
                if (set.isEmpty()) {
                    ((HashMap) this.a).remove(observer);
                }
            }
            super.removeObserver(str, observer);
            return this;
        }
        return this;
    }

    @Override // com.bytedance.ies.sdk.widgets.DataCenter
    public final DataCenter observe(String str, Observer<KVData> observer, boolean z) {
        super.observe(str, observer, z);
        al1(str, observer);
        return this;
    }

    @Override // com.bytedance.ies.sdk.widgets.DataCenter
    public final DataCenter observeForever(String str, Observer<KVData> observer, boolean z) {
        super.observeForever(str, observer, z);
        al1(str, observer);
        return this;
    }
}
