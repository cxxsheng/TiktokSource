package Y;

import X.C08VT;
import X.InterfaceC700130RRo;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.search.SearchGenericEffectViewModel;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel;

/* loaded from: classes31.dex */
public class AObjectS354S0200000_36 implements C08VT {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS354S0200000_36 aObjectS354S0200000_36, Object obj) {
        SearchGenericEffectViewModel searchGenericEffectViewModel = (SearchGenericEffectViewModel) aObjectS354S0200000_36.l0;
        if (!searchGenericEffectViewModel.y) {
            searchGenericEffectViewModel.bl1(((IGenericEffectDataManager) aObjectS354S0200000_36.l1).getConfigure().LIZ);
            ((SearchGenericEffectViewModel) aObjectS354S0200000_36.l0).y = true;
        }
    }

    public static final void onChanged$1(AObjectS354S0200000_36 aObjectS354S0200000_36, Object obj) {
        SearchStickerViewModel searchStickerViewModel = (SearchStickerViewModel) aObjectS354S0200000_36.l0;
        if (!searchStickerViewModel.G) {
            searchStickerViewModel.el1(((InterfaceC700130RRo) aObjectS354S0200000_36.l1).getConfigure().LIZ);
            ((SearchStickerViewModel) aObjectS354S0200000_36.l0).G = true;
        }
    }

    public AObjectS354S0200000_36(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
