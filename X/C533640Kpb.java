package X;

import com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHotPageViewModel;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Kpb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533640Kpb extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ XrRingToneHotPageViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C533640Kpb(CoroutineExceptionHandler.Key key, XrRingToneHotPageViewModel xrRingToneHotPageViewModel) {
        super(key);
        this.a = xrRingToneHotPageViewModel;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        XrRingToneHotPageViewModel xrRingToneHotPageViewModel = this.a;
        xrRingToneHotPageViewModel.d = false;
        xrRingToneHotPageViewModel.f = true;
        List<? extends Music> listEmptyList = (List) xrRingToneHotPageViewModel.h.getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        xrRingToneHotPageViewModel.Zk1(listEmptyList, false);
    }
}
