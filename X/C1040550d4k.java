package X;

import android.graphics.drawable.Animatable;
import com.facebook.imagepipeline.image.ImageInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0d4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040550d4k extends C1040560d4l {
    public final /* synthetic */ Function0<Unit> LIZIZ;
    public final /* synthetic */ Function0<Unit> LIZJ;

    @Override // X.C1040560d4l, com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        super.onFailure(str, th);
        this.LIZJ.invoke();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1040550d4k(String str, Function0<Unit> function0, Function0<Unit> function02) {
        super(str);
        this.LIZIZ = function0;
        this.LIZJ = function02;
    }

    @Override // X.C1040560d4l, com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final /* bridge */ /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
        onFinalImageSet(str, (ImageInfo) obj, animatable);
    }

    @Override // X.C1040560d4l
    public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        super.onFinalImageSet(str, imageInfo, animatable);
        this.LIZIZ.invoke();
    }
}
