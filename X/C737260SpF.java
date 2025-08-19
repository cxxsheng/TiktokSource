package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SpF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737260SpF {
    public final ADVEditorTextStickerEditorApi.ShowEditorFrom LIZ;
    public final C737920SqJ LIZIZ;
    public final InterfaceC738050SqW LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C737260SpF)) {
            return false;
        }
        C737260SpF c737260SpF = (C737260SpF) obj;
        return this.LIZ == c737260SpF.LIZ && Intrinsics.areEqual(this.LIZIZ, c737260SpF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c737260SpF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c737260SpF.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        InterfaceC738050SqW interfaceC738050SqW = this.LIZJ;
        int iHashCode2 = (iHashCode + (interfaceC738050SqW == null ? 0 : interfaceC738050SqW.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdvTextStickerPanelEnterParams(from=");
        sb.append(this.LIZ);
        sb.append(", mobParams=");
        sb.append(this.LIZIZ);
        sb.append(", textSticker=");
        sb.append(this.LIZJ);
        sb.append(", targetPage=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C737260SpF(ADVEditorTextStickerEditorApi.ShowEditorFrom from, C737920SqJ mobParams, InterfaceC738050SqW interfaceC738050SqW, String str) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = from;
        this.LIZIZ = mobParams;
        this.LIZJ = interfaceC738050SqW;
        this.LIZLLL = str;
    }
}
