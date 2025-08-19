package X;

import android.graphics.Bitmap;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.dsp.bridge.image.picker.SupportFileExtension;

/* renamed from: X.0KyO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539090KyO extends ViewModel {
    public final MutableLiveData<C539050KyK<Bitmap>> a = new MutableLiveData<>();
    public final MutableLiveData<C539050KyK<String>> b = new MutableLiveData<>();
    public SupportFileExtension c = SupportFileExtension.PNG;
    public long d;
}
