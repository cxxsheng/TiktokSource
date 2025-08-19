package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.StandardizedEffectType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Td4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755190Td4 extends C755240Td9 {

    @SerializedName("android_extra")
    public final C755170Td2 LIZIZ;

    public final C755170Td2 LIZIZ() {
        return this.LIZIZ;
    }

    public C755190Td4() {
        this(new C755170Td2(false));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C755190Td4(C755170Td2 androidExtra) {
        super(StandardizedEffectType.NORMAL.getType());
        Intrinsics.checkNotNullParameter(androidExtra, "androidExtra");
        this.LIZIZ = androidExtra;
    }
}
