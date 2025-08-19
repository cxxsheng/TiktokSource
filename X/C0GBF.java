package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.social.experiment.PrivateTabPastMemoryOptSettings;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: X.0GBF, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GBF implements C0GB9<Boolean> {
    public boolean LIZ;

    @Override // X.C0GB9
    public final Object LIZ(C0GBC c0gbc, Continuation continuation) {
        boolean z = false;
        if (((Boolean) PrivateTabPastMemoryOptSettings.LIZ.getValue()).booleanValue()) {
            System.currentTimeMillis();
            ILocalMemoryHelper iLocalMemoryHelperLIZ = C0JZ8.LIZ();
            if (iLocalMemoryHelperLIZ.isMemoriesEntranceOpen() && ILocalMemoryHelper.DefaultImpls.checkLocalMemoryPermission$default(iLocalMemoryHelperLIZ, null, 1, null) && iLocalMemoryHelperLIZ.getLocalMemoryInfo(AppContextManager.INSTANCE.getApplicationContext()) != null) {
                z = true;
            }
            this.LIZ = z;
        } else {
            this.LIZ = false;
        }
        c0gbc.LIZ(this);
        return Unit.INSTANCE;
    }
}
