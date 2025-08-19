package X;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.contactpicker.utils.CommonExtKt;
import com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0MQ3, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MQ3 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ PickerListLogic a;
    public final /* synthetic */ LifecycleCoroutineScope b;
    public final /* synthetic */ boolean c;

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadData failed: ");
        sb.append(th);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        CommonExtKt.LIZIZ(this.a.getContactLoadResult(), this.b, new C0FDX(null, th, this.c));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MQ3(CoroutineExceptionHandler.Key key, PickerListLogic pickerListLogic, LifecycleCoroutineScope lifecycleCoroutineScope, boolean z) {
        super(key);
        this.a = pickerListLogic;
        this.b = lifecycleCoroutineScope;
        this.c = z;
    }
}
