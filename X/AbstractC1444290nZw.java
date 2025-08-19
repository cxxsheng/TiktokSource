package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1444290nZw implements InterfaceC1443830nZC {
    public static final /* synthetic */ int LIZIZ = 0;
    public final String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final LiveMode LIZIZ() {
        if (Intrinsics.areEqual(this, C1444350na2.LIZJ)) {
            return LiveMode.VIDEO;
        }
        if (Intrinsics.areEqual(this, C1444360na3.LIZJ)) {
            return LiveMode.VIDEO;
        }
        if (Intrinsics.areEqual(this, C1444340na1.LIZJ)) {
            return LiveMode.AUDIO;
        }
        if (Intrinsics.areEqual(this, C1444300nZx.LIZJ)) {
            return LiveMode.SCREEN_RECORD;
        }
        if (Intrinsics.areEqual(this, C1444310nZy.LIZJ)) {
            return LiveMode.THIRD_PARTY;
        }
        if (Intrinsics.areEqual(this, C1444320nZz.LIZJ)) {
            return LiveMode.MEDIA;
        }
        throw new NoWhenBranchMatchedException();
    }

    public AbstractC1444290nZw(String str) {
        this.LIZ = str;
    }
}
