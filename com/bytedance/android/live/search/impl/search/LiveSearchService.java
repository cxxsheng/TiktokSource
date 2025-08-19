package com.bytedance.android.live.search.impl.search;

import X.C0BBC;
import X.C0BBF;
import X.C1830220xcP;
import X.C285680B1n;
import X.C945830aby;
import X.InterfaceC285690B1o;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.search.api.ILiveSearchService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class LiveSearchService implements ILiveSearchService {
    public LiveSearchService() {
        ServiceManager.registerService(ILiveSearchService.class, this);
    }

    @Override // com.bytedance.android.live.search.api.ILiveSearchService
    public void clearCache() {
        C0BBF.LJFF = null;
        C0BBF.LJ = 0;
        C0BBF.LIZ = "";
        C0BBF.LIZIZ = 0L;
        C0BBF.LIZJ = "";
        C0BBF.LIZLLL = 0;
    }

    @Override // com.bytedance.android.live.search.api.ILiveSearchService
    public int getSearchSlideType() {
        Integer value = C285680B1n.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.intValue();
    }

    @Override // com.bytedance.android.live.search.api.ILiveSearchService
    public boolean supportSearch() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0BBH
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // com.bytedance.android.live.search.api.ILiveSearchService
    public boolean hasShowSearch(Activity activity) {
        if (activity == null || activity.hashCode() != C0BBF.LIZLLL) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.search.api.ILiveSearchService
    public View createSearchUserHeadListView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1830220xcP(context);
    }

    @Override // com.bytedance.android.live.search.api.ILiveSearchService
    public View createSearchInputView(Context context, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4146, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.android.live.search.api.ILiveSearchService
    public boolean shouldJumpToSearch(long j, Activity activity) {
        if (C0BBF.LJ != 0) {
            if (activity != null) {
                int iHashCode = activity.hashCode();
                int i = C0BBF.LIZLLL;
                if (iHashCode != i) {
                    if (i != activity.hashCode() && C0BBF.LIZIZ == j) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.search.api.ILiveSearchService
    public Fragment createSearchUserFragment(Context context, ViewGroup viewGroup, Bundle bundle, C945830aby config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        LiveSearchUserFragment liveSearchUserFragment = new LiveSearchUserFragment();
        liveSearchUserFragment.f6180t = config;
        return liveSearchUserFragment;
    }

    @Override // com.bytedance.android.live.search.api.ILiveSearchService
    public Fragment createSearchResultFragment(Context context, ViewGroup viewGroup, Bundle bundle, InterfaceC285690B1o searchCallback) throws Throwable {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchCallback, "searchCallback");
        if (viewGroup != null) {
            View viewCreateSearchInputView = createSearchInputView(context, viewGroup);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            viewGroup.addView(viewCreateSearchInputView);
            if (OrientationUtils.LJIIL()) {
                viewCreateSearchInputView.setBackgroundResource(R.drawable.__res_0x7f087151);
            }
        }
        C0BBC c0bbc = new C0BBC();
        if (viewGroup != null) {
            c0bbc.AV(viewGroup);
        }
        c0bbc.r = searchCallback;
        if (bundle == null) {
            bundle = new Bundle();
        }
        c0bbc.setArguments(bundle);
        Bundle arguments = c0bbc.getArguments();
        if (arguments != null) {
            if (viewGroup == null) {
                z = true;
            } else {
                z = false;
            }
            arguments.putBoolean("bundle_need_show_input_container_inside", z);
        }
        return c0bbc;
    }

    @Override // com.bytedance.android.live.search.api.ILiveSearchService
    public Fragment createSearchUserFragment(Context context, ViewGroup viewGroup, Bundle bundle, C945830aby config, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        LiveSearchUserFragment liveSearchUserFragment = new LiveSearchUserFragment();
        liveSearchUserFragment.f6180t = config;
        liveSearchUserFragment.v = z;
        return liveSearchUserFragment;
    }
}
