package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData;

/* renamed from: X.0YCj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC874540YCj {
    C892520Yt5 LIZ();

    void LIZIZ(InterfaceC537170KvI interfaceC537170KvI, CompletionBlock<C0YDN> completionBlock);

    void LIZJ(String str, InterfaceC537170KvI interfaceC537170KvI, CompletionBlock completionBlock);

    XContextProviderFactory LIZLLL();

    void LJ(OpenDetailData openDetailData, InterfaceC537170KvI interfaceC537170KvI, CompletionBlock<C0YDN> completionBlock);

    ContextProviderFactory getContextProviderFactory();
}
