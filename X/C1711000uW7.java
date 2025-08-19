package X;

import android.util.Pair;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.readstate.ReadStateViewModelV2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uW7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711000uW7 implements IRequestListener<Pair<List<? extends Long>, List<? extends Long>>> {
    public final Message a;
    public final /* synthetic */ ReadStateViewModelV2 b;

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError iMError) {
        Integer numValueOf;
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailure ");
        if (iMError != null) {
            numValueOf = Integer.valueOf(iMError.getCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004a A[PHI: r4
      0x004a: PHI (r4v4 java.util.List) = (r4v1 java.util.List), (r4v6 java.util.List) binds: [B:9:0x0048, B:7:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0050 A[PHI: r4
      0x0050: PHI (r4v3 java.util.List) = (r4v1 java.util.List), (r4v4 java.util.List) binds: [B:9:0x0048, B:11:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ff  */
    @Override // com.bytedance.im.core.client.callback.IRequestListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess(android.util.Pair<java.util.List<? extends java.lang.Long>, java.util.List<? extends java.lang.Long>> r12) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1711000uW7.onSuccess(java.lang.Object):void");
    }

    public C1711000uW7(ReadStateViewModelV2 readStateViewModelV2, Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.b = readStateViewModelV2;
        this.a = msg;
    }
}
