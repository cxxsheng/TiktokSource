package X;

import android.graphics.drawable.Drawable;
import com.bytedance.lighten.core.BlurOptions;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import kotlin.Pair;

/* renamed from: X.0tsB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686240tsB implements InterfaceC1683600tnv {
    public final /* synthetic */ InterfaceC945440abL LIZ;

    @Override // X.InterfaceC1684060tof
    public final RenderType LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC1684060tof
    public final Drawable LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC1684060tof
    public final Drawable LJ() {
        return null;
    }

    @Override // X.InterfaceC1684060tof
    public final BlurOptions LJI() {
        return null;
    }

    @Override // X.InterfaceC1684060tof
    public final Pair<Float, Float> getContainerSize() {
        return null;
    }

    @Override // X.InterfaceC1684060tof
    public final C1683440tnf LIZ() {
        return C1683610tnw.LJ(this);
    }

    @Override // X.InterfaceC1684060tof
    public final Float LIZJ() {
        return C1683610tnw.LIZ(this);
    }

    @Override // X.InterfaceC1684060tof
    public final FakeHorizontalStruct LJFF() {
        return C1683610tnw.LIZJ(this);
    }

    @Override // X.InterfaceC1684060tof
    public final UrlModel LJII() {
        return C1683610tnw.LIZIZ(this);
    }

    @Override // X.InterfaceC1684060tof
    public final String id() {
        return C1683610tnw.LIZLLL(this);
    }

    @Override // X.InterfaceC1683600tnv
    public final Aweme getAweme() {
        return this.LIZ.getAwemeInfo().LIZ;
    }

    public C1686240tsB(InterfaceC945440abL interfaceC945440abL) {
        this.LIZ = interfaceC945440abL;
    }
}
