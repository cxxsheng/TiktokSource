package com.bytedance.android.format.audioservice;

import X.C1E1L;
import X.C1I5K;
import X.C2179691ACe;
import X.C644270P8s;
import X.InterfaceC1751700vZl;
import X.InterfaceC644260P8r;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.digitalman.api.IDigitalManBaseService;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatAudioManagerV2 implements InterfaceC1751700vZl {
    public static final /* synthetic */ int LJI = 0;
    public C1E1L LIZ;
    public String LIZJ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(17));
    public final HashSet<String> LIZLLL = new HashSet<>();
    public final MutableLiveData<C2179691ACe> LJ = new MutableLiveData<>();
    public final MutableLiveData<Pair<String, Boolean>> LJFF = new MutableLiveData<>();

    @Override // X.InterfaceC1751700vZl
    public final MutableLiveData<Pair<String, Boolean>> LIZIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1751700vZl
    public final void LIZ() {
        C1E1L c1e1l = this.LIZ;
        if (c1e1l != null) {
            c1e1l.LIZ();
        }
    }

    @Override // X.InterfaceC1751700vZl
    public final void release() {
        this.LIZJ = null;
        this.LIZLLL.clear();
        C1E1L c1e1l = this.LIZ;
        if (c1e1l != null) {
            c1e1l.destroy();
        }
        this.LIZ = null;
    }

    @Override // X.InterfaceC1751700vZl
    public final void stopPlay() {
        String str = this.LIZJ;
        if (str != null && str.length() > 0) {
            this.LIZLLL.add(str);
        }
        C1E1L c1e1l = this.LIZ;
        if (c1e1l != null) {
            c1e1l.LJI("stop by outer", true);
        }
    }

    @Override // X.InterfaceC1751700vZl
    public final void LIZLLL(String streamId) {
        C1E1L c1e1l;
        Intrinsics.checkNotNullParameter(streamId, "streamId");
        if (!this.LIZLLL.contains(streamId) && (c1e1l = this.LIZ) != null) {
            c1e1l.LIZLLL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.bytedance.android.format.audioservice.FormatAudioManagerV2$init$1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.1E1K] */
    @Override // X.InterfaceC1751700vZl
    public final void init(Context context) {
        C1E1L c1e1lInitDigitalManAudioNewService;
        Intrinsics.checkNotNullParameter(context, "context");
        IDigitalManBaseService iDigitalManBaseService = (IDigitalManBaseService) this.LIZIZ.getValue();
        if (iDigitalManBaseService != null) {
            c1e1lInitDigitalManAudioNewService = iDigitalManBaseService.initDigitalManAudioNewService();
        } else {
            c1e1lInitDigitalManAudioNewService = null;
        }
        this.LIZ = c1e1lInitDigitalManAudioNewService;
        C644270P8s c644270P8s = new C644270P8s(16000, 1);
        if (c1e1lInitDigitalManAudioNewService != null) {
            c1e1lInitDigitalManAudioNewService.LIZJ(context, c644270P8s);
        }
        C1E1L c1e1l = this.LIZ;
        if (c1e1l != 0) {
            c1e1l.LJ(new C1I5K() { // from class: com.bytedance.android.format.audioservice.FormatAudioManagerV2.init.1
                @Override // X.C1I5K
                public final void onComplete() {
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS880S0100000_49(FormatAudioManagerV2.this, 28));
                }

                @Override // X.C1I5K
                public final void LIZ() {
                    FormatAudioManagerV2 formatAudioManagerV2 = FormatAudioManagerV2.this;
                    MutableLiveData<Pair<String, Boolean>> mutableLiveData = formatAudioManagerV2.LJFF;
                    String str = formatAudioManagerV2.LIZJ;
                    if (str == null) {
                        str = "";
                    }
                    mutableLiveData.postValue(new Pair<>(str, Boolean.FALSE));
                }

                @Override // X.C1I5K
                public final void onStart() {
                    FormatAudioManagerV2 formatAudioManagerV2 = FormatAudioManagerV2.this;
                    MutableLiveData<Pair<String, Boolean>> mutableLiveData = formatAudioManagerV2.LJFF;
                    String str = formatAudioManagerV2.LIZJ;
                    if (str == null) {
                        str = "";
                    }
                    mutableLiveData.postValue(new Pair<>(str, Boolean.TRUE));
                }
            });
        }
        ?? r1 = new InterfaceC644260P8r() { // from class: X.1E1K
            @Override // X.InterfaceC644260P8r
            public final void LIZ(C2179691ACe audioData) {
                Intrinsics.checkNotNullParameter(audioData, "audioData");
                this.LIZ.LJ.postValue(audioData);
            }
        };
        C1E1L c1e1l2 = this.LIZ;
        if (c1e1l2 != 0) {
            c1e1l2.LIZIZ(r1);
        }
    }

    @Override // X.InterfaceC1751700vZl
    public final void LIZJ(String streamId, boolean z, ByteBuffer byteBuffer, int i, int i2) {
        Intrinsics.checkNotNullParameter(streamId, "streamId");
        if (this.LIZLLL.contains(streamId)) {
            C1E1L c1e1l = this.LIZ;
            if (c1e1l != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("already interrupt stream ");
                sb.append(streamId);
                c1e1l.LJI(StringBuilderCache.release(sb), true);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(streamId, this.LIZJ)) {
            C1E1L c1e1l2 = this.LIZ;
            if (c1e1l2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("receive new stream ");
                sb2.append(streamId);
                c1e1l2.LJI(StringBuilderCache.release(sb2), true);
            }
            this.LIZJ = streamId;
        }
        if (byteBuffer != null && i > 0) {
            C2179691ACe c2179691ACe = new C2179691ACe(i, i2, byteBuffer, byteBuffer.remaining());
            C1E1L c1e1l3 = this.LIZ;
            if (c1e1l3 != null) {
                c1e1l3.LJFF(c2179691ACe, z);
                return;
            }
            return;
        }
        C1E1L c1e1l4 = this.LIZ;
        if (c1e1l4 == null) {
            return;
        }
        c1e1l4.LJFF(null, z);
    }
}
