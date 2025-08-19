package X;

import Y.ACallableS17S1100000_27;
import Y.ACallableS414S0100000_27;
import Y.AContinuationS675S0100000_27;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.cut.videoeditv2.VEVideoEditViewV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEMediaParser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0jiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295840jiV implements ByteXGenericLifecycleObserver {
    public boolean a;
    public final Map<String, VEMediaParser> b;
    public final ExecutorService c;
    public final List<C1894850zIe> d;
    public final List<Task<Bitmap>> e;
    public final List<Long> f;
    public final Lazy g;
    public int h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            releaseFrames();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void releaseFrames() {
        Task.callInBackground(new ACallableS414S0100000_27(this, 30));
    }

    public final void LIZ() {
        Iterator<C1894850zIe> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        ((ArrayList) this.d).clear();
        ((ArrayList) this.e).clear();
    }

    public final void LIZJ() {
        if (((ArrayList) this.e).isEmpty()) {
            LIZLLL();
        } else {
            Task.whenAllResult(this.e).continueWith(new AContinuationS675S0100000_27(this, 3), Task.BACKGROUND_EXECUTOR);
            ((ArrayList) this.e).clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL() {
        Iterator it = ((LinkedHashMap) this.b).entrySet().iterator();
        while (it.hasNext()) {
            Object key = ((Map.Entry) it.next()).getKey();
            VEMediaParser vEMediaParser = (VEMediaParser) ((LinkedHashMap) this.b).get(key);
            if (vEMediaParser != null) {
                this.b.put(key, null);
                vEMediaParser.release();
            }
        }
    }

    public C1295840jiV(Context context, VEVideoEditViewV2 view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = new LinkedHashMap();
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(context, 219));
        this.h = C423810Gcq.LIZ(56.0d);
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        if (context instanceof AppCompatActivity) {
            C0R66.LJI(view, (ComponentActivity) context).getLifecycle().addObserver(this);
        }
    }

    public final void LIZIZ(final int i, final String str, final int i2, final InterfaceC1295860jiX interfaceC1295860jiX, final boolean z) {
        Task task;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = -1L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(i2);
        final String strRelease = StringBuilderCache.release(sb);
        if (((C1295790jiQ) this.g.getValue()).LJ(strRelease)) {
            task = Task.callInBackground(new ACallableS17S1100000_27(this, strRelease, 5));
            Intrinsics.checkNotNullExpressionValue(task, "callInBackground(...)");
        } else {
            longRef.element = System.currentTimeMillis();
            final VEMediaParser vEMediaParser = (VEMediaParser) ((LinkedHashMap) this.b).get(str);
            if (vEMediaParser == null) {
                vEMediaParser = new VEMediaParser();
                vEMediaParser.init(str);
                this.b.put(str, vEMediaParser);
            }
            C1894850zIe c1894850zIe = new C1894850zIe();
            ((ArrayList) this.d).add(c1894850zIe);
            final C1894860zIf c1894860zIfLIZ = c1894850zIe.LIZ();
            Intrinsics.checkNotNullExpressionValue(c1894860zIfLIZ, "getToken(...)");
            final int i3 = this.h;
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.c.execute(new Runnable() { // from class: X.0jib
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r5 = this;
                        X.0zIf r0 = r1
                        boolean r0 = r0.LIZ()
                        if (r0 == 0) goto Le
                        bolts.TaskCompletionSource<android.graphics.Bitmap> r0 = r2
                        r0.LIZ()
                        return
                    Le:
                        int r0 = r3
                        if (r0 > 0) goto L18
                        bolts.TaskCompletionSource<android.graphics.Bitmap> r0 = r2
                        r0.LIZ()
                        return
                    L18:
                        X.0jiV r0 = r4
                        java.lang.String r1 = r5
                        r0.getClass()
                        boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r1)
                        r4 = 1
                        r3 = 0
                        if (r0 == 0) goto L82
                        android.graphics.BitmapFactory$Options r0 = new android.graphics.BitmapFactory$Options
                        r0.<init>()
                        r0.inJustDecodeBounds = r4
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r1, r0)
                        java.lang.String r1 = r0.outMimeType
                        boolean r0 = android.text.TextUtils.isEmpty(r1)
                        if (r0 != 0) goto L82
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                        java.lang.String r0 = "png"
                        boolean r0 = kotlin.text.StringsKt.contains(r1, r0, r4)
                        if (r0 != 0) goto L54
                        java.lang.String r0 = "jpg"
                        boolean r0 = kotlin.text.StringsKt.contains(r1, r0, r4)
                        if (r0 != 0) goto L54
                        java.lang.String r0 = "jpeg"
                        boolean r0 = kotlin.text.StringsKt.contains(r1, r0, r4)
                        if (r0 == 0) goto L82
                    L54:
                        java.lang.String r2 = r5
                        r0 = 2
                        int[] r1 = new int[r0]
                        int r0 = r3
                        r1[r3] = r0
                        r1[r4] = r0
                        android.graphics.Bitmap r4 = X.C540660L2f.LIZ(r2, r1)
                    L63:
                        if (r4 == 0) goto L92
                        boolean r0 = r4.isRecycled()
                        if (r0 != 0) goto L7c
                        Y.ACallableS28S1200000_27 r3 = new Y.ACallableS28S1200000_27
                        X.0jiV r2 = r4
                        java.lang.String r1 = r8
                        r0 = 1
                        r3.<init>(r2, r1, r4, r0)
                        java.util.concurrent.ExecutorService r0 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getIOExecutor()
                        bolts.Task.call(r3, r0)
                    L7c:
                        bolts.TaskCompletionSource<android.graphics.Bitmap> r0 = r2
                        r0.LIZJ(r4)
                        return
                    L82:
                        com.ss.android.vesdk.VEMediaParser r4 = r6
                        int r3 = r7
                        int r2 = r3
                        X.0jiV r0 = r4
                        boolean r1 = r0.a
                        r0 = -1
                        android.graphics.Bitmap r4 = r4.getVideoFrame(r3, r0, r2, r1)
                        goto L63
                    L92:
                        bolts.TaskCompletionSource<android.graphics.Bitmap> r1 = r2
                        java.lang.Exception r0 = new java.lang.Exception
                        r0.<init>()
                        r1.LIZIZ(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1295900jib.run():void");
                }
            });
            task = taskCompletionSource.getTask();
            Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
            ((ArrayList) this.e).add(task);
        }
        task.continueWith(new Continuation() { // from class: X.0jiW
            @Override // bolts.Continuation
            public final Object then(Task task2) {
                if (task2.isFaulted() && z) {
                    this.LIZIZ(i, str, i2, interfaceC1295860jiX, false);
                } else {
                    Bitmap bitmap = (Bitmap) task2.getResult();
                    if (bitmap != null && (!bitmap.isRecycled())) {
                        InterfaceC1295860jiX interfaceC1295860jiX2 = interfaceC1295860jiX;
                        Ref.LongRef longRef2 = longRef;
                        C1295840jiV c1295840jiV = this;
                        interfaceC1295860jiX2.LIZ(bitmap);
                        if (longRef2.element != -1) {
                            ((ArrayList) c1295840jiV.f).add(Long.valueOf(System.currentTimeMillis() - longRef2.element));
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
