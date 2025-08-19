package X;

import android.view.SurfaceView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;
import com.ss.android.vesdk.filterparam.VECanvasFilterParam;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0voy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761130voy {
    public static final Map<String, Integer> LJIIIIZZ;
    public VEEditor LIZ;
    public String LIZIZ;
    public volatile boolean LIZJ;
    public boolean LIZLLL;
    public final ConcurrentHashMap<String, Integer> LJ = new ConcurrentHashMap<>();
    public final PthreadHandlerThreadV2 LJFF;
    public InterfaceC1761170vp2 LJI;
    public final C1761140voz LJII;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0voz] */
    public C1761130voy() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ve-async");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        this.LJFF = pthreadHandlerThreadV2;
        this.LJII = new VECommonCallback() { // from class: X.0voz
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                if (i != 4097) {
                    if (i != 4098) {
                        if (i != 4100) {
                            if (i != 4112) {
                                if (i != 4116) {
                                    if (i == 4130) {
                                        this.LIZ.getClass();
                                        return;
                                    }
                                    return;
                                } else {
                                    InterfaceC1761170vp2 interfaceC1761170vp2 = this.LIZ.LJI;
                                    if (interfaceC1761170vp2 == null) {
                                        return;
                                    }
                                    interfaceC1761170vp2.LIZ();
                                    return;
                                }
                            }
                            this.LIZ.getClass();
                            return;
                        }
                        InterfaceC1761170vp2 interfaceC1761170vp22 = this.LIZ.LJI;
                        if (interfaceC1761170vp22 == null) {
                            return;
                        }
                        interfaceC1761170vp22.LIZ();
                        return;
                    }
                    InterfaceC1761170vp2 interfaceC1761170vp23 = this.LIZ.LJI;
                    if (interfaceC1761170vp23 == null) {
                        return;
                    }
                    interfaceC1761170vp23.LIZ();
                    return;
                }
                InterfaceC1761170vp2 interfaceC1761170vp24 = this.LIZ.LJI;
                if (interfaceC1761170vp24 == null) {
                    return;
                }
                interfaceC1761170vp24.LIZ();
            }
        };
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("canvas_color", Integer.valueOf(VECanvasFilterParam.SourceType.COLOR.ordinal()));
        linkedHashMap.put("canvas_blur", Integer.valueOf(VECanvasFilterParam.SourceType.VIDEOFRAME.ordinal()));
        linkedHashMap.put("canvas_image", Integer.valueOf(VECanvasFilterParam.SourceType.IMAGE.ordinal()));
        LJIIIIZZ = MapsKt__MapsKt.toMap(linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(C1770190w3a c1770190w3a) {
        VEEditor vEEditor;
        if (c1770190w3a instanceof SurfaceView) {
            vEEditor = new VEEditor(this.LIZIZ, (SurfaceView) c1770190w3a);
        } else {
            vEEditor = new VEEditor(this.LIZIZ, c1770190w3a);
        }
        this.LIZ = vEEditor;
        vEEditor.enableEffectAmazing(true);
        VEEditor vEEditor2 = this.LIZ;
        if (vEEditor2 != null) {
            vEEditor2.setForceDetectForFirstFrameByClip(true);
        }
    }

    public final void LIZIZ(String workSpace, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        if (!this.LIZLLL) {
            this.LIZLLL = true;
            C2317371Fga.LJ();
            if (!z) {
                VESDK.enableGLES3(true);
                VESDK.enableTTByteVC1Decoder(true);
                VEEditor.setEnableEffectCanvas(true);
                VEEditor.setMaxVideoReaderLimits(7, 2, 3, 4);
                VEEditor.setOptConfig(4247979);
                VEEditor.setImageBufferLimit(10, 2200, 2200);
                VESDK.setEnableStickerAmazing(true);
                VESDK.setEffectForceDetectFace(true);
                VESDK.setEnableStickerAmazing(true);
                VEEditor.setEnableEffectTransition(true);
                VEEditor.enableHighSpeed(true);
                VEEditor.setMaxAudioReaderLimits(UserPublishActiveness.INVALID_VALUE);
            } else {
                VEEditor.setOptConfig(184747);
            }
            this.LIZIZ = workSpace;
        }
    }

    public final int LIZ(int i, int i2, VEBaseFilterParam vEBaseFilterParam) {
        String str;
        int i3 = 0;
        if (this.LIZ == null) {
            return 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        if (i == 0) {
            str = "video_filter_key";
        } else {
            str = "audio_filter_key";
        }
        sb.append(str);
        sb.append(i2);
        sb.append('&');
        sb.append(vEBaseFilterParam.filterName);
        String strRelease = StringBuilderCache.release(sb);
        Integer num = this.LJ.get(strRelease);
        if (num != null) {
            return num.intValue();
        }
        VEEditor vEEditor = this.LIZ;
        Intrinsics.checkNotNull(vEEditor);
        if (i != 0) {
            i3 = 1;
        }
        int iAddTrackFilter = vEEditor.addTrackFilter(i3, i2, vEBaseFilterParam);
        this.LJ.put(strRelease, Integer.valueOf(iAddTrackFilter));
        return iAddTrackFilter;
    }
}
