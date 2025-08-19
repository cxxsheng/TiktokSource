package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0kol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338160kol implements InterfaceC1338170kom {
    public static final C1338160kol LIZIZ = new C1338160kol();
    public final /* synthetic */ InterfaceC1338170kom LIZ = C1337690ko0.LIZIZ.LIZLLL();

    @Override // X.InterfaceC1338170kom
    public final AbsFlashMobDetailBottomSheet LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC1338170kom
    public final String LIZIZ(FlashMobDetailCommonData flashMobDetailCommonData) {
        Intrinsics.checkNotNullParameter(flashMobDetailCommonData, "<this>");
        return this.LIZ.LIZIZ(flashMobDetailCommonData);
    }

    @Override // X.InterfaceC1338170kom
    public final InterfaceC1668680tPr LIZJ(FeedParam feedParam, String str) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return this.LIZ.LIZJ(feedParam, str);
    }

    @Override // X.InterfaceC1338170kom
    public final KClass<? extends AbsFlashMobDetailBottomSheet> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC1338170kom
    public final InterfaceC1668680tPr LJ(FeedParam feedParam, String str) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return this.LIZ.LJ(feedParam, str);
    }

    @Override // X.InterfaceC1338170kom
    public final InterfaceC1668680tPr LJFF(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return this.LIZ.LJFF(feedParam);
    }

    @Override // X.InterfaceC1338170kom
    public final void LJI(InteractStickerStruct interactStickerStruct, Aweme aweme, HashMap<String, Object> map) {
        this.LIZ.LJI(interactStickerStruct, aweme, map);
    }
}
