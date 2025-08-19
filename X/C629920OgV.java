package X;

import com.ss.avframework.effect.IVideoEffectProcessor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0OgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C629920OgV implements InterfaceC631670OjK {
    public final IVideoEffectProcessor a;

    @Override // X.InterfaceC631670OjK, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public IVideoEffectProcessor LIZ() {
        return this.a;
    }

    public C629920OgV(IVideoEffectProcessor real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    @Override // X.InterfaceC631670OjK
    public void LLFF(C0P75 c0p75) {
        Object objLIZ;
        IVideoEffectProcessor iVideoEffectProcessorLIZ = LIZ();
        IVideoEffectProcessor.EffectMsgListener effectMsgListener = null;
        if (c0p75 != null) {
            objLIZ = c0p75.LIZ();
        } else {
            objLIZ = null;
        }
        if (objLIZ instanceof IVideoEffectProcessor.EffectMsgListener) {
            effectMsgListener = (IVideoEffectProcessor.EffectMsgListener) objLIZ;
        }
        iVideoEffectProcessorLIZ.setEffectMsgListener(effectMsgListener);
    }

    @Override // X.InterfaceC631670OjK
    public void setRenderCacheString(String str, String str2) {
        LIZ().setRenderCacheString(str, str2);
    }

    @Override // X.InterfaceC631670OjK
    public int composerAppendNodes(String[] strArr, int i) {
        return LIZ().composerAppendNodes(strArr, i);
    }

    @Override // X.InterfaceC631670OjK
    public int composerRemoveNodes(String[] strArr, int i) {
        return LIZ().composerRemoveNodes(strArr, i);
    }

    @Override // X.InterfaceC631670OjK
    public int composerSetMode(int i, int i2) {
        return LIZ().composerSetMode(i, i2);
    }

    @Override // X.InterfaceC631670OjK
    public void setEffectABInfo(JSONObject config, String license) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(license, "license");
        LIZ().setEffectABInfo(config, license);
    }

    @Override // X.InterfaceC631670OjK
    public int sendEffectMsg(int i, int i2, int i3, String str) {
        return LIZ().sendEffectMsg(i, i2, i3, str);
    }
}
