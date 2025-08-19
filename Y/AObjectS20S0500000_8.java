package Y;

import X.AnonymousClass0974;
import X.C372490EcG;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.bytedance.kmp.play_feedback.model.PlayerFeedbackDetailScreenParams;
import com.bytedance.kmp.play_feedback.ui.PlayerFeedbackDetailScreenKt$PlayerFeedbackDetailScreen$1$2$2$1$1;
import com.bytedance.kmp.play_feedback.ui.component.UploadScreenShotPanelKt$UploadScreenShotPanel$1$2$1$1$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public class AObjectS20S0500000_8 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS20S0500000_8 aObjectS20S0500000_8) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PlayerFeedbackDetailScreenKt$PlayerFeedbackDetailScreen$1$2$2$1$1((PlayerFeedbackDetailScreenParams) aObjectS20S0500000_8.l0, (C372490EcG) aObjectS20S0500000_8.l1, (SnapshotStateList) aObjectS20S0500000_8.l2, (AnonymousClass0974) aObjectS20S0500000_8.l3, (AnonymousClass0974) aObjectS20S0500000_8.l4, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS20S0500000_8 aObjectS20S0500000_8) {
        SnapshotStateList snapshotStateList = (SnapshotStateList) aObjectS20S0500000_8.l0;
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) aObjectS20S0500000_8.l1;
        AnonymousClass0974 anonymousClass09742 = (AnonymousClass0974) aObjectS20S0500000_8.l2;
        AnonymousClass0974 anonymousClass09743 = (AnonymousClass0974) aObjectS20S0500000_8.l3;
        Function1 function1 = (Function1) aObjectS20S0500000_8.l4;
        if (snapshotStateList.size() >= 9) {
            anonymousClass09742.setValue("已超过最大选择上限");
            anonymousClass09743.setValue(Boolean.TRUE);
            return Unit.INSTANCE;
        }
        if (((Boolean) anonymousClass0974.getValue()).booleanValue()) {
            anonymousClass09742.setValue("图片上传中");
            anonymousClass09743.setValue(Boolean.TRUE);
            return Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new UploadScreenShotPanelKt$UploadScreenShotPanel$1$2$1$1$1(anonymousClass0974, snapshotStateList, function1, null), 3, null);
        return Unit.INSTANCE;
    }

    public AObjectS20S0500000_8(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
    }
}
