package X;

import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.adapter.ChooseMusicRapidAdapter;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DOX, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DOX implements InterfaceC1344760kzP {
    public final /* synthetic */ ChooseMusicRapidAdapter LIZ;

    public final ChooseMusicGeneralViewHolder.StyleConfig LJIIIZ() {
        ChooseMusicGeneralViewHolder.StyleConfig styleConfigJ;
        InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
        if (interfaceC2259321DOl == null || (styleConfigJ = interfaceC2259321DOl.j()) == null) {
            return new ChooseMusicGeneralViewHolder.StyleConfig();
        }
        return styleConfigJ;
    }

    public C1DOX(ChooseMusicRapidAdapter chooseMusicRapidAdapter) {
        this.LIZ = chooseMusicRapidAdapter;
    }

    @Override // X.InterfaceC1344760kzP
    public final int LIZJ(MusicBuzModel buzModel) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        return -1;
    }

    @Override // X.InterfaceC1344760kzP
    public final boolean LIZ(MusicBuzModel buzModel) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        return Intrinsics.areEqual(buzModel, this.LIZ.n);
    }

    @Override // X.InterfaceC1344760kzP
    public final boolean LJJLIIIJLLLLLLLZ(MusicBuzModel buzModel) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
        if (interfaceC2259321DOl != null) {
            return interfaceC2259321DOl.LJJLIIIJLLLLLLLZ(buzModel);
        }
        return false;
    }

    @Override // X.InterfaceC1344760kzP
    public final void LIZIZ(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
        if (interfaceC2259321DOl != null) {
            interfaceC2259321DOl.C(buzModel, viewHolder);
        }
    }

    @Override // X.InterfaceC1344760kzP
    public final void LIZLLL(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
        if (interfaceC2259321DOl != null) {
            interfaceC2259321DOl.V(buzModel, viewHolder);
        }
    }

    @Override // X.InterfaceC1344760kzP
    public final void LJ(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
        if (interfaceC2259321DOl != null) {
            interfaceC2259321DOl.H0(buzModel, viewHolder);
        }
    }

    @Override // X.InterfaceC1344760kzP
    public final void LJII(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
        if (interfaceC2259321DOl != null) {
            interfaceC2259321DOl.LLLLIILLL(buzModel, viewHolder);
        }
    }

    @Override // X.InterfaceC1344760kzP
    public final void LJFF(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, C1344750kzO c1344750kzO) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
        if (interfaceC2259321DOl != null) {
            interfaceC2259321DOl.yx(buzModel, viewHolder, c1344750kzO);
        }
    }

    @Override // X.InterfaceC1344760kzP
    public final void LJI(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, Integer num) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
        if (interfaceC2259321DOl != null) {
            interfaceC2259321DOl.sU(buzModel, viewHolder, num);
        }
    }

    @Override // X.InterfaceC1344760kzP
    public final void LJIIIIZZ(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, int i, int i2) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
        if (interfaceC2259321DOl != null) {
            interfaceC2259321DOl.n0(buzModel, i, i2);
        }
    }
}
