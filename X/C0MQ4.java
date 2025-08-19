package X;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.contactpicker.utils.CommonExtKt;
import com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchListLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0MQ4, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MQ4 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ PickerSearchListLogic a;
    public final /* synthetic */ LifecycleCoroutineScope b;
    public final /* synthetic */ String c;

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchKeyword exception throw: ");
        sb.append(th);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        CommonExtKt.LIZIZ(this.a.getContactLoadResult(), this.b, new C0FDX(this.c, th, false));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MQ4(CoroutineExceptionHandler.Key key, PickerSearchListLogic pickerSearchListLogic, LifecycleCoroutineScope lifecycleCoroutineScope, String str) {
        super(key);
        this.a = pickerSearchListLogic;
        this.b = lifecycleCoroutineScope;
        this.c = str;
    }
}
