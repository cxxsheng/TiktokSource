package Y;

import X.C1849350y7G;
import X.C1849360y7H;
import android.net.Uri;
import android.os.Bundle;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.quickshare.data.IFeedGuideShareDataFetcher;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.VoipSchema;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AContinuationS73S0400000_36 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS73S0400000_36 aContinuationS73S0400000_36, Task task) {
        C1849350y7G c1849350y7G = (C1849350y7G) aContinuationS73S0400000_36.l0;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) aContinuationS73S0400000_36.l1;
        Function1 function1 = (Function1) aContinuationS73S0400000_36.l2;
        Function1 function12 = (Function1) aContinuationS73S0400000_36.l3;
        c1849350y7G.getClass();
        IFeedGuideShareDataFetcher.DefaultImpls.LIZ(c1849350y7G, copyOnWriteArrayList, function1, function12);
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS73S0400000_36 aContinuationS73S0400000_36, Task task) {
        C1849360y7H c1849360y7H = (C1849360y7H) aContinuationS73S0400000_36.l0;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) aContinuationS73S0400000_36.l1;
        Function1 function1 = (Function1) aContinuationS73S0400000_36.l2;
        Function1 function12 = (Function1) aContinuationS73S0400000_36.l3;
        c1849360y7H.getClass();
        IFeedGuideShareDataFetcher.DefaultImpls.LIZ(c1849360y7H, copyOnWriteArrayList, function1, function12);
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS73S0400000_36 aContinuationS73S0400000_36, Task task) {
        Integer num = (Integer) task.getResult();
        if (num != null) {
            if (num.intValue() == 2) {
                VoipSchema voipSchema = (VoipSchema) aContinuationS73S0400000_36.l0;
                String conversationId = ((SessionInfo) aContinuationS73S0400000_36.l1).getConversationId();
                boolean zIsGroupChat = ((SessionInfo) aContinuationS73S0400000_36.l1).isGroupChat();
                String string = ((Bundle) aContinuationS73S0400000_36.l2).getString("entrance_key", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = ((Bundle) aContinuationS73S0400000_36.l2).getString("enter_from", "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                voipSchema.logChatVideoCallClick(conversationId, zIsGroupChat, "audio", string, GeckoXAdapter.INVALID_BUCKET_ID, string2);
                VoipSchema voipSchema2 = (VoipSchema) aContinuationS73S0400000_36.l0;
                Uri uri = (Uri) aContinuationS73S0400000_36.l3;
                Intrinsics.checkNotNull(uri);
                return voipSchema2.doAudioCall(uri, (Bundle) aContinuationS73S0400000_36.l2);
            }
            if (num.intValue() == 1) {
                VoipSchema voipSchema3 = (VoipSchema) aContinuationS73S0400000_36.l0;
                String conversationId2 = ((SessionInfo) aContinuationS73S0400000_36.l1).getConversationId();
                boolean zIsGroupChat2 = ((SessionInfo) aContinuationS73S0400000_36.l1).isGroupChat();
                String string3 = ((Bundle) aContinuationS73S0400000_36.l2).getString("entrance_key", "");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = ((Bundle) aContinuationS73S0400000_36.l2).getString("enter_from", "");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                voipSchema3.logChatVideoCallClick(conversationId2, zIsGroupChat2, UGCMonitor.TYPE_VIDEO, string3, GeckoXAdapter.INVALID_BUCKET_ID, string4);
                VoipSchema voipSchema4 = (VoipSchema) aContinuationS73S0400000_36.l0;
                Uri uri2 = (Uri) aContinuationS73S0400000_36.l3;
                Intrinsics.checkNotNull(uri2);
                return voipSchema4.doVideoCall(uri2, (Bundle) aContinuationS73S0400000_36.l2);
            }
        }
        return Task.forResult(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AContinuationS73S0400000_36(Object obj, C1849350y7G c1849350y7G, CopyOnWriteArrayList<FastShareTarget> copyOnWriteArrayList, Function1<? super List<FastShareTarget>, Unit> function1, Function1<? super Throwable, Unit> function12) {
        this.$t = function12;
        this.l0 = obj;
        this.l1 = c1849350y7G;
        this.l2 = copyOnWriteArrayList;
        this.l3 = function1;
    }
}
