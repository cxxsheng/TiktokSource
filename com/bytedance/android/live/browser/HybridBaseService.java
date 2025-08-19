package com.bytedance.android.live.browser;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class HybridBaseService implements IHybridBaseService {
    @Override // com.bytedance.android.live.browser.IHybridBaseService
    public void showHybridDebugFragment(FragmentActivity activity, String url, boolean z, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
    }
}
