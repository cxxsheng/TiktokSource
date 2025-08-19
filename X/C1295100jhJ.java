package X;

import com.ss.android.ugc.aweme.setting.IShareSetting;
import com.ss.android.ugc.aweme.setting.ShareItemOrderBean;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import java.util.List;

/* renamed from: X.0jhJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295100jhJ implements IShareSetting {
    @Override // com.ss.android.ugc.aweme.setting.IShareSetting
    public final void dealMutedSharePlatformList(List<String> list) {
    }

    @Override // com.ss.android.ugc.aweme.setting.IShareSetting
    public final void dealShareGifPlatformList(List<C20670715nq> list) {
    }

    @Override // com.ss.android.ugc.aweme.setting.IShareSetting
    public final void dealShareOrderBeanList(List<ShareItemOrderBean> list) {
        ShareManager.inst().LIZIZ = list;
    }

    @Override // com.ss.android.ugc.aweme.setting.IShareSetting
    public final void dealSharePlatformList(List<C20670715nq> list) {
        ShareManager.inst().LIZ = list;
    }
}
