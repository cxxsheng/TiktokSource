package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.ss.android.ugc.aweme.live.dsl.LiveLifeEngineHelper;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineRegisterCenter;

/* renamed from: X.1Fly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320711Fly<T> implements ServiceLoadSuccessCallback {
    public final /* synthetic */ LiveLifeEngineHelper LIZ;

    public C2320711Fly(LiveLifeEngineHelper liveLifeEngineHelper) {
        this.LIZ = liveLifeEngineHelper;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
    public final void onSuccess(Object obj, String str) {
        this.LIZ.LIZIZ = (IGXEngineRegisterCenter) obj;
    }
}
