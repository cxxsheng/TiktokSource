package X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.adapter.IHorizonProvider;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.livephoto.LivePhotoPlayer;
import com.bytedance.android.horizon.vm.HorizonVHOwner;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tHU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663490tHU implements IHorizonProvider<C1663690tHo> {
    public final C1663090tGq LIZ;

    @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
    public final void LIZ(HorizonPagerAdapter.Holder holder) {
        C1663500tHV.LJFF(holder);
    }

    @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
    public final void LJIIIIZZ(HorizonPagerAdapter.Holder holder) {
        C1663500tHV.LJI(holder);
    }

    @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
    public final String LJIILIIL(HorizonPagerAdapter.Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return "livePhoto";
    }

    public C1663490tHU(C1663090tGq ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ = ability;
    }

    @Override // X.InterfaceC1664070tIQ
    public final InterfaceC1660870tDG LIZIZ(C1662890tGW vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vhContext.LIZIZ, R.id.pa__res_0x7f0a6645);
        HorizonParams horizonParams = vhContext.LIZLLL;
        Intrinsics.checkNotNull(horizonParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams");
        HorizonEnterFrom horizonEnterFrom = ((CommonHorizonParams) horizonParams).LIZIZ().LJJJ;
        long j = C1664860tJh.LIZ;
        C1663540tHZ c1663540tHZ = new C1663540tHZ(String.valueOf(horizonEnterFrom));
        c1663540tHZ.LJI = 1.0f;
        c1663540tHZ.LJ = j;
        c1663540tHZ.LJFF = j;
        c1663540tHZ.LIZLLL = C014U.LIZ();
        c1663540tHZ.LIZJ = false;
        final C1663090tGq c1663090tGq = this.LIZ;
        c1663090tGq.getClass();
        c1663540tHZ.LIZIZ = new Function2<LightenImageRequestBuilder, Object, Unit>() { // from class: X.0tGt
            @Override // kotlin.jvm.functions.Function2
            public final Unit invoke(LightenImageRequestBuilder lightenImageRequestBuilder, Object obj) {
                Bitmap coverBitmap;
                LightenImageRequestBuilder builder = lightenImageRequestBuilder;
                Intrinsics.checkNotNullParameter(builder, "builder");
                SlidesDetailParams slidesDetailParams = c1663090tGq.LIZ;
                if (slidesDetailParams != null && (coverBitmap = slidesDetailParams.getCoverBitmap()) != null && !coverBitmap.isRecycled()) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(coverBitmap);
                    ScaleType scaleType = ScaleType.CENTER_CROP;
                    builder.LJIIZILJ = bitmapDrawable;
                    builder.LJIJ = scaleType;
                    builder.LJIILLIIL = 0;
                }
                return Unit.INSTANCE;
            }
        };
        C1663550tHa c1663550tHa = new C1663550tHa(c1663540tHZ);
        Intrinsics.checkNotNull(viewGroup);
        return new C1662640tG7(vhContext, new LivePhotoPlayer(new C1663480tHT(c1663550tHa, viewGroup, vhContext.LIZJ, vhContext.LJ)));
    }

    @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
    public final void LJIIJ(HorizonPagerAdapter.Holder holder, boolean z) {
        C1663500tHV.LJ(holder, z);
    }

    @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
    public final void LJIIJJI(HorizonPagerAdapter.Holder holder, int i) {
        C1663500tHV.LIZIZ(holder, i);
    }

    @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
    public final void LJIILL(HorizonPagerAdapter.Holder holder, int i) {
        C1663500tHV.LIZLLL(holder, i);
    }

    @Override // X.InterfaceC1664060tIP
    public final AbstractC1663820tI1 LIZLLL(HorizonStruct item, HorizonParams params) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(params, "params");
        return null;
    }

    @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
    public final HorizonPagerAdapter.Holder LJIIL(ViewGroup parent, HorizonParams params) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(params, "params");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d27f8, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        final C1662890tGW c1662890tGW = new C1662890tGW(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, params.LIZLLL(), params, new HorizonVHOwner(params.LIZLLL()));
        C1663630tHi c1663630tHi = new C1663630tHi(c1662890tGW) { // from class: X.0tHo
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1662890tGW);
                Intrinsics.checkNotNullParameter(c1662890tGW, "vhContext");
            }
        };
        c1663630tHi.LIZ(this.LIZ.LIZJ(c1662890tGW));
        return c1663630tHi;
    }

    @Override // X.InterfaceC1664060tIP
    public final boolean LIZJ(HorizonStruct item, int i, HorizonParams params) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LIZ(item, params);
    }

    @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
    public final void LJIIIZ(HorizonPagerAdapter.Holder holder, HorizonStruct data, HorizonParams params) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZIZ().LIZ && holder.h == null) {
            holder.h = LIZIZ(holder.j);
        }
        C1663500tHV.LIZ(holder, data, params);
    }

    @Override // com.bytedance.android.horizon.adapter.IHorizonProvider
    public final void LJIILJJIL(HorizonPagerAdapter.Holder holder, int i, float f, int i2) {
        C1663500tHV.LIZJ(holder, i, f, i2);
    }
}
