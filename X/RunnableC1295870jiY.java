package X;

import Y.ACallableS28S1200000_27;
import android.graphics.Bitmap;
import androidx.core.util.Consumer;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.cut.VEMediaParserFrameProviderImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEMediaParser;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0jiY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1295870jiY implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ VEMediaParserFrameProviderImpl b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TaskCompletionSource<Bitmap> d;
    public final /* synthetic */ String e;

    public RunnableC1295870jiY(String str, VEMediaParserFrameProviderImpl vEMediaParserFrameProviderImpl, int i, TaskCompletionSource<Bitmap> taskCompletionSource, String str2) {
        this.a = str;
        this.b = vEMediaParserFrameProviderImpl;
        this.c = i;
        this.d = taskCompletionSource;
        this.e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (FileUtils.LJIILJJIL(this.a)) {
            UrlModel urlModel = new UrlModel();
            String strRelease = this.a;
            if (!FileAdapterUtils.LJIJJLI(strRelease)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(strRelease);
                strRelease = StringBuilderCache.release(sb);
            }
            urlModel.setUri(strRelease);
            urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(strRelease));
            final VEMediaParserFrameProviderImpl vEMediaParserFrameProviderImpl = this.b;
            int i = vEMediaParserFrameProviderImpl.e;
            final TaskCompletionSource<Bitmap> taskCompletionSource = this.d;
            final String str = this.e;
            AVFrescoHelper.loadBitmapSynchronized(urlModel, i, i, new Consumer() { // from class: X.0jiZ
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    RunnableC1295870jiY.LIZ(taskCompletionSource, vEMediaParserFrameProviderImpl, str, (Bitmap) obj, false);
                }
            });
            return;
        }
        VEMediaParser vEMediaParser = (VEMediaParser) ((LinkedHashMap) this.b.c).get(this.a);
        if (vEMediaParser == null) {
            VEMediaParserFrameProviderImpl vEMediaParserFrameProviderImpl2 = this.b;
            String str2 = this.a;
            vEMediaParser = new VEMediaParser();
            vEMediaParser.init(str2);
            vEMediaParserFrameProviderImpl2.c.put(str2, vEMediaParser);
        }
        TaskCompletionSource<Bitmap> taskCompletionSource2 = this.d;
        VEMediaParserFrameProviderImpl vEMediaParserFrameProviderImpl3 = this.b;
        LIZ(taskCompletionSource2, vEMediaParserFrameProviderImpl3, this.e, vEMediaParser.getVideoFrame(this.c, -1, vEMediaParserFrameProviderImpl3.e, vEMediaParserFrameProviderImpl3.b), true);
    }

    public static final void LIZ(TaskCompletionSource<Bitmap> taskCompletionSource, VEMediaParserFrameProviderImpl vEMediaParserFrameProviderImpl, String str, Bitmap bitmap, boolean z) {
        if (bitmap != null) {
            if (!bitmap.isRecycled() && z) {
                Task.call(new ACallableS28S1200000_27(vEMediaParserFrameProviderImpl, str, bitmap, 0), Task.BACKGROUND_EXECUTOR);
            }
            taskCompletionSource.LIZJ(bitmap);
            return;
        }
        taskCompletionSource.LIZIZ(new Exception());
    }
}
