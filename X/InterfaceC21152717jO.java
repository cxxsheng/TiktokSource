package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17jO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21152717jO extends InterfaceC21248317yo<InterfaceC21152717jO> {
    public static final C21152817jP LJJJLL = C21152817jP.LIZ;

    boolean getEnableInputMode();

    boolean getEnableLastUseRec();

    long getLastRechargeLimit();

    boolean isLimitMinPrice();

    void setEnableInputMode(boolean z);

    void setEnableLastUseRec(boolean z);

    void setLastRechargeLimit(long j);

    void setLimitMinPrice(boolean z);
}
