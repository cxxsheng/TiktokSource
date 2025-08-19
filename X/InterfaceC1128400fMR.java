package X;

import com.ss.android.ugc.pendant.ability.IGoldPendantAbility;
import com.ss.android.ugc.pendant.config.PendantState;

/* renamed from: X.0fMR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1128400fMR {
    <T extends IGoldPendantAbility> T query(Class<T> cls);

    void setPendantGray(boolean z);

    void updatePendantState(PendantState pendantState, boolean z);
}
