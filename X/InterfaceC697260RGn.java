package X;

import android.view.View;
import com.ss.android.ugc.aweme.sticker.view.api.StickerViewState;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0RGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC697260RGn extends C0RS8, C0RO6 {
    void I3(Function1<? super List<View>, Unit> function1);

    Observable<StickerViewState> LJLIL();

    C0RGC getStickerSearchView();

    void hide();

    boolean isShowing();

    void prepare();

    void rb(boolean z);

    void sh(Function1<? super EffectCategoryModel, Boolean> function1);

    void show();

    void showSearchStickerPanel();

    View zo();
}
