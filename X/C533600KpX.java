package X;

import com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneCollectPageViewModel;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0KpX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533600KpX extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ XrRingToneCollectPageViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C533600KpX(CoroutineExceptionHandler.Key key, XrRingToneCollectPageViewModel xrRingToneCollectPageViewModel) {
        super(key);
        this.a = xrRingToneCollectPageViewModel;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        XrRingToneCollectPageViewModel xrRingToneCollectPageViewModel = this.a;
        xrRingToneCollectPageViewModel.d = false;
        xrRingToneCollectPageViewModel.f = true;
        List<? extends Music> listEmptyList = (List) xrRingToneCollectPageViewModel.h.getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        xrRingToneCollectPageViewModel.Zk1(listEmptyList, false);
    }
}
