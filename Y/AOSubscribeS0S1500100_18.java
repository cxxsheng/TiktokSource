package Y;

import X.C1114540f05;
import X.C760650Tls;
import X.C767700TxF;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.NPAIOutpaintingImpl;
import com.bytedance.creationkit.jni.NPGamePlayCallback;
import com.bytedance.creationkit.jni.NPGamePlayResourceType;
import com.bytedance.creationkit.jni.NPMaterial;
import com.bytedance.creationkit.jni.NPTransformInfo;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.INLEListenerGetImage;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLEError;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.ies.nle.editor_jni.NLE_GET_FRAME_FLAGS;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.edit.smartmovie.CutsameResourceHelper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.aiediting.AIImageExpandUIComponent;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class AOSubscribeS0S1500100_18 implements ObservableOnSubscribe {
    public final int $t;
    public long j6;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) throws JSONException {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS0S1500100_18 aOSubscribeS0S1500100_18, final ObservableEmitter it) throws JSONException {
        Intrinsics.checkNotNullParameter(it, "it");
        NPTransformInfo nPTransformInfoLIZ = C767700TxF.LIZ((ClipTransformDecoration) aOSubscribeS0S1500100_18.l1, (ClipCropDecoration) aOSubscribeS0S1500100_18.l2);
        ArrayList<NPMaterial> arrayList = new ArrayList<>();
        C760650Tls c760650Tls = (C760650Tls) aOSubscribeS0S1500100_18.l4;
        C760650Tls c760650Tls2 = (C760650Tls) aOSubscribeS0S1500100_18.l5;
        arrayList.add(new NPMaterial("", c760650Tls.LIZ, c760650Tls.LIZIZ, c760650Tls.LIZJ));
        arrayList.add(new NPMaterial("", c760650Tls2.LIZ, c760650Tls2.LIZIZ, c760650Tls2.LIZJ));
        NPAIOutpaintingImpl nPAIOutpaintingImpl = new NPAIOutpaintingImpl();
        String str = aOSubscribeS0S1500100_18.s0;
        final AIImageExpandUIComponent aIImageExpandUIComponent = (AIImageExpandUIComponent) aOSubscribeS0S1500100_18.l3;
        final long j = aOSubscribeS0S1500100_18.j6;
        NPGamePlayCallback nPGamePlayCallback = new NPGamePlayCallback() { // from class: X.0Tlq
            @Override // com.bytedance.creationkit.jni.NPGamePlayCallback
            public final void onProgress(float f) {
                ToolsLogBusiness.AIEditing aIEditing = ToolsLogBusiness.AIEditing.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("zp AIImageExpandUIComponent-onProgress: ");
                sb.append(f);
                ToolsLogUtil.d(aIEditing, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.creationkit.jni.NPGamePlayCallback
            public final void onError(int i, String str2) {
                if (!aIImageExpandUIComponent.n.isDisposed() && j == aIImageExpandUIComponent.o) {
                    it.onError(new AIImageExpandUIComponent.ImageExpandException(i, str2));
                }
            }

            @Override // com.bytedance.creationkit.jni.NPGamePlayCallback
            public final void onSuccess(String str2, NPGamePlayResourceType nPGamePlayResourceType) {
                if (!aIImageExpandUIComponent.n.isDisposed() && j == aIImageExpandUIComponent.o) {
                    ObservableEmitter<String> observableEmitter = it;
                    Intrinsics.checkNotNull(str2);
                    observableEmitter.onNext(str2);
                    it.onComplete();
                }
            }
        };
        ((AIImageExpandUIComponent) aOSubscribeS0S1500100_18.l3).getClass();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        HashMap<String, String> map = new HashMap<>();
        map.put("app_secret", "a8cb4a41e52611ee994f42f340a75b31");
        map.put("app_key", "a8c801fae52611ee994f42f340a75b31");
        map.put("time_out", "30000");
        try {
            JSONObject jSONObject = new JSONObject();
            String stringValue = SettingsManager.getInstance().getStringValue("ai_image_expand_publish_n_prompt", "");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            jSONObject.put("n_prompt", stringValue);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.aie6.aii1", "bureex", "java/lang/Exception", ProfileManager.VERSION);
        }
        map.put("conf", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        nPAIOutpaintingImpl.preprocessPreset(nPTransformInfoLIZ, arrayList, str, nPGamePlayCallback, map);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, X.0Teu] */
    public static final void subscribe$1(AOSubscribeS0S1500100_18 aOSubscribeS0S1500100_18, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final NLEEditor nLEEditor = (NLEEditor) aOSubscribeS0S1500100_18.l1;
        final NLEMediaSessionPublic nLEMediaSessionPublic = (NLEMediaSessionPublic) aOSubscribeS0S1500100_18.l3;
        nLEEditor.addConsumer(new NLEEditorListener() { // from class: X.0TfI
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                try {
                    nLEMediaSessionPublic.LJIIIZ(nLEEditor.LJIIIZ());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.aie6.InfiniFrameExportKt$exportFrameFromNLEStr$1$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                    NLE nle = NLE.LIZ;
                    NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                    if (nLELoggerListener != null) {
                        nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, "NLEEditor callback: " + th);
                    }
                    it.onError(new Exception("nleModel setDatasource error"));
                }
            }
        });
        if (((NLEEditor) aOSubscribeS0S1500100_18.l1).LJIILIIL(aOSubscribeS0S1500100_18.s0) != NLEError.SUCCESS) {
            CutsameResourceHelper.LIZ();
            long jNLETemplateModel_restore = NLETemplateJNI.NLETemplateModel_restore(aOSubscribeS0S1500100_18.s0);
            if (jNLETemplateModel_restore == 0) {
                it.onError(new Exception("restore nleModel error"));
            } else {
                ((NLEEditor) aOSubscribeS0S1500100_18.l1).LJIILLIIL(new NLETemplateModel(jNLETemplateModel_restore, true));
                ((NLEEditor) aOSubscribeS0S1500100_18.l1).LIZJ();
            }
        }
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aOSubscribeS0S1500100_18.l2;
        final NLEMediaSessionPublic nLEMediaSessionPublic2 = (NLEMediaSessionPublic) aOSubscribeS0S1500100_18.l3;
        final Pair pair = (Pair) aOSubscribeS0S1500100_18.l4;
        final long j = aOSubscribeS0S1500100_18.j6;
        final Ref.BooleanRef booleanRef = (Ref.BooleanRef) aOSubscribeS0S1500100_18.l5;
        objectRef.element = new INLEListenerCommon() { // from class: X.0Teu
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
            public final void LLIIIL(int i, long j2, float f, String str) {
                if (i == 4143) {
                    INLEMediaRuntime iNLEMediaRuntimeLJI = nLEMediaSessionPublic2.LJI();
                    ArrayList<Long> arrayList = new ArrayList<>();
                    arrayList.add(Long.valueOf(j));
                    int iIntValue = pair.getFirst().intValue();
                    int iIntValue2 = pair.getSecond().intValue();
                    NLE_GET_FRAME_FLAGS nle_get_frame_flags = NLE_GET_FRAME_FLAGS.NLE_GET_FRAMES_MODE_NORMAL;
                    final Ref.BooleanRef booleanRef2 = booleanRef;
                    final ObservableEmitter<Bitmap> observableEmitter = it;
                    ((C1114520f03) iNLEMediaRuntimeLJI).LJJLIIIJJIZ(arrayList, iIntValue, iIntValue2, nle_get_frame_flags, new INLEListenerGetImage() { // from class: X.0Gkn
                        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerGetImage
                        public final int LIZ(byte[] bArr, int i2, int i3, int i4, float f2) {
                            if (!booleanRef2.element) {
                                if (i3 > 0 && i4 > 0 && bArr != null && bArr.length > 0) {
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
                                    observableEmitter.onNext(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                    observableEmitter.onComplete();
                                    return 0;
                                }
                                observableEmitter.onError(new Exception("export bitmap error"));
                                return 0;
                            }
                            return 0;
                        }
                    });
                }
            }
        };
        ((C1114540f05) nLEMediaSessionPublic2.LJFF()).LJIJJLI(102);
        ((NLEPlayerPublic) ((NLEMediaSessionPublic) aOSubscribeS0S1500100_18.l3).LJIIIIZZ()).P0((INLEListenerCommon) ((Ref.ObjectRef) aOSubscribeS0S1500100_18.l2).element);
        ((NLEPlayerPublic) ((NLEMediaSessionPublic) aOSubscribeS0S1500100_18.l3).LJIIIIZZ()).preload();
    }

    public AOSubscribeS0S1500100_18(NLEEditor nLEEditor, String str, Ref.ObjectRef objectRef, NLEMediaSessionPublic nLEMediaSessionPublic, Pair pair, Ref.BooleanRef booleanRef, int i) {
        this.$t = i;
        this.l1 = nLEEditor;
        this.s0 = str;
        this.l2 = objectRef;
        this.l3 = nLEMediaSessionPublic;
        this.l4 = pair;
        this.j6 = 0L;
        this.l5 = booleanRef;
    }

    public AOSubscribeS0S1500100_18(ClipTransformDecoration clipTransformDecoration, ClipCropDecoration clipCropDecoration, String str, AIImageExpandUIComponent aIImageExpandUIComponent, C760650Tls c760650Tls, C760650Tls c760650Tls2, long j, int i) {
        this.$t = i;
        this.l1 = clipTransformDecoration;
        this.l2 = clipCropDecoration;
        this.s0 = str;
        this.l3 = aIImageExpandUIComponent;
        this.l4 = c760650Tls;
        this.l5 = c760650Tls2;
        this.j6 = j;
    }
}
