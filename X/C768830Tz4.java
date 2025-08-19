package X;

import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceFeatureTags;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tz4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768830Tz4<T> implements InterfaceC768840Tz5<T> {
    public final InterfaceC768840Tz5<T> LIZ;

    public C768830Tz4(InterfaceC768840Tz5 interfaceC768840Tz5) {
        this.LIZ = interfaceC768840Tz5;
    }

    @Override // X.InterfaceC768840Tz5
    public final void LIZ(AigcEnhanceFeatureTags tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        InterfaceC768840Tz5<T> interfaceC768840Tz5 = this.LIZ;
        if (interfaceC768840Tz5 != null) {
            interfaceC768840Tz5.LIZ(tags);
        }
    }

    @Override // X.InterfaceC768840Tz5
    public final void LIZIZ(List<? extends Effect> effects) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        InterfaceC768840Tz5<T> interfaceC768840Tz5 = this.LIZ;
        if (interfaceC768840Tz5 != null) {
            interfaceC768840Tz5.LIZIZ(effects);
        }
    }

    @Override // X.InterfaceC768840Tz5
    public final void onProgress(int i) {
        InterfaceC768840Tz5<T> interfaceC768840Tz5 = this.LIZ;
        if (interfaceC768840Tz5 != null) {
            interfaceC768840Tz5.onProgress(30 + ((int) ((70 / 100) * i)));
        }
    }

    @Override // X.InterfaceC768840Tz5
    public final void onSuccess(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC768840Tz5<T> interfaceC768840Tz5 = this.LIZ;
        if (interfaceC768840Tz5 != null) {
            interfaceC768840Tz5.onSuccess(obj, key);
        }
    }

    @Override // X.InterfaceC768840Tz5
    public final void LIZJ(String key, String errorMsg, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        InterfaceC768840Tz5<T> interfaceC768840Tz5 = this.LIZ;
        if (interfaceC768840Tz5 != null) {
            interfaceC768840Tz5.LIZJ(key, errorMsg, str);
        }
    }
}
