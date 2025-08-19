package X;

import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeDataNetScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ek7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377360Ek7 {
    public static StorageOperateParam LIZ(boolean z) {
        LocalizeDataNetScene localizeDataNetScene;
        StorageOperateParam storageOperateParam = new StorageOperateParam(null, SyncSampleEntry.TYPE);
        if (z) {
            localizeDataNetScene = LocalizeDataNetScene.FullSync;
        } else {
            localizeDataNetScene = LocalizeDataNetScene.IncreaseSync;
        }
        Intrinsics.checkNotNullParameter(localizeDataNetScene, "<set-?>");
        storageOperateParam.LIZJ = localizeDataNetScene;
        return storageOperateParam;
    }

    public static StorageOperateParam LIZIZ(C377860Ekv c377860Ekv, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new StorageOperateParam(c377860Ekv, enterFrom);
    }
}
