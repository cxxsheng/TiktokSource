package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cwe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2250891Cwe extends RecyclerView.ViewHolder {
    public InvitePanelConfig a;
    public InterfaceC2250921Cwh b;
    public String c;
    public long d;
    public Room e;
    public Function0<? extends Object> f;

    public void h2(C2250971Cwm c2250971Cwm) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2250891Cwe(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void i2(C2250971Cwm c2250971Cwm, List<Object> list) {
        h2(c2250971Cwm);
    }
}
