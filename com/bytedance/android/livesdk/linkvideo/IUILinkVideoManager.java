package com.bytedance.android.livesdk.linkvideo;

import androidx.fragment.app.FragmentManager;

/* loaded from: classes25.dex */
public interface IUILinkVideoManager {
    void goIntroduceDialog(FragmentManager fragmentManager, String str, boolean z);

    void goItemVideoPreview(Long l, String str, FragmentManager fragmentManager);

    void goLinkVideoDialog(String str, FragmentManager fragmentManager);

    public static final class DefaultImpls {
        public static /* synthetic */ void goIntroduceDialog$default(IUILinkVideoManager iUILinkVideoManager, FragmentManager fragmentManager, String str, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    z = true;
                }
                iUILinkVideoManager.goIntroduceDialog(fragmentManager, str, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goIntroduceDialog");
        }
    }
}
