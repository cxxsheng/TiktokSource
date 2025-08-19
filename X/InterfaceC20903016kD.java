package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.16kD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20903016kD extends InterfaceC21248317yo<InterfaceC20903016kD> {
    public static final C17WH LJLLI = C17WH.LIZ;

    boolean getBattleStatsRetryEnable();

    boolean getCheckListVersion();

    boolean getCoupleBeInvitedOpt();

    boolean getInvitePanelShowOpt();

    boolean getLinkResetOpt();

    boolean getListInvalidRetryEnable();

    boolean getListRetryEnable();

    boolean getMultiMatchOpt();

    boolean getPkInviteFailedOpt();

    boolean getPkResetOpt();
}
