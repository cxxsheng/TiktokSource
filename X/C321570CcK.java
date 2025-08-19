package X;

import android.os.Bundle;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.GaussianBlurConfig;
import com.bytedance.android.shopping.anchorv4.voavhs.head.holder.VideoHolderBuilder$trans2CustomHolderVO$1;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0CcK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321570CcK implements C0CWR {
    public final C329630CpK LIZ;
    public final String LIZIZ;
    public final ECUrlModel LIZJ;
    public final C329450Cp2 LIZLLL;
    public final boolean LJ = false;
    public final String LJFF;
    public final String LJI;
    public final GaussianBlurConfig LJII;
    public final boolean LJIIIIZZ;
    public final C318170CSm LJIIIZ;
    public final Function0<Bundle> LJIIJ;
    public final boolean LJIIJJI;

    @Override // X.C0CWR
    public final ECUrlModel LIZ() {
        return this.LIZJ;
    }

    @Override // X.C0CWR
    public final String getDescription() {
        return this.LJI;
    }

    @Override // X.C0CWR
    public final List<ECUrlModel> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOfNotNull(this.LIZJ);
    }

    public C321570CcK(C329630CpK c329630CpK, String str, ECUrlModel eCUrlModel, C329450Cp2 c329450Cp2, String str2, String str3, GaussianBlurConfig gaussianBlurConfig, boolean z, C318170CSm c318170CSm, VideoHolderBuilder$trans2CustomHolderVO$1 videoHolderBuilder$trans2CustomHolderVO$1, boolean z2) {
        this.LIZ = c329630CpK;
        this.LIZIZ = str;
        this.LIZJ = eCUrlModel;
        this.LIZLLL = c329450Cp2;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = gaussianBlurConfig;
        this.LJIIIIZZ = z;
        this.LJIIIZ = c318170CSm;
        this.LJIIJ = videoHolderBuilder$trans2CustomHolderVO$1;
        this.LJIIJJI = z2;
    }
}
