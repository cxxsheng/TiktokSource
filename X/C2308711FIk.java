package X;

import com.bytedance.android.livesdk.paas.HostInfoPresenter;

/* renamed from: X.1FIk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2308711FIk {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        HostInfoPresenter hostInfoPresenter = HostInfoPresenter.INSTANCE;
        LIZ = hostInfoPresenter.isDouyin();
        LIZIZ = hostInfoPresenter.isHuoshan();
        LIZJ = hostInfoPresenter.isDouyinLite();
        HostInfoPresenter.LIZIZ();
    }
}
