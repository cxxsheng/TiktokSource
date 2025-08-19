package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;

/* renamed from: X.0TIC, reason: invalid class name */
/* loaded from: classes11.dex */
public class C0TIC implements InterfaceC750720TQd {
    public final /* synthetic */ long LIZ;
    public final /* synthetic */ C0TH7 LIZIZ;

    @Override // X.InterfaceC750720TQd
    public final void onGetVideoCoverFailed(int i) {
        if (!this.LIZIZ.F.getEditContextModel().isNavi2PublishPage()) {
            UIUtils.displayToast(C2317371Fga.LIZ, R.string.__res_0x7f116632);
        }
    }

    @Override // X.InterfaceC750720TQd
    public final void LIZIZ(C427880GjP c427880GjP) {
        Uri uriFromFile;
        C0T5A c0t5a = this.LIZIZ.C3;
        if (c0t5a != null) {
            c0t5a.LIZIZ = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generate cover success path: ");
        sb.append(c427880GjP.LIZ);
        C03I7.LIZ(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(c427880GjP.LIZ)) {
            this.LIZIZ.F.setVideoCoverPath(c427880GjP.LIZ);
            ImagePipeline imagePipeline = Fresco.getImagePipeline();
            String str = c427880GjP.LIZ;
            if (this.LIZIZ.F.getEditContextModel().isSkipEditExtractCover() && FileAdapterUtils.LJIJJLI(str)) {
                uriFromFile = Uri.parse(str);
            } else {
                uriFromFile = Uri.fromFile(new File(c427880GjP.LIZ));
            }
            imagePipeline.evictFromCache(uriFromFile);
            AVFrescoHelper.bindImage(this.LIZIZ.u, uriFromFile.toString());
            if (this.LIZIZ.x.getVisibility() == 0) {
                AVFrescoHelper.bindImage(this.LIZIZ.x, uriFromFile.toString());
            }
            C759160TjT.LIZ(this.LIZIZ.y);
            C0TH7 c0th7 = this.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("load video cover time = ");
            sb2.append(System.currentTimeMillis() - this.LIZ);
            c0th7.log(StringBuilderCache.release(sb2));
            return;
        }
        C0TH7 c0th72 = this.LIZIZ;
        Bitmap bitmap = c427880GjP.LIZIZ;
        c0th72.K = bitmap;
        C757600Tgx.LJ(new C0TIB(this, this.LIZ), bitmap);
    }

    public C0TIC(C0TH7 c0th7, long j) {
        this.LIZIZ = c0th7;
        this.LIZ = j;
    }
}
