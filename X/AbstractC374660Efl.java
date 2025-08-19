package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0Efl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC374660Efl extends ViewModel implements CoroutineScope {
    public final CoroutineContext a = ViewModelKt.getViewModelScope(this).getCoroutineContext().plus(new C1791920wcd(CoroutineExceptionHandler.Key));
    public XrRingToneMediatorViewModel b;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a;
    }
}
