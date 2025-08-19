package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.mixer.VideoMixer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Og0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C629610Og0 implements InterfaceC637280OsN {
    public final ILayerControl.ILayer a;

    @Override // X.InterfaceC637280OsN, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public ILayerControl.ILayer LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC637280OsN
    public int getHeight() {
        return LIZ().getHeight();
    }

    @Override // X.InterfaceC637280OsN
    public String getName() {
        String strName = LIZ().name();
        Intrinsics.checkNotNullExpressionValue(strName, "name(...)");
        return strName;
    }

    @Override // X.InterfaceC637280OsN
    public int getWidth() {
        return LIZ().getWidth();
    }

    @Override // X.InterfaceC637280OsN
    public C170O getLayerDescription() {
        VideoMixer.VideoMixerDescription layerDescription = LIZ().getLayerDescription();
        if (layerDescription != null) {
            return new C630680Ohj(layerDescription);
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MainLayer{");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("w=");
        sb2.append(getWidth());
        sb2.append(",h=");
        sb2.append(getHeight());
        sb.append(StringBuilderCache.release(sb2));
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C629610Og0(ILayerControl.ILayer real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    @Override // X.InterfaceC637280OsN
    public void LLJLLIL(C170O c170o) {
        C630680Ohj c630680Ohj;
        VideoMixer.VideoMixerDescription videoMixerDescriptionLIZ = null;
        if (c170o instanceof C630680Ohj) {
            c630680Ohj = (C630680Ohj) c170o;
        } else {
            c630680Ohj = null;
        }
        ILayerControl.ILayer iLayerLIZ = LIZ();
        if (c630680Ohj != null) {
            videoMixerDescriptionLIZ = c630680Ohj.LIZ();
        }
        iLayerLIZ.updateDescription(videoMixerDescriptionLIZ);
    }
}
