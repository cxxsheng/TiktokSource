package X;

import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0eIY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1087550eIY {
    @Deprecated(message = "建议使用 onShareSuccessWithUser")
    void LIZ(SharePackage sharePackage);

    void LIZIZ(SharePackage sharePackage, List<? extends Object> list);

    void LIZJ(boolean z);

    void onChannelShare(String str, SharePackage sharePackage);

    void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1);

    boolean onPreShare(SharePackage sharePackage);

    void onShareCancel(SharePackage sharePackage);

    @Deprecated(message = "建议使用 onShareFailedWithUser")
    void onShareFailed(SharePackage sharePackage);

    void onShareSuccessWithUser(SharePackage sharePackage, List<? extends Object> list);
}
