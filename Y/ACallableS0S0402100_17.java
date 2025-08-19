package Y;

import X.C02XW;
import X.C0S1H;
import X.C0S4B;
import X.C0S4E;
import X.InterfaceC699930RQu;
import X.InterfaceC730850Seu;
import X.InterfaceC732900SiD;
import android.graphics.Bitmap;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VEEditor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ACallableS0S0402100_17 implements Callable {
    public final int $t;
    public int i4;
    public int i5;
    public long j6;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS0S0402100_17 aCallableS0S0402100_17) {
        final C0S4B c0s4b = (C0S4B) aCallableS0S0402100_17.l0;
        int[] iArr = (int[]) aCallableS0S0402100_17.l1;
        int i = aCallableS0S0402100_17.i4;
        int i2 = aCallableS0S0402100_17.i5;
        final C02XW c02xw = (C02XW) aCallableS0S0402100_17.l2;
        final AtomicInteger atomicInteger = (AtomicInteger) aCallableS0S0402100_17.l3;
        final long j = aCallableS0S0402100_17.j6;
        c0s4b.getClass();
        for (int i3 : iArr) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VEVideoCoverGeneratorImpl: generateBitmaps begin，timeStamps: ");
            sb.append(i3);
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("VEVideoCoverGeneratorImpl: generateBitmaps begin，duration: ");
        sb2.append(c0s4b.c.getDuration());
        interfaceC699930RQuLJFF2.e(StringBuilderCache.release(sb2));
        C0S1H c0s1h = c0s4b.c;
        VEEditor.GET_FRAMES_FLAGS get_frames_flags = c0s4b.g;
        if (get_frames_flags == null) {
            get_frames_flags = VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NOEFFECT;
        }
        c0s1h.LJLJJL(iArr, i, i2, get_frames_flags, new InterfaceC730850Seu() { // from class: X.0S4C
            @Override // X.InterfaceC730850Seu
            public final int LIZ(byte[] bArr, int i4, int i5, int i6, float f) {
                final C0S4B c0s4b2 = c0s4b;
                final C02XW c02xw2 = c02xw;
                final AtomicInteger atomicInteger2 = atomicInteger;
                final long j2 = j;
                c0s4b2.getClass();
                if (bArr != null) {
                    InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("VEVideoCoverGeneratorImpl: generateBitmaps onGetImageData，bytes: ");
                    sb3.append(bArr.length);
                    interfaceC699930RQuLJFF3.e(StringBuilderCache.release(sb3));
                    final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i5, i6, Bitmap.Config.ARGB_8888);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
                    Task.call(new Callable() { // from class: X.02XX
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            C0S4B c0s4b3 = c0s4b2;
                            C02XW c02xw3 = c02xw2;
                            AtomicInteger atomicInteger3 = atomicInteger2;
                            Bitmap bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                            long j3 = j2;
                            c0s4b3.getClass();
                            c02xw3.LIZ(atomicInteger3.get(), bitmap);
                            atomicInteger3.incrementAndGet();
                            ((ArrayList) c0s4b3.f).add(Long.valueOf(System.currentTimeMillis() - j3));
                            return null;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                    return 0;
                }
                CukaieManifest.LJFF().e("VEVideoCoverGeneratorImpl: generateBitmaps onGetImageData end，bytes: null");
                if (atomicInteger2.get() == c0s4b2.a) {
                    return 0;
                }
                InterfaceC699930RQu interfaceC699930RQuLJFF4 = CukaieManifest.LJFF();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("VEVideoCoverGeneratorImpl:cover size not correct，want");
                sb4.append(c0s4b2.a);
                sb4.append("，actually");
                sb4.append(atomicInteger2.get());
                interfaceC699930RQuLJFF4.e(StringBuilderCache.release(sb4));
                return 0;
            }
        });
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.0S4D] */
    public static final Object call$0(ACallableS0S0402100_17 aCallableS0S0402100_17) {
        int[] iArr = (int[]) aCallableS0S0402100_17.l0;
        Intrinsics.checkNotNull(iArr);
        for (int i : iArr) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((C0S4E) aCallableS0S0402100_17.l1).i);
            sb.append(": generateBitmaps begin，timeStamps: ");
            sb.append(i);
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(((C0S4E) aCallableS0S0402100_17.l1).i);
        sb2.append(": generateBitmaps begin，duration: ");
        C0S4E c0s4e = (C0S4E) aCallableS0S0402100_17.l1;
        sb2.append(c0s4e.a.LJJLIIIJ(c0s4e.e.invoke()));
        interfaceC699930RQuLJFF2.e(StringBuilderCache.release(sb2));
        final C0S4E c0s4e2 = (C0S4E) aCallableS0S0402100_17.l1;
        InterfaceC732900SiD interfaceC732900SiD = c0s4e2.a;
        int[] iArr2 = (int[]) aCallableS0S0402100_17.l0;
        int i2 = aCallableS0S0402100_17.i4;
        int i3 = aCallableS0S0402100_17.i5;
        VEEditor.GET_FRAMES_FLAGS get_frames_flags = c0s4e2.c;
        if (get_frames_flags == null) {
            get_frames_flags = VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NOEFFECT;
        }
        final AtomicInteger atomicInteger = (AtomicInteger) aCallableS0S0402100_17.l2;
        final C02XW c02xw = (C02XW) aCallableS0S0402100_17.l3;
        final long j = aCallableS0S0402100_17.j6;
        interfaceC732900SiD.LJJLJLI(iArr2, i2, i3, get_frames_flags, new InterfaceC730850Seu() { // from class: X.0S4D
            @Override // X.InterfaceC730850Seu
            public final int LIZ(byte[] bArr, int i4, int i5, int i6, float f) {
                if (bArr != null) {
                    InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(c0s4e2.i);
                    sb3.append(": generateBitmaps onGetImageData，bytes: ");
                    sb3.append(bArr.length);
                    interfaceC699930RQuLJFF3.e(StringBuilderCache.release(sb3));
                    final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i5, i6, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
                    final C02XW c02xw2 = c02xw;
                    final AtomicInteger atomicInteger2 = atomicInteger;
                    final C0S4E c0s4e3 = c0s4e2;
                    final long j2 = j;
                    Task.call(new Callable() { // from class: X.02XV
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            c02xw2.LIZ(atomicInteger2.get(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            atomicInteger2.incrementAndGet();
                            ((ArrayList) c0s4e3.h).add(Long.valueOf(System.currentTimeMillis() - j2));
                            return null;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                    return 0;
                }
                InterfaceC699930RQu interfaceC699930RQuLJFF4 = CukaieManifest.LJFF();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(c0s4e2.i);
                sb4.append(": generateBitmaps onGetImageData end，bytes: null");
                interfaceC699930RQuLJFF4.e(StringBuilderCache.release(sb4));
                if (atomicInteger.get() == c0s4e2.b) {
                    return 0;
                }
                InterfaceC699930RQu interfaceC699930RQuLJFF5 = CukaieManifest.LJFF();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(c0s4e2.i);
                sb5.append(":cover size not correct，want");
                sb5.append(c0s4e2.b);
                sb5.append("，actually");
                sb5.append(atomicInteger.get());
                interfaceC699930RQuLJFF5.e(StringBuilderCache.release(sb5));
                return 0;
            }
        }, c0s4e2.e.invoke());
        return null;
    }

    public ACallableS0S0402100_17(Object obj, Object obj2, int i, int i2, Object obj3, Object obj4, long j, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.l1 = obj2;
        this.i4 = i;
        this.i5 = i2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.j6 = j;
    }
}
