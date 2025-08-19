package X;

import com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHistoryPageViewModel;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0KpV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533580KpV extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ XrRingToneHistoryPageViewModel a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C533580KpV(CoroutineExceptionHandler.Key key, XrRingToneHistoryPageViewModel xrRingToneHistoryPageViewModel) {
        super(key);
        this.a = xrRingToneHistoryPageViewModel;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        XrRingToneHistoryPageViewModel xrRingToneHistoryPageViewModel = this.a;
        xrRingToneHistoryPageViewModel.d = false;
        xrRingToneHistoryPageViewModel.f = true;
        List<? extends Music> listEmptyList = (List) xrRingToneHistoryPageViewModel.h.getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        xrRingToneHistoryPageViewModel.Zk1(listEmptyList, false);
    }
}
