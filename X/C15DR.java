package X;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionType;
import java.util.Map;

/* renamed from: X.15DR, reason: invalid class name */
/* loaded from: classes38.dex */
public class C15DR implements InterfaceC20525015Cz {
    public final /* synthetic */ Context LIZ;

    @Override // X.InterfaceC20533815Gj
    public final InterfaceC20534015Gl LIZ() {
        return null;
    }

    @Override // X.InterfaceC20533815Gj
    public final C15E7 LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC20533815Gj
    public final InterfaceC20534115Gm LIZJ() {
        return null;
    }

    @Override // X.InterfaceC320030CZq
    public final Map<String, Object> LIZLLL() {
        return null;
    }

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final PermissionType getPermissionType() {
        return PermissionType.PERMISSION_TYPE_FUNCTIONAL;
    }

    @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
    public final IPushPermissionUIGuideLoadListener<DialogFragment> getPushPermissionUIComponentLoadListener() {
        return new C15DQ(this);
    }

    public C15DR(Context context) {
        this.LIZ = context;
    }
}
