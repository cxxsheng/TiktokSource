package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.sticker.prop.presenter.LiteStickerPropDetailViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.020g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5603020g {
    @JvmStatic
    public static LiteStickerPropDetailViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (LiteStickerPropDetailViewModel) ViewModelProviders.of(activity).get(LiteStickerPropDetailViewModel.class);
    }
}
