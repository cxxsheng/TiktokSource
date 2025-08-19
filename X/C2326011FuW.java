package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.TipSugResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FuW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2326011FuW extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final InterfaceC2325711Fu2 a;
    public Call<TipSugResponse> b;

    public C2326011FuW(InterfaceC2325711Fu2 neiApi) {
        Intrinsics.checkNotNullParameter(neiApi, "neiApi");
        this.a = neiApi;
    }
}
