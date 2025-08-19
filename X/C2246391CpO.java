package X;

import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.PushCheckerScene;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.ImPushCheckStage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246391CpO {
    public final ImPushCheckStage LIZ;
    public final PushCheckerScene LIZIZ;
    public final boolean LIZJ;

    public C2246391CpO(ImPushCheckStage stage, PushCheckerScene scene, boolean z) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = stage;
        this.LIZIZ = scene;
        this.LIZJ = z;
    }

    public /* synthetic */ C2246391CpO(ImPushCheckStage imPushCheckStage, PushCheckerScene pushCheckerScene, boolean z, int i) {
        this(imPushCheckStage, (i & 2) != 0 ? PushCheckerScene.DEFAULT : pushCheckerScene, (i & 4) != 0 ? false : z);
    }
}
