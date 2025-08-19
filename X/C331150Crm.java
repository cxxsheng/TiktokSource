package X;

import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Crm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C331150Crm implements ControllerListener<ImageInfo> {
    public final List<String> LIZ;
    public final String LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final boolean LJ;

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageFailed(String str, Throwable th) {
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onRelease(String str) {
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onSubmit(String str, Object obj) {
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public void onIntermediateImageSet(String str, ImageInfo imageInfo) {
        Function0<Unit> function0 = this.LIZLLL;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        String strJoinToString$default;
        if (this.LJ) {
            C0D4L c0d4l = C0D4L.LIZ;
            List<String> list = this.LIZ;
            if (list != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            String str2 = this.LIZIZ;
            c0d4l.getClass();
            C0D4L.LJ(0, str2, strJoinToString$default, th);
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        if (this.LJ) {
            C0D4L c0d4l = C0D4L.LIZ;
            String str2 = this.LIZIZ;
            c0d4l.getClass();
            C0D4L.LJ(1, str2, null, null);
        }
        Function0<Unit> function0 = this.LIZJ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public C331150Crm(List<String> list, String str, Function0<Unit> function0, Function0<Unit> function02, boolean z) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = function0;
        this.LIZLLL = function02;
        this.LJ = z;
    }

    public /* synthetic */ C331150Crm(List list, String str, Function0 function0, boolean z, int i) {
        this((List<String>) list, str, (Function0<Unit>) ((i & 4) != 0 ? null : function0), (Function0<Unit>) null, (i & 16) != 0 ? true : z);
    }
}
