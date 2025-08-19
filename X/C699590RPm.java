package X;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.types.DiyPropParser;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.EffectSdkInfo;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.GetCustomizedEffectIDData;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0RPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699590RPm extends C0RQ2 implements ByteXGenericLifecycleObserver {
    public final FragmentActivity b;
    public final C0GU1 c;
    public final ShortVideoContext d;
    public C0ROY e;
    public Effect f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.f = null;
        DiyPropParser.LIZ = null;
        this.e = null;
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (C0RQX.LJIJJLI(session.LIZ) || (C0RQX.LJIJI(session.LIZ) && DiyPropParser.LIZJ(session.LIZ))) {
            EffectSdkInfo effectSdkInfoLJIIJ = DiyPropParser.LJIIJ(session.LIZ.getUnzipPath(), true);
            if (effectSdkInfoLJIIJ == null || !effectSdkInfoLJIIJ.LIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, final C700330RSi session) {
        Effect effect;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect2 = session.LIZ;
        if (effect2 == null || (effect = this.f) == null || !Intrinsics.areEqual(effect.getEffectId(), effect2.getEffectId())) {
            LJ();
        }
        this.f = effect2;
        String str = C0RPS.LIZ;
        if (str == null) {
            C0GU1 c0gu1 = this.c;
            String strLJJLIIIJJIZ = C2316521FfD.LJJLIIIJJIZ();
            Intrinsics.checkNotNullExpressionValue(strLJJLIIIJJIZ, "getAppId(...)");
            c0gu1.LJJIJIIJI(Long.parseLong(strLJJLIIIJJIZ), null, new IEffectPlatformBaseListener<GetCustomizedEffectIDData>() { // from class: X.0RPn
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(GetCustomizedEffectIDData getCustomizedEffectIDData) {
                    GetCustomizedEffectIDData response = getCustomizedEffectIDData;
                    Intrinsics.checkNotNullParameter(response, "response");
                    String effect_id = response.getEffect_id();
                    C0RPS.LIZ = effect_id;
                    C699590RPm c699590RPm = this.LIZ;
                    Intrinsics.checkNotNull(effect_id);
                    c699590RPm.LJIIIIZZ(session, effect_id);
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(GetCustomizedEffectIDData getCustomizedEffectIDData, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    String str2 = exception.LIZIZ;
                    if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                        CreativeStyleToastFactory.LIZJ(this.LIZ.b, exception.LIZIZ);
                    }
                }
            });
            return;
        }
        Intrinsics.checkNotNull(str);
        LJIIIIZZ(session, str);
    }

    public final void LJIIIIZZ(C700330RSi c700330RSi, String str) {
        String effectId;
        C0ROY c0roy;
        String effectId2 = c700330RSi.LIZ.getEffectId();
        Effect effect = this.f;
        String effectId3 = null;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (!Intrinsics.areEqual(effectId2, effectId)) {
            C1DWT c1dwt = C1DWT.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCustomizedConfig3 return ");
            sb.append(c700330RSi.LIZ.getEffectId());
            sb.append(' ');
            Effect effect2 = this.f;
            if (effect2 != null) {
                effectId3 = effect2.getEffectId();
            }
            sb.append(effectId3);
            ToolsLogUtil.i(c1dwt, StringBuilderCache.release(sb));
            return;
        }
        String strLJII = C2268221DjV.LIZ().LIZ().getFileProvider().LJII("customized_prop");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLJII);
        sb2.append('/');
        sb2.append(this.d.F);
        sb2.append('/');
        sb2.append(str);
        sb2.append('/');
        File file = new File(StringBuilderCache.release(sb2));
        if (!file.exists()) {
            file.mkdirs();
        }
        this.e = new C0ROY(C697470RHi.LIZLLL(c700330RSi.LIZ), c700330RSi.LIZ.getEffectId(), str, str, file.getAbsolutePath());
        if (C0RQX.LJIJI(c700330RSi.LIZ) && DiyPropParser.LIZJ(c700330RSi.LIZ) && (c0roy = this.e) != null) {
            c0roy.LIZIZ = c700330RSi.LIZ.getEffect_source_id();
            c0roy.LIZJ = c700330RSi.LIZ.getEffectId();
        }
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "DiyTemplatedPropHandler#useSticker diyPropDataModel:" + this.e);
    }

    public C699590RPm(AppCompatActivity activity, C0GU1 effectPlatform, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.b = activity;
        this.c = effectPlatform;
        this.d = shortVideoContext;
    }
}
