package Y;

import X.C0OY9;
import X.C21386718g2;
import com.bytedance.locallife.pdp.album.model.CustomAlbumViewModel;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class AConsumerS123S1100000_42 implements Consumer {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS123S1100000_42 aConsumerS123S1100000_42, Object obj) {
        C0OY9.LJIIJJI((C21386718g2[]) aConsumerS123S1100000_42.l1, aConsumerS123S1100000_42.s0, null);
    }

    public static final void accept$2(AConsumerS123S1100000_42 aConsumerS123S1100000_42, Object obj) {
        C0OY9.LJIIJJI((C21386718g2[]) aConsumerS123S1100000_42.l1, aConsumerS123S1100000_42.s0, (Throwable) obj);
    }

    public static final void accept$0(AConsumerS123S1100000_42 aConsumerS123S1100000_42, Object obj) {
        ((CustomAlbumViewModel) aConsumerS123S1100000_42.l1).k.put(aConsumerS123S1100000_42.s0, CustomAlbumViewModel.RequestStatus.FAIL);
        ((CustomAlbumViewModel) aConsumerS123S1100000_42.l1).j.setValue(aConsumerS123S1100000_42.s0);
        CustomAlbumViewModel customAlbumViewModel = (CustomAlbumViewModel) aConsumerS123S1100000_42.l1;
        String strValueOf = String.valueOf(((Throwable) obj).getMessage());
        customAlbumViewModel.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        customAlbumViewModel.l = strValueOf;
        ((CustomAlbumViewModel) aConsumerS123S1100000_42.l1).i.put(aConsumerS123S1100000_42.s0, Boolean.FALSE);
    }

    public AConsumerS123S1100000_42(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
