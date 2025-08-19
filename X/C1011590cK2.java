package X;

import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.poi.dcard.DCardVHDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cK2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1011590cK2 {
    public final /* synthetic */ DCardVHDelegate LIZ;

    public C1011590cK2(DCardVHDelegate dCardVHDelegate) {
        this.LIZ = dCardVHDelegate;
    }

    public void onJsEvent(Js2NativeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.LIZ.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unhandled js event: ");
        sb.append(event);
        ALog.w(str, StringBuilderCache.release(sb));
    }

    public void LIZ(String scene, InterfaceC1012060cKn params, CompletionBlock<InterfaceC1012110cKs> callback) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1025120cfr c1025120cfr = this.LIZ.LIZIZ.c;
        if (c1025120cfr == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "No dcard vh delegate item fragment found.", null, 4, null);
        } else {
            ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class)).j5.postValue("trigger");
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1012110cKs.class), null, 2, null);
        }
    }
}
