package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.closefriends.camera.publish.PublishFileSaveHandler$saveFileForPublish$1;
import com.ss.android.ugc.closefriends.editor.MomentEdit;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0w4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770950w4o {
    public final CoroutineScope LIZ;
    public final MutableSharedFlow<String> LIZIZ;
    public String LIZJ;

    public final Flow<String> LIZIZ() {
        String str = this.LIZJ;
        if (str == null) {
            return this.LIZIZ;
        }
        return FlowKt.flowOf(str);
    }

    public C1770950w4o(CoroutineScope externalScope) {
        Intrinsics.checkNotNullParameter(externalScope, "externalScope");
        this.LIZ = externalScope;
        this.LIZIZ = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5, null);
    }

    public final void LIZ(boolean z) {
        if (z && FileUtils.LIZJ(this.LIZJ)) {
            FileUtils.LJIJI(this.LIZJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel delete path file: ");
            sb.append(this.LIZJ);
            C1771850w6G.LJII(StringBuilderCache.release(sb));
        }
        this.LIZJ = null;
    }

    public final void LIZJ(MomentShootInfo momentShootInfo, MomentEdit momentEdit, CompositeDisposable compositeDisposable, boolean z) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        BuildersKt__Builders_commonKt.launch$default(this.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PublishFileSaveHandler$saveFileForPublish$1(momentShootInfo, momentEdit, z, this, compositeDisposable, null), 2, null);
    }
}
