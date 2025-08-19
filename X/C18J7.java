package X;

import Y.ACallableS137S0200000_44;
import Y.AContinuationS321S0200000_44;
import Y.AContinuationS688S0100000_44;
import android.content.ContentResolver;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18J7, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18J7<TTaskResult, TContinuationResult> implements Continuation {
    public final /* synthetic */ CompletionBlock<C18GT> a;
    public final /* synthetic */ C18J6 b;
    public final /* synthetic */ C18J2 c;
    public final /* synthetic */ ContentResolver d;

    public C18J7(ContentResolver contentResolver, C18J6 c18j6, C18J2 c18j2, CompletionBlock completionBlock) {
        this.a = completionBlock;
        this.b = c18j6;
        this.c = c18j2;
        this.d = contentResolver;
    }

    @Override // bolts.Continuation
    public final Object then(Task task) {
        if (task.isFaulted()) {
            Exception error = task.getError();
            CompletionBlock<C18GT> completionBlock = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("read calender failed. id = ");
            sb.append(this.b.getIdentifier());
            sb.append(" , error msg = ");
            sb.append(error.getMessage());
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, StringBuilderCache.release(sb), null, 4, null);
        } else {
            Object result = task.getResult();
            if (Intrinsics.areEqual(result, Boolean.TRUE)) {
                C18J2 c18j2 = this.c;
                C18J6 c18j6 = this.b;
                CompletionBlock<C18GT> completionBlock2 = this.a;
                ContentResolver contentResolver = this.d;
                c18j2.getClass();
                Task.callInBackground(new ACallableS137S0200000_44(c18j6, contentResolver, 12)).continueWith(new AContinuationS321S0200000_44(completionBlock2, c18j6, 2), Task.UI_THREAD_EXECUTOR);
            } else if (Intrinsics.areEqual(result, Boolean.FALSE)) {
                C18J2 c18j22 = this.c;
                C18J6 c18j62 = this.b;
                CompletionBlock<C18GT> completionBlock3 = this.a;
                ContentResolver contentResolver2 = this.d;
                c18j22.getClass();
                Task.callInBackground(new ACallableS137S0200000_44(c18j62, contentResolver2, 11)).continueWith(new AContinuationS688S0100000_44(completionBlock3, 9), Task.UI_THREAD_EXECUTOR);
            }
        }
        return Unit.INSTANCE;
    }
}
