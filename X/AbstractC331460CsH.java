package X;

import android.content.Context;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderPendantModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderPendantNative;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.pendant.PendantType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CsH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC331460CsH implements InterfaceC331480CsJ<HeaderPendantNative> {
    public static final /* synthetic */ int b = 0;
    public final HeaderPendantModel a;

    @Override // 
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(HeaderPendantNative headerPendantNative) {
    }

    @Override // X.InterfaceC331480CsJ
    public void LIZLLL(boolean z) {
    }

    @Override // X.InterfaceC331480CsJ
    public void LJ(int i, boolean z) {
    }

    @Override // X.InterfaceC331480CsJ
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC331480CsJ
    public void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC331480CsJ
    public void LJIILIIL() {
    }

    @Override // X.InterfaceC331480CsJ
    public final void onDestroy() {
    }

    @Override // X.InterfaceC331480CsJ
    public void onPageSelected(int i) {
    }

    @Override // X.InterfaceC331050Crc
    public final /* bridge */ /* synthetic */ void LJIIIZ(int i, Integer num, Object obj) {
    }

    public AbstractC331460CsH(Context context, InterfaceC330420Cqb headAbility, HeaderPendantModel pendantModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        Intrinsics.checkNotNullParameter(pendantModel, "pendantModel");
        this.a = pendantModel;
        PendantType pendantType = PendantType.TYPE_NATIVE;
    }
}
