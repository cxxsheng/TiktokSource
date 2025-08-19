package X;

import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.livesdk.interactivity.like.controller.DoubleLikeManager;
import com.bytedance.android.livesdk.message.model.DoubleLikeUserDetail;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rqa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608370rqa implements InterfaceC1608390rqc {
    public static final C1608370rqa a = new C1608370rqa();

    public final void LIZIZ(String str) {
        Spm.Companion.getClass();
        Spm spmLIZ = C1614140rzt.LIZ("a100.a100.a175.a999");
        spmLIZ.addArg("info", str);
        C928320a9j.LIZ(spmLIZ, "DoubleLikeTracer");
    }

    @Override // X.InterfaceC1608390rqc
    public final void LIZ(InterfaceC1608350rqY vm, int i) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDoubleLikeEnd, local like count is ");
        sb.append(i);
        LIZIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1608390rqc
    public final void LJIIIIZZ(DoubleLikeManager vm, C1597420rYv detail) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(detail, "detail");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDoubleLikeRenewalUpdate, detail info is ");
        sb.append(JsonUtil.toJSONString(detail));
        LIZIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1608390rqc
    public final void LJIIIZ(InterfaceC1608350rqY vm, List<? extends DoubleLikeUserDetail> userRank) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(userRank, "userRank");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDoubleLikeUserRankUpdate, list size is ");
        sb.append(userRank.size());
        LIZIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1608390rqc
    public final void LJIIJJI(InterfaceC1608350rqY vm, C1597420rYv detail) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(detail, "detail");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDoubleLikeStart, detail info is ");
        sb.append(JsonUtil.toJSONString(detail));
        LIZIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1608390rqc
    public final void LJII(DoubleLikeManager vm, int i, int i2, Text normalText, Text joinText) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(normalText, "normalText");
        Intrinsics.checkNotNullParameter(joinText, "joinText");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDoubleLikeSummary, local like count is ");
        sb.append(i);
        sb.append(", real double like count is ");
        sb.append(i2);
        LIZIZ(StringBuilderCache.release(sb));
    }
}
