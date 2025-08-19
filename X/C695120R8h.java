package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695120R8h extends AbstractC695140R8j<Intent> {
    public final C0RXF LIZ;
    public final InterfaceC690940Qwj LIZIZ;
    public final Function0<Map<String, AVMusic>> LIZJ;
    public final RecordRatioApiComponent LIZLLL;

    public C695120R8h(C0RXF argument, InterfaceC690940Qwj interfaceC690940Qwj, Function0 getRecommendMusic, RecordRatioApiComponent recordRatioApiComponent) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        Intrinsics.checkNotNullParameter(getRecommendMusic, "getRecommendMusic");
        this.LIZ = argument;
        this.LIZIZ = interfaceC690940Qwj;
        this.LIZJ = getRecommendMusic;
        this.LIZLLL = recordRatioApiComponent;
    }

    public /* synthetic */ C695120R8h(C0RXF c0rxf, InterfaceC690940Qwj interfaceC690940Qwj, Function0 function0, RecordRatioApiComponent recordRatioApiComponent, int i) {
        this(c0rxf, (i & 2) != 0 ? null : interfaceC690940Qwj, function0, (i & 8) != 0 ? null : recordRatioApiComponent);
    }
}
