package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.aio.channel.RpcException;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17gA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21132717gA<R> implements InterfaceC21133717gK<R> {
    public final /* synthetic */ C21133117gE LIZ = new C21133117gE();
    public final PublishSubject<R> LIZIZ;
    public final PublishSubject LIZJ;

    @Override // X.InterfaceC21133717gK
    public final void onClose() {
        this.LIZIZ.onComplete();
    }

    public C21132717gA() {
        PublishSubject<R> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        this.LIZIZ = publishSubjectCreate;
        this.LIZJ = publishSubjectCreate;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Reader@");
        sb.append(hashCode());
        sb.append(" (tag = ");
        sb.append(this.LIZ.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC21133717gK
    public final void LIZIZ(R data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ.onNext(data);
    }

    @Override // X.InterfaceC21133717gK
    public final void LIZ(String category, String message, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZIZ.onError(new RpcException(category, message, extra, null));
    }
}
