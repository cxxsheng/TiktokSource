package X;

import Y.AContinuationS183S0300000_12;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.search.component.ui.api.SearchImageUploadApi;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hEP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200300hEP {
    public static final /* synthetic */ int LJ = 0;
    public final Context LIZ;
    public C0ZJD<C1201480hGJ> LIZIZ;
    public C1201480hGJ LIZJ;
    public final MutableLiveData<Boolean> LIZLLL;

    public C1200300hEP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZLLL = new MutableLiveData<>();
    }

    public final void LIZ(Bitmap imageBitmap, Function1<? super C1201480hGJ, Unit> successCallback, Function2<? super C1201480hGJ, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(imageBitmap, "imageBitmap");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        C0ZJD<C1201480hGJ> c0zjd = this.LIZIZ;
        if (c0zjd != null) {
            c0zjd.a = true;
        }
        this.LIZJ = null;
        this.LIZLLL.setValue(Boolean.FALSE);
        if (!NetworkUtils.isNetworkAvailable(this.LIZ)) {
            if (function2 != null) {
                function2.invoke(null, 0);
            }
            this.LIZLLL.setValue(Boolean.TRUE);
        } else {
            this.LIZIZ = new C0ZJD<>();
            if (true ^ imageBitmap.isRecycled()) {
                ((SearchImageUploadApi) SearchApi.LJI().create(SearchImageUploadApi.class)).uploadImage(new TypedByteArray("image/jpeg", C1218180hhF.LIZJ(95, imageBitmap), "image"), imageBitmap.getWidth(), imageBitmap.getHeight()).continueWithTask(this.LIZIZ).continueWithTask(new AContinuationS183S0300000_12(this, function2, successCallback, 1), Task.UI_THREAD_EXECUTOR);
            }
        }
    }
}
