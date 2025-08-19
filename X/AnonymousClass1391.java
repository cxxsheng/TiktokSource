package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.ml.infra.MlSdkConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1391, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1391 implements C13A0 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;

    @Override // X.C13A0
    public final String getModelType() {
        return "bytenn";
    }

    @Override // X.C13A0
    public final String getModelDirName() {
        return this.LIZ;
    }

    @Override // X.C13A0
    public final String modelUrl() {
        String str = this.LIZIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C13A0
    public final boolean enable() {
        return !TextUtils.isEmpty(this.LIZIZ);
    }

    public AnonymousClass1391(String name, MlSdkConfig config) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsKt.trim((CharSequence) name).toString(), "/", "_", false, 4, (Object) null), "\\", "_", false, 4, (Object) null), ".", "_", false, 4, (Object) null), "#", "_", false, 4, (Object) null), " ", "_", false, 4, (Object) null);
        this.LIZIZ = config.getPackageUrl();
        this.LIZJ = config.getOutType();
        this.LIZLLL = config.getWaitLoadModelMs();
    }
}
