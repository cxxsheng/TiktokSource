package X;

import android.graphics.drawable.Drawable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.service.IEmojiService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0vav, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752420vav {
    public RemoteImageView LIZ;
    public Integer LIZIZ;
    public Integer LIZJ;
    public String LIZLLL;
    public UrlModel LJ;
    public UrlModel LJFF;
    public String LJIIIIZZ;
    public Drawable LJIIJ;
    public boolean LJIIJJI;
    public C1746200vQt LJIIL;
    public BaseControllerListener<ImageInfo> LJIILJJIL;
    public boolean LJI = true;
    public boolean LJII = true;
    public boolean LJIIIZ = true;
    public String LJIILIIL = "card";

    public final BaseControllerListener<ImageInfo> LIZ() {
        UrlModel urlModel;
        String uri;
        if (this.LJII && EmojiServiceProxy.get().LJIIJ(this.LJIILIIL)) {
            IEmojiService iEmojiService = EmojiServiceProxy.get();
            String str = this.LJIILIIL;
            String str2 = this.LJIIIIZZ;
            boolean zStartsWith$default = false;
            if (Intrinsics.areEqual(str, "card_preload")) {
                C1746200vQt c1746200vQt = this.LJIIL;
                if (c1746200vQt != null && (urlModel = c1746200vQt.LIZ) != null && (uri = urlModel.getUri()) != null) {
                    zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(uri, "file://", false, 2, null);
                }
            } else if (this.LJ != null) {
                zStartsWith$default = true;
            }
            return iEmojiService.LJFF(new C1752590vbC(str, str2, Boolean.valueOf(zStartsWith$default), this.LIZLLL, this.LJIIJJI, null, false, null, this.LJIILJJIL, 480));
        }
        return this.LJIILJJIL;
    }
}
