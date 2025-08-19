package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.types.opacity.ExternalOpacityExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0RUA, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RUA extends C0RQ2 {
    public final IEffectController b;
    public final ShortVideoContext c;
    public Effect d;

    @Override // X.C0RQ2
    public final void LJ() {
        this.d = null;
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        String sdkExtra = session.LIZ.getSdkExtra();
        boolean zOptBoolean = false;
        if (!TextUtils.isEmpty(sdkExtra)) {
            try {
                zOptBoolean = new JSONObject(sdkExtra).optBoolean("needExternalOpacity");
                return zOptBoolean;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "issupext2opa1sti", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return zOptBoolean;
    }

    public C0RUA(IEffectController effectProcessor, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(effectProcessor, "effectProcessor");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.b = effectProcessor;
        this.c = shortVideoContext;
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        String sdkExtra;
        final float fOptDouble;
        String sdkExtra2;
        float fLJ;
        float fLIZJ;
        String effectId;
        boolean z;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        this.d = effect;
        String unzipPath = null;
        if (effect != null) {
            sdkExtra = effect.getSdkExtra();
        } else {
            sdkExtra = null;
        }
        final float fOptDouble2 = 1.0f;
        if (!TextUtils.isEmpty(sdkExtra)) {
            try {
                fOptDouble = (float) new JSONObject(sdkExtra).optDouble("externalMaleOpacity", 1.0d);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "gmal3opa1", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            fOptDouble = 1.0f;
        }
        Effect effect2 = this.d;
        if (effect2 != null) {
            sdkExtra2 = effect2.getSdkExtra();
        } else {
            sdkExtra2 = null;
        }
        if (!TextUtils.isEmpty(sdkExtra2)) {
            try {
                fOptDouble2 = (float) new JSONObject(sdkExtra2).optDouble("externalFemaleOpacity", 1.0d);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.st.cor", "gfemopa1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (ExternalOpacityExperiment.LIZ().LIZ()) {
            if (fOptDouble == ExternalOpacityExperiment.LIZ().LIZLLL()) {
                z = true;
            } else {
                z = false;
            }
            if (z && ExternalOpacityExperiment.LIZ().LIZLLL() != -1.0f && ExternalOpacityExperiment.LIZ().LJ() != -1.0f) {
                fLJ = ExternalOpacityExperiment.LIZ().LJ();
                booleanRef.element = true;
            } else {
                fLJ = fOptDouble;
            }
            if (fOptDouble2 == ExternalOpacityExperiment.LIZ().LIZIZ() && ExternalOpacityExperiment.LIZ().LIZIZ() != -1.0f && ExternalOpacityExperiment.LIZ().LIZJ() != -1.0f) {
                fLIZJ = ExternalOpacityExperiment.LIZ().LIZJ();
                booleanRef.element = true;
            } else {
                fLIZJ = fOptDouble2;
            }
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("calculateOpacity ");
            sb.append(ExternalOpacityExperiment.LIZ().toString());
            C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        } else {
            fLJ = fOptDouble;
            fLIZJ = fOptDouble2;
        }
        Effect effect3 = this.d;
        if (effect3 != null && (effectId = effect3.getEffectId()) != null && effectId.length() > 0) {
            CreativeMonitorExperiment.LJII("tools_prop_try_opacity", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.types.opacity.ChangeExternalOpacityHandler$calculateOpacity$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    String effectId2;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    String str = this.this$0.c.F;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    creativeMobEvent.appendParam("creation_id", str);
                    Effect effect4 = this.this$0.d;
                    if (effect4 != null && (effectId2 = effect4.getEffectId()) != null) {
                        str2 = effectId2;
                    }
                    creativeMobEvent.appendParam("prop_id", str2);
                    creativeMobEvent.appendParam("sdk_m", String.valueOf(fOptDouble));
                    creativeMobEvent.appendParam("sdk_f", String.valueOf(fOptDouble2));
                    creativeMobEvent.appendParam("enable_optimize", Boolean.valueOf(booleanRef.element));
                    return Unit.INSTANCE;
                }
            });
        }
        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("calculateOpacity ");
        sb2.append(fLJ);
        sb2.append(' ');
        sb2.append(fLIZJ);
        C1G59.LIZJ(c1339120kqJ2, StringBuilderCache.release(sb2));
        Pair pair = new Pair(Float.valueOf(fLJ), Float.valueOf(fLIZJ));
        IEffectController iEffectController = this.b;
        Effect effect4 = this.d;
        if (effect4 != null) {
            unzipPath = effect4.getUnzipPath();
        }
        iEffectController.LJJJJLI(unzipPath, ((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
    }
}
