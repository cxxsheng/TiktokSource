package X;

import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.miniluna.share.ShareItemType;
import com.ss.android.ugc.aweme.miniluna.share.SharePlatformMap;
import com.ss.android.ugc.aweme.miniluna.share.sync.ShareCountService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AmB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193441AmB extends C1363370lTQ {
    public final MutableLiveData<C1092940eRF> c;
    public final MutableLiveData d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData f;
    public Disposable g;

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public C2193441AmB() {
        MutableLiveData<C1092940eRF> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.e = mutableLiveData2;
        this.f = mutableLiveData2;
    }

    public static void Yk1(SharePackage sharePackage, SharePlatformMap platform) {
        Bundle extras;
        String string;
        Intrinsics.checkNotNullParameter(platform, "platform");
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString("music_id")) != null) {
            String string2 = sharePackage.getExtras().getString("music_share_type");
            for (ShareItemType shareItemType : ShareItemType.values()) {
                if (Intrinsics.areEqual(shareItemType.getValue(), string2)) {
                    ShareCountService shareCountServiceLIZ = C2194081AnD.LIZ(shareItemType);
                    if (shareCountServiceLIZ != null) {
                        String platform2 = platform.getId();
                        Intrinsics.checkNotNullParameter(platform2, "platform");
                        shareCountServiceLIZ.LIZLLL = platform2;
                        Object obj = 0;
                        Object obj2 = shareCountServiceLIZ.LIZIZ.get(string);
                        if (obj2 != null) {
                            obj = obj2;
                        }
                        AbstractC2193511AmI.LJI(shareCountServiceLIZ, string, Integer.valueOf(((Number) obj).intValue() + 1), false, 28);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
