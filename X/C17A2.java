package X;

import android.text.TextUtils;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17A2, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17A2 implements C17A9 {
    public final LottieAnimationView a;

    @Override // X.C17A9
    public final void LIZIZ(AbstractC1934607bB command) {
        Intrinsics.checkNotNullParameter(command, "command");
    }

    @Override // X.C17A9
    public final void LJFF() {
        this.a.setVisibility(8);
        this.a.setImageResource(0);
    }

    @Override // X.C17A9
    public final void LJIIIZ() {
        this.a.clearAnimation();
        this.a.setVisibility(4);
    }

    @Override // X.C17A9
    public final void LJIIIIZZ(float f) {
        this.a.setAlpha(f);
    }

    public C17A2(LottieAnimationView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
    }

    @Override // X.C17A9
    public final void LJIILIIL(int i) {
        this.a.setVisibility(0);
        this.a.setImageResource(i);
    }

    public final String LIZ(IImageModel iImageModel) {
        List<String> urls = iImageModel.getUrls();
        Intrinsics.checkNotNullExpressionValue(urls, "<get-urls>(...)");
        if (urls.isEmpty()) {
            return null;
        }
        return urls.get(0);
    }

    @Override // X.C17A9
    public final void LJIIJ(IImageModel image) {
        Intrinsics.checkNotNullParameter(image, "image");
        String strLIZ = LIZ(image);
        if (!TextUtils.isEmpty(strLIZ)) {
            this.a.setVisibility(0);
            ImageUtil.LJII(this.a, strLIZ);
        }
    }

    @Override // X.C17A9
    public final C17AP LJII(IImageModel anim, InterfaceC212565180i interfaceC212565180i) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        String strLIZ = LIZ(anim);
        if (TextUtils.isEmpty(strLIZ)) {
            return null;
        }
        this.a.setVisibility(0);
        this.a.clearAnimation();
        this.a.setImageResource(0);
        return C17AO.LIZ(this.a, strLIZ, interfaceC212565180i);
    }
}
