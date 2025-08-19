package X;

import Y.ACallableS399S0100000_12;
import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.performance.AlbumExecutors;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.vesdk.VEUtils;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jf8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501670Jf8 implements InterfaceC501660Jf7 {
    public final Context LIZ;
    public boolean LIZIZ;

    @Override // X.InterfaceC501660Jf7
    public final void LIZ() {
    }

    public C501670Jf8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = true;
    }

    @Override // X.InterfaceC501660Jf7
    public final void LIZIZ(final MediaModel mediaModel, long j, long j2, boolean z, HashMap<String, VEUtils.VEVideoFileInfo> map, final Function1<? super C0K3V, Unit> onSuccess, final Function1<? super C0K3V, Unit> onError) {
        final InterfaceC679930Qey interfaceC679930QeyLIZ;
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LIZIZ) {
            Context context = this.LIZ;
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = this.LIZ.getString(R.string.__res_0x7f116cb6);
            interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1202, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
        } else {
            interfaceC679930QeyLIZ = null;
        }
        Task.call(new ACallableS399S0100000_12(mediaModel, 6), AlbumExecutors.LIZ()).continueWith(new Continuation() { // from class: X.0JeN
            @Override // bolts.Continuation
            public final Object then(Task task) {
                String strLIZ;
                Integer num = (Integer) task.getResult();
                String fileLocalUriPath = mediaModel.getFileLocalUriPath();
                if (fileLocalUriPath != null) {
                    this.getClass();
                    strLIZ = C501650Jf6.LIZ(fileLocalUriPath);
                } else {
                    strLIZ = "error_path";
                }
                InterfaceC679930Qey interfaceC679930Qey = interfaceC679930QeyLIZ;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                if (num.intValue() >= 0) {
                    if (num.intValue() > 0) {
                        mediaModel.setDuration(num.intValue());
                    }
                    Function1<C0K3V, Unit> function1 = onSuccess;
                    this.getClass();
                    function1.invoke(new C0K3V(true, "Editor1VideoLegalChecker", System.currentTimeMillis() - jCurrentTimeMillis, strLIZ, 0, ""));
                    return null;
                }
                C418110GKw c418110GKw = C418110GKw.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                this.getClass();
                sb.append("Editor1VideoLegalChecker");
                sb.append(" ImportError:");
                sb.append(num);
                C1G59.LIZJ(c418110GKw, StringBuilderCache.release(sb));
                Function1<C0K3V, Unit> function12 = onError;
                this.getClass();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Intrinsics.checkNotNull(num);
                function12.invoke(new C0K3V(false, "Editor1VideoLegalChecker", jCurrentTimeMillis2, strLIZ, num.intValue(), ""));
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
