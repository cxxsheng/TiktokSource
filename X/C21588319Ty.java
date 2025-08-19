package X;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Ty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21588319Ty implements IVideoConvertPhotoService {
    public static final C21588319Ty LIZIZ = new C21588319Ty();
    public final /* synthetic */ IVideoConvertPhotoService LIZ = PhotosService.LIZIZ.LJJJJIZL();

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final boolean LIZ(Bundle bundle) {
        return this.LIZ.LIZ(bundle);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final SpannableStringBuilder LIZIZ(Context context, Aweme aweme, String str, Integer num, boolean z, int i, Integer num2, boolean z2, Integer num3, Function0<Boolean> clickIntercept) {
        Intrinsics.checkNotNullParameter(clickIntercept, "clickIntercept");
        return this.LIZ.LIZIZ(context, aweme, str, num, z, i, num2, z2, num3, clickIntercept);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final boolean LIZJ(Context context, Aweme aweme, String str) {
        return this.LIZ.LIZJ(context, aweme, str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final void LIZLLL(Aweme aweme) {
        this.LIZ.LIZLLL(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final boolean LJ(SpannableStringBuilder spannableStringBuilder) {
        return this.LIZ.LJ(spannableStringBuilder);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final void LJFF(Aweme aweme, Context context, Function2<? super String, ? super String, ? extends Object> appendParam) {
        Intrinsics.checkNotNullParameter(appendParam, "appendParam");
        this.LIZ.LJFF(aweme, context, appendParam);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final void LJI(Context context, Bundle bundle) {
        this.LIZ.LJI(context, bundle);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final boolean LJII(Aweme aweme) {
        return this.LIZ.LJII(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final IVideoConvertPhotoService.JumpTargetType LJIIIIZZ(Aweme aweme) {
        return this.LIZ.LJIIIIZZ(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService
    public final void init() {
        this.LIZ.init();
    }
}
