package X;

import com.bytedance.android.xr.fusion.business.XrGameAudioState;
import com.bytedance.android.xr.xrsdk_api.business.IXrAudioPlayerAbility;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS163S1200000_36;
import kotlin.jvm.internal.ALambdaS39S1101000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xN2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820690xN2 {
    public int LIZ;
    public final HashMap<String, C1820770xNA> LIZIZ = new HashMap<>();
    public IXrAudioPlayerAbility LIZJ;

    public final void LIZ(IXrAudioPlayerAbility iXrAudioPlayerAbility, int i) {
        Integer numValueOf;
        if (!Intrinsics.areEqual(this.LIZJ, iXrAudioPlayerAbility)) {
            this.LIZJ = iXrAudioPlayerAbility;
            if (iXrAudioPlayerAbility != null && !this.LIZIZ.isEmpty()) {
                Set<String> setKeySet = this.LIZIZ.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                for (String str : setKeySet) {
                    C1820770xNA c1820770xNA = this.LIZIZ.get(str);
                    if (c1820770xNA != null) {
                        numValueOf = Integer.valueOf(c1820770xNA.LIZIZ);
                    } else {
                        numValueOf = null;
                    }
                    int value = XrGameAudioState.UNLOAD.getValue();
                    if (numValueOf == null || numValueOf.intValue() != value) {
                        XrGameAudioState xrGameAudioState = XrGameAudioState.LOADED;
                        int value2 = xrGameAudioState.getValue();
                        if (numValueOf != null && numValueOf.intValue() == value2) {
                            int i2 = this.LIZ;
                            this.LIZ = i2 + 1;
                            C1822620xQ9.LIZJ(new ALambdaS39S1101000_36(this, i2, str, 3));
                        } else {
                            XrGameAudioState xrGameAudioState2 = XrGameAudioState.PLAYING;
                            int value3 = xrGameAudioState2.getValue();
                            if (numValueOf != null && numValueOf.intValue() == value3) {
                                IXrAudioPlayerAbility iXrAudioPlayerAbility2 = this.LIZJ;
                                if (iXrAudioPlayerAbility2 != null) {
                                    int i3 = c1820770xNA.LIZ;
                                    Intrinsics.checkNotNull(str);
                                    iXrAudioPlayerAbility2.playEffect(i3, str, true, !c1820770xNA.LIZJ ? 1 : 0, -1);
                                }
                            } else {
                                int value4 = XrGameAudioState.RESUME.getValue();
                                if (numValueOf != null && numValueOf.intValue() == value4) {
                                    IXrAudioPlayerAbility iXrAudioPlayerAbility3 = this.LIZJ;
                                    if (iXrAudioPlayerAbility3 != null) {
                                        int i4 = c1820770xNA.LIZ;
                                        Intrinsics.checkNotNull(str);
                                        iXrAudioPlayerAbility3.playEffect(i4, str, true, !c1820770xNA.LIZJ ? 1 : 0, -1);
                                    }
                                    c1820770xNA.LIZIZ = xrGameAudioState2.getValue();
                                } else {
                                    int value5 = XrGameAudioState.PAUSE.getValue();
                                    if (numValueOf != null && numValueOf.intValue() == value5) {
                                        C1822620xQ9.LIZJ(new ALambdaS163S1200000_36(this, c1820770xNA, str, 1));
                                        c1820770xNA.LIZIZ = xrGameAudioState.getValue();
                                    } else {
                                        XrGameAudioState.STOP.getValue();
                                        if (numValueOf != null) {
                                            numValueOf.intValue();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                IXrAudioPlayerAbility iXrAudioPlayerAbility4 = this.LIZJ;
                if (iXrAudioPlayerAbility4 != null) {
                    iXrAudioPlayerAbility4.setEffectVolume(i);
                }
            }
        }
    }
}
