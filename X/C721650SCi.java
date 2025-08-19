package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.privewedit.SingleVEImageEditScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0SCi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721650SCi implements InterfaceC1777670wFe {
    public final /* synthetic */ SingleVEImageEditScene a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Function0<Unit> c;
    public final /* synthetic */ Ref.LongRef d;
    public final /* synthetic */ Ref.IntRef e;

    @Override // X.InterfaceC1777670wFe
    public final void LJLJLLL() {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageAdjust: currentPosition");
        sb.append(this.a.f11786m);
        sb.append(",replaceLayerWithBuffer，imagePath:");
        sb.append(this.b);
        C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(this.c, this.a.y)) {
            this.a.LLJJIJIL(this.e.element, this.c, this.d.element);
        }
    }

    public C721650SCi(SingleVEImageEditScene singleVEImageEditScene, String str, Function0<Unit> function0, Ref.LongRef longRef, Ref.IntRef intRef) {
        this.a = singleVEImageEditScene;
        this.b = str;
        this.c = function0;
        this.d = longRef;
        this.e = intRef;
    }
}
