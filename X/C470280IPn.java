package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.source.Source;
import com.ss.ttvideoengine.source.strategy.CodecStrategy;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0IPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470280IPn {
    public final String LIZ;
    public InterfaceC470380IPx LIZIZ;
    public C470290IPo LIZJ;
    public final List<CodecStrategy.Dimension> LIZLLL = new ArrayList();
    public C470370IPw LJ;
    public final InterfaceC470350IPu LJFF;

    public final boolean LIZ() throws Throwable {
        C470290IPo c470290IPo;
        C470290IPo c470290IPoLIZIZ;
        InterfaceC470350IPu interfaceC470350IPu = this.LJFF;
        if (interfaceC470350IPu == null) {
            return false;
        }
        interfaceC470350IPu.type();
        InterfaceC470380IPx interfaceC470380IPx = this.LIZIZ;
        if (interfaceC470380IPx == null || !interfaceC470380IPx.LIZ() || (c470290IPo = this.LIZJ) == null) {
            return false;
        }
        if (!((ArrayList) this.LIZLLL).contains(c470290IPo.LIZ)) {
            ((ArrayList) this.LIZLLL).add(c470290IPo.LIZ);
        }
        List<CodecStrategy.Dimension> list = this.LIZLLL;
        List<CodecStrategy.Dimension> listLIZJ = CodecStrategy.LIZJ(interfaceC470380IPx, CodecStrategy.LIZJ);
        Source.Type type = interfaceC470380IPx.type();
        int i = C470300IPp.LIZIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                c470290IPoLIZIZ = CodecStrategy.LIZIZ((C470320IPr) interfaceC470380IPx, listLIZJ, list);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unsupported type! ");
                sb.append(type);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        } else {
            CodecStrategy.LIZ((C470330IPs) interfaceC470380IPx, listLIZJ, list);
            c470290IPoLIZIZ = null;
        }
        if (c470290IPoLIZIZ == null) {
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("resolveFallback return null! ");
            sb2.append(interfaceC470380IPx);
            sb2.append(" ");
            sb2.append(this.LIZLLL);
            sb2.append(" ");
            StringBuilderCache.get().append("smartUrl=");
            throw new UnsupportedOperationException("tob only");
        }
        if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
            if (PlayerSettingCenter.getUseTTVideoEngineV2()) {
                C469040IKt c469040IKt = (C469040IKt) this.LJFF;
                LIZJ(c469040IKt, c470290IPoLIZIZ);
                c469040IKt.LIZ.play();
                return true;
            }
            C469030IKs c469030IKs = (C469030IKs) this.LJFF;
            LIZJ(c469030IKs, c470290IPoLIZIZ);
            c469030IKs.LIZ.play();
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("resolveFallback ");
        sb3.append(c470290IPoLIZIZ);
        sb3.append(" ");
        StringBuilderCache.get().append("smartUrl=");
        throw new UnsupportedOperationException("tob only");
    }

    public C470280IPn(InterfaceC470350IPu interfaceC470350IPu) {
        this.LJFF = interfaceC470350IPu;
        this.LIZ = interfaceC470350IPu.LIZIZ();
    }

    public final void LIZIZ(InterfaceC470380IPx interfaceC470380IPx) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d(this.LIZ, "reset");
        }
        this.LIZIZ = null;
        this.LIZJ = null;
        if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
            this.LIZIZ = interfaceC470380IPx;
            if (!interfaceC470380IPx.LIZ()) {
                LIZLLL(this.LJFF, interfaceC470380IPx);
                return;
            }
            interfaceC470380IPx.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsupported strategy! ");
            sb.append(0);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        String str = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setStrategySource ");
        sb2.append(interfaceC470380IPx);
        TTVideoEngineLog.d(str, StringBuilderCache.release(sb2));
        StringBuilderCache.get().append("setStrategySource ");
        StringBuilderCache.get().append("smartUrl=");
        throw new UnsupportedOperationException("tob only");
    }

    public final void LIZLLL(InterfaceC470350IPu interfaceC470350IPu, InterfaceC470380IPx interfaceC470380IPx) {
        this.LIZJ = null;
        int i = C470310IPq.LIZ[interfaceC470380IPx.type().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    interfaceC470350IPu.LIZ();
                    return;
                }
                return;
            } else {
                interfaceC470380IPx.vid();
                interfaceC470350IPu.LIZJ(null, null);
                return;
            }
        }
        throw null;
    }

    public final void LIZJ(InterfaceC470350IPu interfaceC470350IPu, C470290IPo c470290IPo) {
        this.LIZJ = c470290IPo;
        InterfaceC470380IPx interfaceC470380IPx = c470290IPo.LIZIZ;
        CodecStrategy.Dimension dimension = c470290IPo.LIZ;
        Source.Type type = interfaceC470380IPx.type();
        int i = C470310IPq.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                interfaceC470350IPu.LIZJ(null, dimension);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsupported source type! ");
            sb.append(type);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String str = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setupSource CodecStrategy error:");
            sb2.append(c470290IPo);
            TTVideoEngineLog.d(str, StringBuilderCache.release(sb2));
        }
    }
}
