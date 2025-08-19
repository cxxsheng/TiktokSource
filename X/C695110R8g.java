package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.creationflow.RecordStage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R8g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695110R8g {
    public final FragmentActivity LIZ;
    public final C683380QkX LIZIZ;
    public final InterfaceC690560Qw7 LIZJ;
    public final AwemeRecordControlComponent LIZLLL;
    public final ShortVideoContext LJ;
    public final Intent LJFF;
    public final RecordStage LJI;

    public C695110R8g(FragmentActivity activity, C683380QkX component, InterfaceC690560Qw7 cameraLogicComponent, AwemeRecordControlComponent recordControlCoreComponent, ShortVideoContext shortVideoContext, Intent intent, RecordStage stage) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(cameraLogicComponent, "cameraLogicComponent");
        Intrinsics.checkNotNullParameter(recordControlCoreComponent, "recordControlCoreComponent");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.LIZ = activity;
        this.LIZIZ = component;
        this.LIZJ = cameraLogicComponent;
        this.LIZLLL = recordControlCoreComponent;
        this.LJ = shortVideoContext;
        this.LJFF = intent;
        this.LJI = stage;
    }
}
