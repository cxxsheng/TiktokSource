package X;

import Y.AConsumerS126S0100000_39;
import com.bytedance.gamecp.cloudgame_impl.helper.GamePackageScriptHelper;
import com.bytedance.gamecp.cloudgame_impl.jsb.GameGetXplayGamePackageScriptResultModel;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.129Z, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C129Z extends AbstractC1415050mom<JsonObject, GameGetXplayGamePackageScriptResultModel> {
    public final WeakReference<C19758012Bz> a;

    public C129Z(WeakReference<C19758012Bz> runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        BehaviorSubject<List<C197524129v>> behaviorSubject;
        CGRuntimeProvider cGRuntimeProvider;
        AnonymousClass1258 anonymousClass1258LJJIJL;
        GamePackageScriptHelper gamePackageScriptHelper;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C19758012Bz c19758012Bz = this.a.get();
        T tSubscribe = 0;
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL()) != null && (gamePackageScriptHelper = anonymousClass1258LJJIJL.LJIIL) != null) {
            behaviorSubject = gamePackageScriptHelper.e;
        } else {
            behaviorSubject = null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (behaviorSubject != null) {
            tSubscribe = behaviorSubject.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(objectRef, (Ref.ObjectRef<Disposable>) this, (C129Z) 145), 114), new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(objectRef, (Ref.ObjectRef<Disposable>) this, (C129Z) 146), 114));
        }
        objectRef.element = tSubscribe;
    }
}
