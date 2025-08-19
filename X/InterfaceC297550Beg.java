package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import java.util.List;

/* renamed from: X.0Beg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC297550Beg extends InterfaceC309940Byf {
    public static final C297630Beo U3 = C297630Beo.LIZ;

    void C4(String str, String str2);

    void LJJIJLIJ(IBaseUser iBaseUser);

    void LJJJLZIJ(int i, String str, int i2, String str2);

    void Z2(String str, String str2);

    void closeMultiEnlargePosition(long j, List<String> list);

    void invite(C313120C9b c313120C9b);

    void permit(ILinkPlayerInfoBridge iLinkPlayerInfoBridge);

    void setCPosition(long j, String str, boolean z, String str2);

    void setInviteCallback(InterfaceC313580CAv interfaceC313580CAv);

    void setPermitCallback(C0C95 c0c95);

    void updateMultiEnlargePosition(long j, String str, long j2, String str2);
}
