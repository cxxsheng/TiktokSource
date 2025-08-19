package X;

import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;

/* renamed from: X.0fBI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121490fBI extends AbstractC1121480fBH<Boolean> {
    public static final C1121490fBI LIZLLL = new C1121490fBI();

    @Override // X.C0FG1
    public final String LIZJ() {
        return "pad";
    }

    @Override // X.C0FG1
    public final Object LIZ() {
        return Boolean.FALSE;
    }

    @Override // X.C0FG1
    public final Class<Boolean> LIZLLL() {
        return Boolean.TYPE;
    }

    @Override // X.C0FG1
    public final Object LIZIZ() {
        return Boolean.valueOf(IPadCommonServiceDelegate.INSTANCE.isPad());
    }
}
