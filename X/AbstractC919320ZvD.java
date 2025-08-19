package X;

import Y.AConsumerS109S0100000_22;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.common.utility.UIUtils;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZvD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC919320ZvD extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC919320ZvD(View itemView) {
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyMm1;
        Observable<AbstractC1443570nYm<PadOrientation>> observableOnValueChanged;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (PadConfigUtils.LIZJ()) {
            if (!OrientationUtils.LJIIL()) {
                UIUtils.updateLayout(this.itemView, (int) (ScreenUtils.getScreenWidth() * 0.6f), -3);
            }
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1162704ZyMm1 = roomContextLIZLLL.mm1()) != null && (observableOnValueChanged = interfaceC1162704ZyMm1.onValueChanged()) != null) {
                observableOnValueChanged.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 233), 104));
            }
        }
    }
}
