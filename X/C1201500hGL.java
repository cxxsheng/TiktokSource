package X;

import android.graphics.Bitmap;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.component.ui.input.state.ImageUploadStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0hGL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201500hGL extends C861450Xk4 {
    public final NextLiveData<Boolean> a = new NextLiveData<>(Boolean.FALSE);
    public final MutableLiveData<C1200360hEV> b = new MutableLiveData<>();
    public final MutableLiveData<ImageUploadStatus> c = new MutableLiveData<>(ImageUploadStatus.NORMAL);
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final NextLiveData<Unit> e = new NextLiveData<>();
    public final NextLiveData<Unit> f = new NextLiveData<>();
    public final NextLiveData<Function1<Boolean, Unit>> g = new NextLiveData<>();
    public final NextLiveData<Bitmap> h = new NextLiveData<>();
}
