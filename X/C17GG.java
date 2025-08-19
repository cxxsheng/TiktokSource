package X;

import Y.AConsumerS130S0100000_43;
import Y.ARunnableS174S0200000_43;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenuelink.multimsg.MultiMsgManager$addMessageListener$1;
import com.bytedance.android.livesdk.link.model.bridge.IRtmMessageBridge;
import com.bytedance.live.kmp.message.MessageDescriptorImpl;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17GG, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17GG extends C20914716m6 implements C17GK, InterfaceC20932416ox {
    public final InterfaceC20923716nY a;
    public final InterfaceC1641580si9 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final C17HG f;
    public final HashMap<String, Set<InterfaceC20962716tq>> g;
    public final CopyOnWriteArraySet<InterfaceC20962616tp> h;
    public final C17HB i;
    public final HashMap<String, CompositeDisposable> j;
    public final ConcurrentHashMap<Long, Integer> k;

    @Override // X.InterfaceC20932416ox
    public final void LIZJ() {
        InterfaceC20923716nY interfaceC20923716nY;
        if (this.c && (interfaceC20923716nY = this.a) != null) {
            interfaceC20923716nY.LLIZ(this);
        }
    }

    @Override // X.InterfaceC20932416ox
    public final void LJIILJJIL() {
        InterfaceC20923716nY interfaceC20923716nY;
        if (this.c && (interfaceC20923716nY = this.a) != null) {
            interfaceC20923716nY.LJLILLLLZI(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C17GK
    public final void LJIIJ(C14SL<?, ? extends Exception> result) {
        C17GJ c17gj;
        InterfaceC1638720sdX interfaceC1638720sdX;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof C14SK) {
            V v = ((C14SK) result).LIZIZ;
            if ((v instanceof C17GJ) && (interfaceC1638720sdX = (c17gj = (C17GJ) v).LIZIZ) != null) {
                LJIIZILJ(1, interfaceC1638720sdX, c17gj.LIZ);
                return;
            }
            return;
        }
        if (result instanceof C14SN) {
            result.getClass();
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public C17GG(InterfaceC20923716nY interfaceC20923716nY) {
        boolean z;
        Integer numLIZ;
        Integer numLIZ2;
        this.a = interfaceC20923716nY;
        InterfaceC15980067j.LJJLIL.getClass();
        this.b = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        C0QEM c0qem = C0QEM.LIZ;
        c0qem.getClass();
        ReadOnlyProperty readOnlyProperty = C0QEM.LIZJ;
        KProperty<?>[] kPropertyArr = C0QEM.LIZIZ;
        boolean z2 = false;
        C0QEN c0qen = (C0QEN) readOnlyProperty.getValue(c0qem, kPropertyArr[0]);
        if (c0qen != null && (numLIZ2 = c0qen.LIZ()) != null && (numLIZ2.intValue() & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        readOnlyProperty.getValue(c0qem, kPropertyArr[0]);
        this.d = true;
        C0QEN c0qen2 = (C0QEN) readOnlyProperty.getValue(c0qem, kPropertyArr[0]);
        if (c0qen2 != null && (numLIZ = c0qen2.LIZ()) != null && numLIZ.intValue() == 3) {
            z2 = true;
        }
        this.e = z2;
        this.f = new C17HG(this);
        this.g = new HashMap<>();
        this.h = new CopyOnWriteArraySet<>();
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.i = new C17HB(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor);
        this.j = new HashMap<>();
        this.k = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.17GI] */
    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void onUserBinaryMessageReceived(String str, final ByteBuffer byteBuffer) {
        if (this.c && byteBuffer != null) {
            final C17HB c17hb = this.i;
            final ?? r2 = new C17HF<ByteBuffer, C17GJ>() { // from class: X.17GI
                @Override // X.C17HF
                public final void LIZIZ(ByteBuffer byteBuffer2) {
                    boolean z;
                    InterfaceC1628180sMX interfaceC1628180sMXLJIIL;
                    InterfaceC1638720sdX interfaceC1638720sdXLIZ;
                    ByteBuffer params = byteBuffer2;
                    Intrinsics.checkNotNullParameter(params, "params");
                    int iRemaining = params.remaining();
                    byte[] bArr = new byte[iRemaining];
                    params.get(bArr);
                    if (iRemaining == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        C14SN c14sn = new C14SN(new Exception("RtcMsgTask-->bytes is empty"));
                        C17HJ<INPUT, OUTPUT, C17HF<INPUT, OUTPUT>> c17hj = this.LIZ;
                        c17hj.getClass();
                        c17hj.LIZLLL.transition(new C17HL(c14sn), null);
                        return;
                    }
                    IRtmMessageBridge iRtmMessageBridge = (IRtmMessageBridge) C21248617yr.LIZJ(bArr, IRtmMessageBridge.class);
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1628390sMs interfaceC1628390sMs = (InterfaceC1628390sMs) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1628390sMs.class);
                    if (interfaceC1628390sMs != null && (interfaceC1628180sMXLJIIL = interfaceC1628390sMs.LJIIL()) != null && (interfaceC1638720sdXLIZ = interfaceC1628180sMXLJIIL.LIZ(iRtmMessageBridge)) != null) {
                        C14SK c14sk = new C14SK(new C17GJ(iRtmMessageBridge, interfaceC1638720sdXLIZ));
                        C17HJ<INPUT, OUTPUT, C17HF<INPUT, OUTPUT>> c17hj2 = this.LIZ;
                        c17hj2.getClass();
                        c17hj2.LIZLLL.transition(new C17HL(c14sk), null);
                        return;
                    }
                    C14SN c14sn2 = new C14SN(new Exception("RtcMsgTask decode error}"));
                    C17HJ<INPUT, OUTPUT, C17HF<INPUT, OUTPUT>> c17hj3 = this.LIZ;
                    c17hj3.getClass();
                    c17hj3.LIZLLL.transition(new C17HL(c14sn2), null);
                }
            };
            final C17HG resultHandler = this.f;
            c17hb.getClass();
            Intrinsics.checkNotNullParameter(resultHandler, "resultHandler");
            C539901wo.LIZ(new Runnable() { // from class: X.17HD
                /* JADX WARN: Type inference failed for: r2v0, types: [X.17HE] */
                @Override // java.lang.Runnable
                public final void run() {
                    C17HF c17hf = r2;
                    final C17HB c17hb2 = c17hb;
                    final C17HG c17hg = resultHandler;
                    Object obj = byteBuffer;
                    ?? r22 = new C17HK<Object, C17HF<Object, Object>>() { // from class: X.17HE
                        @Override // X.C17HK
                        public final void LIZ(C17HH task) {
                            Intrinsics.checkNotNullParameter(task, "task");
                        }

                        @Override // X.C17HK
                        public final void LIZIZ(C17HH task) {
                            Intrinsics.checkNotNullParameter(task, "task");
                        }

                        @Override // X.C17HK
                        public final void LIZJ(C17HH task, C14SL<? extends Object, ? extends Exception> result) {
                            Intrinsics.checkNotNullParameter(task, "task");
                            Intrinsics.checkNotNullParameter(result, "result");
                            c17hg.LJIIJ(result);
                            c17hb2.LIZJ.getAndSet(null);
                            c17hb2.LIZ(null);
                        }
                    };
                    c17hf.getClass();
                    C17HJ<INPUT, OUTPUT, C17HF<INPUT, OUTPUT>> c17hj = c17hf.LIZ;
                    c17hj.getClass();
                    c17hj.LIZ = c17hf;
                    C17HI c17hi = new C17HI(r22);
                    c17hj.LIZIZ = c17hi;
                    c17hi.LIZIZ(c17hf);
                    c17hb2.LIZ(new C17HC(c17hf, new ARunnableS174S0200000_43(c17hf, obj, 2)));
                }
            });
        }
    }

    public final void LJIILL(MessageDescriptorImpl method, C20961716tg listener) {
        InterfaceC1641580si9 interfaceC1641580si9;
        Observable observableI91;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.d && (interfaceC1641580si9 = this.b) != null && (observableI91 = interfaceC1641580si9.i91(method, false, null)) != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new MultiMsgManager$addMessageListener$1(this), 223))) != null) {
            HashMap<String, CompositeDisposable> map = this.j;
            String name = method.getName();
            CompositeDisposable compositeDisposable = map.get(name);
            if (compositeDisposable == null) {
                compositeDisposable = new CompositeDisposable();
                map.put(name, compositeDisposable);
            }
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
        Set<InterfaceC20962716tq> copyOnWriteArraySet = this.g.get(method.getName());
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            this.g.put(method.getName(), copyOnWriteArraySet);
        }
        copyOnWriteArraySet.add(listener);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028 A[PHI: r1
      0x0028: PHI (r1v15 java.lang.Long) = (r1v2 java.lang.Long), (r1v1 java.lang.Long) binds: [B:14:0x0026, B:9:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(int r9, X.InterfaceC1638720sdX r10, com.bytedance.android.livesdk.link.model.bridge.IRtmMessageBridge r11) {
        /*
            r8 = this;
            r3 = 0
            if (r10 == 0) goto L59
            java.lang.Long r1 = X.C1638940sdt.LIZ(r10)
        L7:
            r2 = 1
            r6 = 0
            if (r9 != r2) goto L26
            if (r1 == 0) goto L16
            long r4 = r1.longValue()
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L28
        L16:
            if (r11 == 0) goto L2c
            com.bytedance.android.livesdk.link.model.bridge.IRtmMessageBridge$Header r0 = r11.getHeader()
            if (r0 == 0) goto L2c
            long r0 = r0.getMsgId()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L26:
            if (r1 == 0) goto L2c
        L28:
            long r6 = r1.longValue()
        L2c:
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, java.lang.Integer> r1 = r8.k
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            java.lang.Object r0 = r1.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L57
            int r0 = r0.intValue()
            if (r0 == r9) goto L57
            r4 = 1
        L41:
            java.util.concurrent.CopyOnWriteArraySet<X.16tp> r0 = r8.h
            java.util.Iterator r1 = r0.iterator()
        L47:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r1.next()
            X.16tp r0 = (X.InterfaceC20962616tp) r0
            r0.LIZ(r10, r4)
            goto L47
        L57:
            r4 = 0
            goto L41
        L59:
            r1 = r3
            goto L7
        L5b:
            boolean r0 = r8.e
            if (r0 == 0) goto L9e
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, java.lang.Integer> r1 = r8.k
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            java.lang.Object r1 = r1.get(r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L91
            int r0 = r1.intValue()
            if (r0 != 0) goto L7f
            if (r9 != r2) goto L7e
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, java.lang.Integer> r1 = r8.k
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            r1.remove(r0)
        L7e:
            return
        L7f:
            int r0 = r1.intValue()
            if (r0 != r2) goto L91
            if (r9 != 0) goto L7e
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, java.lang.Integer> r1 = r8.k
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            r1.remove(r0)
            return
        L91:
            java.lang.Long r2 = java.lang.Long.valueOf(r6)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, java.lang.Integer> r0 = r8.k
            r0.put(r2, r1)
        L9e:
            java.util.HashMap<java.lang.String, java.util.Set<X.16tq>> r1 = r8.g
            if (r10 == 0) goto Lac
            com.bytedance.android.live.base.model.message.ICommonMessageData r0 = r10.getCommonData()
            if (r0 == 0) goto Lac
            java.lang.String r3 = r0.getMethod()
        Lac:
            java.lang.Object r1 = r1.get(r3)
            java.util.Set r1 = (java.util.Set) r1
            if (r1 == 0) goto Ld0
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Ld0
            java.util.Iterator r1 = r1.iterator()
        Lc0:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Ld0
            java.lang.Object r0 = r1.next()
            X.16tq r0 = (X.InterfaceC20962716tq) r0
            r0.LIZ(r10)
            goto Lc0
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17GG.LJIIZILJ(int, X.0sdX, com.bytedance.android.livesdk.link.model.bridge.IRtmMessageBridge):void");
    }
}
