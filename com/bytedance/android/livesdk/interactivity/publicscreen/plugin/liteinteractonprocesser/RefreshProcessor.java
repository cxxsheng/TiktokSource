package com.bytedance.android.livesdk.interactivity.publicscreen.plugin.liteinteractonprocesser;

import X.AbstractC269400AaN;
import X.C2494609jJ;
import X.C269390AaM;
import X.C269410AaO;
import X.C269430AaQ;
import X.InterfaceC269440AaR;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.ALambdaS348S0300000_32;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RefreshProcessor extends AbstractC269400AaN {
    @Override // X.AbstractC269400AaN
    public final String LIZ() {
        return "RefreshProcessor";
    }

    @Override // X.AbstractC269400AaN
    public final boolean LIZIZ(long j) {
        return j == 4;
    }

    @Override // X.AbstractC269400AaN
    public final void LIZJ(C269410AaO event, C2494609jJ actions, CompositeDisposable cd) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(cd, "cd");
        C269390AaM c269390AaM = event.LIZ;
        if (c269390AaM == null) {
            ALogger.e("LiteInteractionHelper", "RefreshProcessor, messageData is null");
            return;
        }
        TextPiece textPiece = actions.f;
        if (textPiece == null) {
            ALogger.e("LiteInteractionHelper", "RefreshProcessor, piece is null");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processAfterClickText, piece is ");
        sb.append(textPiece);
        C269430AaQ.LIZ(StringBuilderCache.release(sb));
        InterfaceC269440AaR interfaceC269440AaR = this.LIZ;
        if (interfaceC269440AaR != null) {
            interfaceC269440AaR.LIZJ(new ALambdaS889S0100000_5(c269390AaM, BuildConfig.VERSION_CODE), new ALambdaS348S0300000_32(c269390AaM, event, textPiece, 3));
        }
    }
}
