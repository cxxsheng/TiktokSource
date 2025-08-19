package X;

import android.graphics.RectF;
import android.view.SurfaceView;
import android.view.TextureView;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.revenue.service.livecore.IAudioDiagnosisLevelEnumParam;
import com.bytedance.android.livesdk.revenue.service.livecore.IAudioDiagnosisReasonEnumParam;
import com.bytedance.android.livesdk.revenue.service.livecore.IAudioDiagnosisTypeEnumParam;
import com.bytedance.android.livesdk.revenue.service.livecore.ICharacterEnumParam;
import com.bytedance.android.livesdk.revenue.service.livecore.IEnvEnumParam;
import com.bytedance.android.livesdk.revenue.service.livecore.IInteractModeEnumParam;
import com.bytedance.android.livesdk.revenue.service.livecore.IMessageConfigEnumParam;
import com.bytedance.android.livesdk.revenue.service.livecore.IMixStreamTypeEnumParam;
import com.bytedance.android.livesdk.revenue.service.livecore.IRegion;
import com.bytedance.android.livesdk.revenue.service.livecore.ITypeEnumParam;
import com.bytedance.android.livesdk.revenue.service.livecore.IVideoQualityEnumParam;
import com.bytedance.android.livesdk.revenue.service.livecore.main.IRTCStreamIndexEnumParam;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioDiagnosisConfig;
import com.ss.avframework.engine.AudioDiagnosisResult;
import com.ss.avframework.engine.AudioDiagnosisType;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.livestreamv2.render.RenderFilter;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.TEBundle;
import com.ss.bytertc.engine.data.ForwardStreamStateInfo;
import com.ss.bytertc.engine.type.MessageConfig;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0P6F, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P6F implements C0P6I, InterfaceC631890Ojg {
    @Override // X.InterfaceC631890Ojg
    public Object LIZ(final AbstractC643780P6v impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return new IRenderFilter.RequireLayoutUpdate(impl) { // from class: X.0OdN
            public final AbstractC643780P6v LIZ;

            {
                Intrinsics.checkNotNullParameter(impl, "impl");
                this.LIZ = impl;
            }

            @Override // com.ss.avframework.livestreamv2.render.IRenderFilter.RequireLayoutUpdate
            public final long updateLayout(Map<String, ? extends RenderFilter.LayerRectDescription> map, int i) {
                LinkedHashMap linkedHashMap;
                AbstractC643780P6v abstractC643780P6v = this.LIZ;
                if (map != null) {
                    linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                    Iterator<T> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        linkedHashMap.put(entry.getKey(), new InterfaceC627970OdM((RenderFilter.LayerRectDescription) entry.getValue()) { // from class: X.0OdL
                            public final RenderFilter.LayerRectDescription a;

                            @Override // X.InterfaceC627970OdM, X.InterfaceC406280Fpf
                            public RenderFilter.LayerRectDescription LIZIZ() {
                                return this.a;
                            }

                            @Override // X.InterfaceC627970OdM
                            public RectF LJJIJL() {
                                return LIZIZ().rectValue;
                            }

                            {
                                Intrinsics.checkNotNullParameter(real, "real");
                                this.a = real;
                            }
                        });
                    }
                } else {
                    linkedHashMap = null;
                }
                return abstractC643780P6v.LIZIZ(linkedHashMap, i);
            }
        };
    }

    @Override // X.C0P6I
    public Object LIZIZ(final AbstractC643770P6u impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return new InterfaceC641520OzD(impl) { // from class: X.0P6G
            public final AbstractC643770P6u LIZ;

            {
                Intrinsics.checkNotNullParameter(impl, "mixer");
                this.LIZ = impl;
            }

            @Override // X.InterfaceC641520OzD
            public final boolean LIZ(C641810Ozg c641810Ozg, C641880Ozn c641880Ozn) {
                if (c641810Ozg != null && c641880Ozn != null) {
                    return this.LIZ.LJIL(new C0P6X(c641810Ozg), new C0P6T(c641880Ozn));
                }
                return false;
            }

            @Override // X.InterfaceC641520OzD
            public final String LIZIZ(int i, int i2, List<? extends C641740OzZ> regions) {
                Intrinsics.checkNotNullParameter(regions, "regions");
                AbstractC643770P6u abstractC643770P6u = this.LIZ;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(regions, 10));
                Iterator<? extends C641740OzZ> it = regions.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C643450P5o(it.next()));
                }
                return abstractC643770P6u.LJIJJ(i, i2, arrayList);
            }
        };
    }

    @Override // X.C0P6I
    public Object LIZLLL(final C0P77 impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return new AudioDeviceModule.AudioKitDiagnosisObserver(impl) { // from class: X.0P6Y
            public final C0P77 LIZ;

            {
                Intrinsics.checkNotNullParameter(impl, "impl");
                this.LIZ = impl;
            }

            @Override // com.ss.avframework.engine.AudioDeviceModule.AudioKitDiagnosisObserver
            public final void onAudioKitDiagnosisResult(AudioDiagnosisResult audioDiagnosisResult) {
                C0P8K c0p8k;
                C0P77 c0p77 = this.LIZ;
                if (audioDiagnosisResult != null) {
                    c0p8k = new C0P8K(audioDiagnosisResult);
                } else {
                    c0p8k = null;
                }
                c0p77.LIZIZ(c0p8k);
            }
        };
    }

    @Override // X.InterfaceC631890Ojg
    public Object LJFF(C0P75 impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return new C643650P6i(impl);
    }

    @Override // X.InterfaceC631890Ojg
    public Object LJI(AbstractC643800P6x impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return new C630730Oho(impl);
    }

    @Override // X.C0P6I
    public Object LJIIIIZZ(final C0P76 impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return new InterfaceC640360OxL(impl) { // from class: X.0P6b
            public final C0P76 LIZ;

            {
                Intrinsics.checkNotNullParameter(impl, "impl");
                this.LIZ = impl;
            }

            @Override // X.InterfaceC640360OxL
            public final void LIZ(String str, ByteBuffer byteBuffer, int i, int i2) {
                this.LIZ.LIZIZ(str, byteBuffer, i, i2);
            }
        };
    }

    @Override // X.C0P6I
    public Object LJIIIZ(final C0P70 impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return new InterfaceC316300CLh(impl) { // from class: X.0P6J
            public final C0P70 a;

            {
                Intrinsics.checkNotNullParameter(impl, "impl");
                this.a = impl;
            }

            @Override // X.InterfaceC316300CLh
            public final void LJJZ(Client client, int i, long j, Exception exc) {
                C0PA1 c0pa1;
                C0P70 c0p70 = this.a;
                if (client != null) {
                    c0pa1 = new C0PA1(client);
                } else {
                    c0pa1 = null;
                }
                c0p70.LIZIZ(c0pa1, i, j, exc);
            }

            @Override // X.InterfaceC316300CLh
            public final void LJJLJLI(Client client, int i, long j, Object... params) {
                ILayerControl.ILayer iLayer;
                final ForwardStreamStateInfo.ForwardStreamError forwardStreamError;
                Intrinsics.checkNotNullParameter(params, "params");
                C0PA1 c0pa1 = null;
                if (i != 11 && i != 14) {
                    switch (i) {
                        case 301:
                        case 302:
                        case 303:
                            Object obj = params[0];
                            if ((obj instanceof ForwardStreamStateInfo.ForwardStreamError) && (forwardStreamError = (ForwardStreamStateInfo.ForwardStreamError) obj) != null) {
                                int length = params.length;
                                Object[] objArr = new Object[length];
                                for (int i2 = 0; i2 < length; i2++) {
                                    objArr[i2] = params[i2];
                                }
                                objArr[0] = new InterfaceC643660P6j(forwardStreamError) { // from class: X.0P6c
                                    public final ForwardStreamStateInfo.ForwardStreamError LIZ;

                                    @Override // X.InterfaceC643660P6j
                                    public final ForwardStreamStateInfo.ForwardStreamError LIZ() {
                                        return this.LIZ;
                                    }

                                    @Override // X.InterfaceC643660P6j
                                    public final int value() {
                                        return this.LIZ.value();
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(forwardStreamError, "real");
                                        this.LIZ = forwardStreamError;
                                    }
                                };
                                C0P70 c0p70 = this.a;
                                if (client != null) {
                                    c0pa1 = new C0PA1(client);
                                }
                                c0p70.LJI(c0pa1, i, j, Arrays.copyOf(objArr, length));
                                return;
                            }
                            break;
                    }
                } else {
                    Object obj2 = params[1];
                    if ((obj2 instanceof ILayerControl.ILayer) && (iLayer = (ILayerControl.ILayer) obj2) != null) {
                        int length2 = params.length;
                        Object[] objArr2 = new Object[length2];
                        for (int i3 = 0; i3 < length2; i3++) {
                            objArr2[i3] = params[i3];
                        }
                        objArr2[1] = new C629610Og0(iLayer);
                        C0P70 c0p702 = this.a;
                        if (client != null) {
                            c0pa1 = new C0PA1(client);
                        }
                        c0p702.LJI(c0pa1, i, j, Arrays.copyOf(objArr2, length2));
                        return;
                    }
                }
                C0P70 c0p703 = this.a;
                if (client != null) {
                    c0pa1 = new C0PA1(client);
                }
                c0p703.LJI(c0pa1, i, j, Arrays.copyOf(params, params.length));
            }
        };
    }

    @Override // X.C0P6I
    public HashMap<String, Object> LJII(Map<String, ? extends Object> realMap) {
        Intrinsics.checkNotNullParameter(realMap, "realMap");
        HashMap<String, Object> map = new HashMap<>();
        for (Map.Entry<String, ? extends Object> entry : realMap.entrySet()) {
            Object value = entry.getValue();
            if (!(value instanceof TextureView) && !(value instanceof SurfaceView)) {
                if (value instanceof ILayerControl.ILayer) {
                    value = new C629610Og0((ILayerControl.ILayer) value);
                    map.put(entry.getKey(), value);
                }
            } else if (value != null) {
                map.put(entry.getKey(), value);
            }
        }
        return map;
    }

    @Override // X.C0P6I
    public <T extends C0P7L> Object LIZJ(KClass<T> klass, Object obj) {
        C0P62 c0p62;
        Object objLIZ;
        C641810Ozg c641810Ozg;
        Object objLIZ2;
        Intrinsics.checkNotNullParameter(klass, "klass");
        C641880Ozn c641880Ozn = null;
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7N.class)) && (obj instanceof C0P6O)) {
            C0P6O extra = (C0P6O) obj;
            Intrinsics.checkNotNullParameter(extra, "extra");
            InterfaceC643860P7d interfaceC643860P7d = extra.LIZ;
            if (interfaceC643860P7d != null) {
                objLIZ = interfaceC643860P7d.LIZIZ();
            } else {
                objLIZ = null;
            }
            if (objLIZ instanceof C641810Ozg) {
                c641810Ozg = (C641810Ozg) objLIZ;
            } else {
                c641810Ozg = null;
            }
            InterfaceC20993016yj interfaceC20993016yj = extra.LIZIZ;
            if (interfaceC20993016yj != null) {
                objLIZ2 = interfaceC20993016yj.LIZIZ();
            } else {
                objLIZ2 = null;
            }
            if (objLIZ2 instanceof C641880Ozn) {
                c641880Ozn = (C641880Ozn) objLIZ2;
            }
            return new C643600P6d(new C641840Ozj(c641810Ozg, c641880Ozn));
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC643860P7d.class)) && (obj instanceof C0P6U)) {
            C0P6U extra2 = (C0P6U) obj;
            Intrinsics.checkNotNullParameter(extra2, "extra");
            return new C0P6X(new C641810Ozg(extra2.LIZ, extra2.LIZIZ, extra2.LIZJ));
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC20993016yj.class))) {
            if (obj == null) {
                return new C0P6T(new C641880Ozn());
            }
            if (obj instanceof C0CUN) {
                return new C0P6T(new C641880Ozn(null, null, null));
            }
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7I.class)) && (obj instanceof C0P6R)) {
            C0P6R extra3 = (C0P6R) obj;
            Intrinsics.checkNotNullParameter(extra3, "extra");
            return new C643620P6f(new C641800Ozf(extra3.LIZ, extra3.LIZIZ, extra3.LIZJ));
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7C.class)) && (obj instanceof IMixStreamTypeEnumParam)) {
            return C0P6C.LIZIZ((IMixStreamTypeEnumParam) obj);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7E.class)) && (obj instanceof C0P6S)) {
            C643730P6q c643730P6q = C643730P6q.b;
            C0P6S extra4 = (C0P6S) obj;
            Intrinsics.checkNotNullParameter(extra4, "extra");
            return new C643730P6q(new C640880OyB(extra4.LIZ, extra4.LIZIZ, extra4.LIZJ, extra4.LIZLLL));
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7E.class)) && (obj instanceof IVideoQualityEnumParam)) {
            C643730P6q c643730P6q2 = C643730P6q.b;
            return C643740P6r.LIZIZ((IVideoQualityEnumParam) obj);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7A.class)) && (obj instanceof ICharacterEnumParam)) {
            return C0P66.LIZIZ((ICharacterEnumParam) obj);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7B.class)) && (obj instanceof IInteractModeEnumParam)) {
            return C643320P5b.LIZIZ((IInteractModeEnumParam) obj);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7D.class)) && (obj instanceof ITypeEnumParam)) {
            C0P64 c0p64 = C0P64.b;
            ITypeEnumParam type = (ITypeEnumParam) obj;
            Intrinsics.checkNotNullParameter(type, "type");
            int i = C0P6M.LIZ[type.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return C0P64.c;
                }
                throw new NoWhenBranchMatchedException();
            }
            return C0P64.b;
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0PA4.class)) && (obj instanceof C0P6W)) {
            C0P6W param = (C0P6W) obj;
            Intrinsics.checkNotNullParameter(param, "param");
            String str = param.LIZ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = param.LIZIZ;
            if (str3 != null) {
                str2 = str3;
            }
            return new C0P6Z(new C641940Ozt(str, str2));
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC20944716qw.class))) {
            return new C0P63(new C641020OyP());
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7G.class)) && (obj instanceof IMessageConfigEnumParam)) {
            IMessageConfigEnumParam param2 = (IMessageConfigEnumParam) obj;
            Intrinsics.checkNotNullParameter(param2, "param");
            if (C0P6N.LIZ[param2.ordinal()] == 1) {
                return C643570P6a.b;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7F.class)) && (obj instanceof IEnvEnumParam)) {
            IEnvEnumParam extra5 = (IEnvEnumParam) obj;
            Intrinsics.checkNotNullParameter(extra5, "extra");
            int i2 = C0P5V.LIZ[extra5.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        return new C0P5X(Config.Env.ENV_TEST);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return new C0P5X(Config.Env.ENV_PRODUCT);
            }
            return new C0P5X(Config.Env.ENV_BOE);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7U.class)) && (obj instanceof C0P6P)) {
            C0P6P extra6 = (C0P6P) obj;
            Intrinsics.checkNotNullParameter(extra6, "extra");
            C0P7H c0p7h = extra6.LIZJ;
            if (!(c0p7h instanceof C0P62) || (c0p62 = (C0P62) c0p7h) == null) {
                return null;
            }
            return new C643610P6e(new C641890Ozo(extra6.LIZ, extra6.LIZIZ, c0p62.LIZ()));
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7H.class)) && (obj instanceof IRTCStreamIndexEnumParam)) {
            IRTCStreamIndexEnumParam extra7 = (IRTCStreamIndexEnumParam) obj;
            Intrinsics.checkNotNullParameter(extra7, "extra");
            if (C0P60.LIZ[extra7.ordinal()] == 1) {
                return C0P62.b;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C170S.class))) {
            return new C641950Ozu(new Client.RTCWaterMarkRegion());
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7J.class))) {
            return new C631440Oix(new TEBundle());
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C170O.class))) {
            return new C630680Ohj(new VideoMixer.VideoMixerDescription());
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(IRegion.class))) {
            return new C643450P5o(new C641740OzZ());
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7O.class))) {
            final AudioDiagnosisConfig audioDiagnosisConfig = new AudioDiagnosisConfig();
            return new C0P7O(audioDiagnosisConfig) { // from class: X.0P6V
                public final AudioDiagnosisConfig a;

                @Override // X.C0P7O, X.InterfaceC406280Fpf
                public AudioDiagnosisConfig LIZIZ() {
                    return this.a;
                }

                @Override // X.C0P7O
                public int LJLLLL() {
                    return LIZIZ().getLoopCallbackTime();
                }

                @Override // X.C0P7O
                public int LLLFF() {
                    return LIZIZ().getDianosisDuration();
                }

                @Override // X.C0P7O
                public C0P7P getType() {
                    AudioDiagnosisType audioDiagnosisType = LIZIZ().type;
                    if (audioDiagnosisType != null) {
                        return C0P7R.LIZIZ(audioDiagnosisType);
                    }
                    return null;
                }

                @Override // X.C0P7O
                public void LJJJJLL(int i3) {
                    LIZIZ().loop_callback_time = i3;
                }

                @Override // X.C0P7O
                public void LLJL(int i3) {
                    LIZIZ().dianosis_duration = i3;
                }

                {
                    Intrinsics.checkNotNullParameter(audioDiagnosisConfig, "real");
                    this.a = audioDiagnosisConfig;
                }

                @Override // X.C0P7O
                public void LLILLJJLI(C0P7P c0p7p) {
                    Object objLIZIZ;
                    AudioDiagnosisConfig audioDiagnosisConfigLIZIZ = LIZIZ();
                    if (c0p7p != null) {
                        objLIZIZ = c0p7p.LIZIZ();
                    } else {
                        objLIZIZ = null;
                    }
                    Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type com.ss.avframework.engine.AudioDiagnosisType");
                    audioDiagnosisConfigLIZIZ.type = (AudioDiagnosisType) objLIZIZ;
                }
            };
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7P.class)) && (obj instanceof IAudioDiagnosisTypeEnumParam)) {
            return C0P7R.LIZ((IAudioDiagnosisTypeEnumParam) obj);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC643850P7c.class))) {
            return new C0P8K(new AudioDiagnosisResult());
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC643840P7b.class)) && (obj instanceof IAudioDiagnosisLevelEnumParam)) {
            return C0P7X.LIZ((IAudioDiagnosisLevelEnumParam) obj);
        }
        if (!Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P8P.class)) || !(obj instanceof IAudioDiagnosisReasonEnumParam)) {
            return null;
        }
        return C0P8O.LIZ((IAudioDiagnosisReasonEnumParam) obj);
    }

    @Override // X.C0P6I
    public <T extends InterfaceC406280Fpf> Object LJ(KClass<T> klass, Object real) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(real, "real");
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7V.class)) && (real instanceof C641780Ozd)) {
            return new C643630P6g((C641780Ozd) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7W.class)) && (real instanceof C641990Ozy)) {
            return new C0P6Q((C641990Ozy) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7N.class)) && (real instanceof C641840Ozj)) {
            return new C643600P6d((C641840Ozj) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC643860P7d.class)) && (real instanceof C641810Ozg)) {
            return new C0P6X((C641810Ozg) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC20993016yj.class)) && (real instanceof C641880Ozn)) {
            return new C0P6T((C641880Ozn) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7I.class)) && (real instanceof C641800Ozf)) {
            return new C643620P6f((C641800Ozf) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC20991516yU.class)) && (real instanceof Client)) {
            return new C0PA1((Client) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC907550ZcE.class)) && (real instanceof IRenderFilter)) {
            return new C631660OjJ((IRenderFilter) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC631670OjK.class)) && (real instanceof IVideoEffectProcessor)) {
            return new C629920OgV((IVideoEffectProcessor) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P70.class)) && (real instanceof InterfaceC316300CLh)) {
            final InterfaceC316300CLh interfaceC316300CLh = (InterfaceC316300CLh) real;
            return new C0P70(interfaceC316300CLh) { // from class: X.0P6K
                public final InterfaceC316300CLh b;

                @Override // X.C0P70, X.InterfaceC406280Fpf
                /* renamed from: LLLII, reason: merged with bridge method [inline-methods] */
                public InterfaceC316300CLh LIZIZ() {
                    return this.b;
                }

                {
                    Intrinsics.checkNotNullParameter(interfaceC316300CLh, "real");
                    this.b = interfaceC316300CLh;
                }

                @Override // X.C0P70
                public void LIZIZ(InterfaceC20991516yU interfaceC20991516yU, int i, long j, Exception exc) {
                    Object objLIZIZ;
                    InterfaceC316300CLh interfaceC316300CLhLIZIZ = LIZIZ();
                    Client client = null;
                    if (interfaceC20991516yU != null) {
                        objLIZIZ = interfaceC20991516yU.LIZIZ();
                    } else {
                        objLIZIZ = null;
                    }
                    if (objLIZIZ instanceof Client) {
                        client = (Client) objLIZIZ;
                    }
                    interfaceC316300CLhLIZIZ.LJJZ(client, i, j, exc);
                }

                @Override // X.C0P70
                public void LJI(InterfaceC20991516yU interfaceC20991516yU, int i, long j, Object... params) {
                    InterfaceC637280OsN interfaceC637280OsN;
                    Object objLIZIZ;
                    Client client;
                    Object objLIZIZ2;
                    InterfaceC643660P6j interfaceC643660P6j;
                    Object objLIZIZ3;
                    Client client2;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Client client3 = null;
                    if (i != 11 && i != 14) {
                        switch (i) {
                            case 301:
                            case 302:
                            case 303:
                                Object obj = params[0];
                                if ((obj instanceof InterfaceC643660P6j) && (interfaceC643660P6j = (InterfaceC643660P6j) obj) != null) {
                                    Object[] objArr = {params};
                                    objArr[0] = interfaceC643660P6j.LIZ();
                                    InterfaceC316300CLh interfaceC316300CLhLIZIZ = LIZIZ();
                                    if (interfaceC20991516yU != null) {
                                        objLIZIZ3 = interfaceC20991516yU.LIZIZ();
                                    } else {
                                        objLIZIZ3 = null;
                                    }
                                    if (objLIZIZ3 instanceof Client) {
                                        client2 = (Client) objLIZIZ3;
                                    } else {
                                        client2 = null;
                                    }
                                    interfaceC316300CLhLIZIZ.LJJLJLI(client2, i, j, objArr);
                                    return;
                                }
                                break;
                        }
                    } else {
                        Object obj2 = params[1];
                        if ((obj2 instanceof InterfaceC637280OsN) && (interfaceC637280OsN = (InterfaceC637280OsN) obj2) != null) {
                            Object[] objArr2 = new Object[1];
                            objArr2[0] = params;
                            objArr2[1] = interfaceC637280OsN.LIZIZ();
                            InterfaceC316300CLh interfaceC316300CLhLIZIZ2 = LIZIZ();
                            if (interfaceC20991516yU != null) {
                                objLIZIZ = interfaceC20991516yU.LIZIZ();
                            } else {
                                objLIZIZ = null;
                            }
                            if (objLIZIZ instanceof Client) {
                                client = (Client) objLIZIZ;
                            } else {
                                client = null;
                            }
                            interfaceC316300CLhLIZIZ2.LJJLJLI(client, i, j, objArr2);
                            return;
                        }
                    }
                    InterfaceC316300CLh interfaceC316300CLhLIZIZ3 = LIZIZ();
                    if (interfaceC20991516yU != null) {
                        objLIZIZ2 = interfaceC20991516yU.LIZIZ();
                    } else {
                        objLIZIZ2 = null;
                    }
                    if (objLIZIZ2 instanceof Client) {
                        client3 = (Client) objLIZIZ2;
                    }
                    interfaceC316300CLhLIZIZ3.LJJLJLI(client3, i, j, params);
                }
            };
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(AbstractC643770P6u.class)) && (real instanceof InterfaceC641520OzD)) {
            return new C0P6A((InterfaceC641520OzD) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7C.class)) && (real instanceof Config.MixStreamType)) {
            return C0P6C.LIZ((Config.MixStreamType) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7E.class)) && (real instanceof C640880OyB)) {
            C643730P6q c643730P6q = C643730P6q.b;
            return C643740P6r.LIZ((C640880OyB) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7A.class)) && (real instanceof Config.Character)) {
            return C0P66.LIZ((Config.Character) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7B.class)) && (real instanceof Config.InteractMode)) {
            return C643320P5b.LIZ((Config.InteractMode) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7D.class)) && (real instanceof Config.Type)) {
            return new C0P64((Config.Type) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0PA4.class)) && (real instanceof C641940Ozt)) {
            return new C0P6Z((C641940Ozt) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC637280OsN.class)) && (real instanceof ILayerControl.ILayer)) {
            return new C629610Og0((ILayerControl.ILayer) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC20944716qw.class)) && (real instanceof C641020OyP)) {
            return new C0P63((C641020OyP) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC20946016r9.class)) && (real instanceof LiveCore.Builder)) {
            return new C626710ObK((LiveCore.Builder) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC20989816yD.class)) && (real instanceof LiveCore)) {
            return new C630860Oi1((LiveCore) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC20938716py.class)) && (real instanceof InterfaceC316240CLb)) {
            final InterfaceC316240CLb interfaceC316240CLb = (InterfaceC316240CLb) real;
            return new InterfaceC20938716py(interfaceC316240CLb) { // from class: X.0P6H
                public final InterfaceC316240CLb a;

                @Override // X.InterfaceC20938716py, X.InterfaceC406280Fpf
                public InterfaceC316240CLb LIZIZ() {
                    return this.a;
                }

                @Override // X.InterfaceC20938716py
                public void release() {
                    LIZIZ().release();
                }

                @Override // X.InterfaceC20938716py
                public void F() {
                    if (LIZIZ() instanceof C0C8Q) {
                        ((C0C8Q) LIZIZ()).F();
                    }
                }

                @Override // X.InterfaceC20938716py
                public InterfaceC20989816yD getLiveCore() {
                    LiveCore liveCore = LIZIZ().getLiveCore();
                    if (liveCore != null) {
                        return new C630860Oi1(liveCore);
                    }
                    return null;
                }

                @Override // X.InterfaceC20938716py
                public InterfaceC20993116yk getLiveStream() {
                    InterfaceC639450Ovs liveStream = LIZIZ().getLiveStream();
                    if (liveStream != null) {
                        return new C636770OrY(liveStream);
                    }
                    return null;
                }

                {
                    Intrinsics.checkNotNullParameter(interfaceC316240CLb, "real");
                    this.a = interfaceC316240CLb;
                }

                @Override // X.InterfaceC20938716py
                public InterfaceC20991516yU LLJ(InterfaceC20944716qw interfaceC20944716qw) {
                    Object objLIZIZ;
                    C641020OyP c641020OyP;
                    InterfaceC316240CLb interfaceC316240CLbLIZIZ = LIZIZ();
                    if (interfaceC20944716qw != null) {
                        objLIZIZ = interfaceC20944716qw.LIZIZ();
                    } else {
                        objLIZIZ = null;
                    }
                    if (objLIZIZ instanceof C641020OyP) {
                        c641020OyP = (C641020OyP) objLIZIZ;
                    } else {
                        c641020OyP = null;
                    }
                    Client clientLJLJJL = interfaceC316240CLbLIZIZ.LJLJJL(c641020OyP);
                    if (clientLJLJJL == null) {
                        return null;
                    }
                    return new C0PA1(clientLJLJJL);
                }
            };
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7G.class)) && (real instanceof MessageConfig)) {
            if (real != MessageConfig.RELIABLE_ORDERED) {
                return null;
            }
            IMessageConfigEnumParam param = IMessageConfigEnumParam.MessageConfigReliableOrdered;
            Intrinsics.checkNotNullParameter(param, "param");
            if (C0P6N.LIZ[param.ordinal()] == 1) {
                return C643570P6a.b;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(IRegion.class)) && (real instanceof C641740OzZ)) {
            return new C643450P5o((C641740OzZ) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7F.class)) && (real instanceof Config.Env)) {
            return new C0P5X((Config.Env) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7U.class)) && (real instanceof C641890Ozo)) {
            return new C643610P6e((C641890Ozo) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7H.class)) && (real instanceof Client.RTCStreamIndex)) {
            if (real != Client.RTCStreamIndex.STREAM_INDEX_MAIN) {
                return null;
            }
            IRTCStreamIndexEnumParam extra = IRTCStreamIndexEnumParam.STREAM_INDEX_MAIN;
            Intrinsics.checkNotNullParameter(extra, "extra");
            if (C0P60.LIZ[extra.ordinal()] == 1) {
                return C0P62.b;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C170S.class)) && (real instanceof Client.RTCWaterMarkRegion)) {
            return new C641950Ozu((Client.RTCWaterMarkRegion) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7J.class)) && (real instanceof TEBundle)) {
            return new C631440Oix((TEBundle) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C170O.class)) && (real instanceof VideoMixer.VideoMixerDescription)) {
            return new C630680Ohj((VideoMixer.VideoMixerDescription) real);
        }
        if (Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(InterfaceC628030OdS.class)) && (real instanceof IInputVideoStream)) {
            return new C628020OdR((IInputVideoStream) real);
        }
        if (!Intrinsics.areEqual(klass, Reflection.getOrCreateKotlinClass(C0P7P.class)) || !(real instanceof AudioDiagnosisType)) {
            return null;
        }
        return C0P7R.LIZIZ((AudioDiagnosisType) real);
    }
}
