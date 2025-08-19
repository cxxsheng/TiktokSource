package com.bytedance.android.live.search.api;

import X.C945830aby;
import X.InterfaceC285690B1o;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.search.impl.search.LiveSearchService")
/* loaded from: classes52.dex */
public interface ILiveSearchService extends IService {
    void clearCache();

    View createSearchInputView(Context context, ViewGroup viewGroup);

    Fragment createSearchResultFragment(Context context, ViewGroup viewGroup, Bundle bundle, InterfaceC285690B1o interfaceC285690B1o);

    Fragment createSearchUserFragment(Context context, ViewGroup viewGroup, Bundle bundle, C945830aby c945830aby);

    Fragment createSearchUserFragment(Context context, ViewGroup viewGroup, Bundle bundle, C945830aby c945830aby, boolean z);

    View createSearchUserHeadListView(Context context, ViewGroup viewGroup);

    int getSearchSlideType();

    boolean hasShowSearch(Activity activity);

    boolean shouldJumpToSearch(long j, Activity activity);

    boolean supportSearch();
}
