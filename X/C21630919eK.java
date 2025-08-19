package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeNativeGoldTaskManagerImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager;
import com.ss.android.ugc.aweme.share.command.Schema;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19eK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21630919eK implements INativeGoldTaskManager {
    public static final C21630919eK LIZIZ = new C21630919eK();
    public final /* synthetic */ INativeGoldTaskManager LIZ = DowngradeNativeGoldTaskManagerImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public final void awemeShareTaskBundleMark(Bundle sharePackageExtras, Bundle extras) {
        Intrinsics.checkNotNullParameter(sharePackageExtras, "sharePackageExtras");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.LIZ.awemeShareTaskBundleMark(sharePackageExtras, extras);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public final void awemeShareTaskBundleMark(Aweme aweme, Bundle extras, String str) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.LIZ.awemeShareTaskBundleMark(aweme, extras, str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public final void feedProgressAsyncChange(Aweme aweme, Float f) {
        this.LIZ.feedProgressAsyncChange(aweme, f);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public final String getTaskDoing(String str) {
        return this.LIZ.getTaskDoing(str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public final void otherBusinessShareTaskStart(Aweme aweme) {
        this.LIZ.otherBusinessShareTaskStart(aweme);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public final void parseCommandSchema(Schema schema) {
        this.LIZ.parseCommandSchema(schema);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.nativetask.INativeGoldTaskManager
    public final void setTaskDoing(String aid, String taskKey) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        this.LIZ.setTaskDoing(aid, taskKey);
    }
}
