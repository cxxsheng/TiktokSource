package X;

import android.view.View;
import com.bytedance.android.livesdk.revenue.toolbar.RevResKeyEnum;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarConstants;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0sls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1643890sls extends InterfaceC1458510nws {
    void I80(RevToolbarConstants revToolbarConstants, AbstractC1934707bC abstractC1934707bC, Function1<? super InterfaceC1643960slz, Unit> function1);

    void Kb(View view, boolean z);

    boolean M80(RevToolbarConstants revToolbarConstants, IRoom iRoom, boolean z, RevResKeyEnum revResKeyEnum);

    void P60(RevToolbarConstants revToolbarConstants, AbstractC1934707bC abstractC1934707bC);

    void YK(RevToolbarConstants revToolbarConstants);

    void de(RevToolbarConstants revToolbarConstants);

    void uF(DataCenter dataCenter, boolean z);

    String vz(RevToolbarConstants revToolbarConstants, IRoom iRoom, boolean z, RevResKeyEnum revResKeyEnum);
}
