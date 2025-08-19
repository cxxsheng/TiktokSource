package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700330RSi extends C0R8K {
    public final Effect LIZ;
    public final int LIZIZ;
    public final RequestSource LIZJ;
    public final boolean LIZLLL;
    public final Bundle LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C700330RSi)) {
            return false;
        }
        C700330RSi c700330RSi = (C700330RSi) obj;
        return Intrinsics.areEqual(this.LIZ, c700330RSi.LIZ) && this.LIZIZ == c700330RSi.LIZIZ && this.LIZJ == c700330RSi.LIZJ && this.LIZLLL == c700330RSi.LIZLLL && Intrinsics.areEqual(this.LJ, c700330RSi.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Bundle bundle = this.LJ;
        return iHashCode + (bundle == null ? 0 : bundle.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectedStickerHandleSession(sticker=");
        sb.append(this.LIZ);
        sb.append(", clickPosition=");
        sb.append(this.LIZIZ);
        sb.append(", requestSource=");
        sb.append(this.LIZJ);
        sb.append(", interceptLoad=");
        sb.append(this.LIZLLL);
        sb.append(", extraData=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0R8K
    public final Effect LIZ() {
        return this.LIZ;
    }

    @Override // X.C0R8K
    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectedStickerHandleSession id:");
        sb.append(this.LIZ.getEffectId());
        sb.append(" name:");
        sb.append(this.LIZ.getName());
        sb.append(" clickPosition:");
        sb.append(this.LIZIZ);
        sb.append(" requestSource:");
        sb.append(this.LIZJ);
        sb.append(" interceptLoad:");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public static C700330RSi LIZJ(C700330RSi c700330RSi) {
        Effect sticker = c700330RSi.LIZ;
        int i = c700330RSi.LIZIZ;
        RequestSource requestSource = c700330RSi.LIZJ;
        Bundle bundle = c700330RSi.LJ;
        c700330RSi.getClass();
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        return new C700330RSi(sticker, i, requestSource, true, bundle);
    }

    public /* synthetic */ C700330RSi(Effect effect, int i, RequestSource requestSource, Bundle bundle) {
        this(effect, i, requestSource, false, bundle);
    }

    public C700330RSi(Effect sticker, int i, RequestSource requestSource, boolean z, Bundle bundle) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        this.LIZ = sticker;
        this.LIZIZ = i;
        this.LIZJ = requestSource;
        this.LIZLLL = z;
        this.LJ = bundle;
    }
}
