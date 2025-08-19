package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.profile.api.SecondaryBannedApi;
import com.ss.android.ugc.aweme.profile.model.BannedToastModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m1H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384360m1H extends ViewModel {
    public final SecondaryBannedApi a;
    public final MutableLiveData<BannedToastModel> b;

    public C1384360m1H() {
        SecondaryBannedApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://rc.snssdk.com").create(SecondaryBannedApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.a = (SecondaryBannedApi) objCreate;
        this.b = new MutableLiveData<>();
    }
}
