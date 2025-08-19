package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.panel.guide.ExtraParams;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* renamed from: X.0U8R, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U8R implements C0RHJ {
    public final CreationData LIZ;
    public final InfiniWindowsPreviewApi LIZIZ;
    public final Function0<Effect> LIZJ;
    public List<String> LIZLLL;
    public C0U98 LJ;

    @Override // X.C0RHJ
    public final void update(int i) {
    }

    public final List<InteractStickerStruct> LIZLLL() {
        List<InteractStickerStruct> listLIZJ;
        long jOp0 = this.LIZIZ.Op0();
        Effect effectInvoke = this.LIZJ.invoke();
        if (effectInvoke == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int i = (int) jOp0;
        C0U98 c0u98 = this.LJ;
        if (c0u98 != null) {
            boolean z = false;
            if (c0u98.c && !Intrinsics.areEqual(c0u98.a, "") && i > -1) {
                z = true;
            }
            if (z) {
                try {
                    ExtraParams extraParams = (ExtraParams) GsonProtectorUtils.fromJson(CreativeNetworkFactory.LIZLLL(), effectInvoke.getExtra(), ExtraParams.class);
                    if (extraParams != null && extraParams.isUrlInteractionStickerValid()) {
                        LIZJ(extraParams);
                        String currentKey = effectInvoke.getEffectId();
                        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
                        c0u98.b = currentKey;
                        c0u98.LIZ(extraParams);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.bu.inf151", "u", "org/json/JSONException", ProfileManager.VERSION);
                    CreativeMonitorExperiment.LIZIZ(4, null, "interact json parse error");
                }
            }
        }
        C0U98 c0u982 = this.LJ;
        if (c0u982 == null || (listLIZJ = c0u982.LIZJ()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZJ;
    }

    @Override // X.C0RHJ
    public final void init() {
        if (this.LJ == null) {
            C0U98 c0u98 = new C0U98();
            if (!TextUtils.isEmpty(this.LIZ.getEditDuetModel().getDuetVideoPath()) && !TextUtils.isEmpty(this.LIZ.getEditDuetModel().getDuetAudioPath())) {
                c0u98.c = false;
            }
            if (!StringUtils.isEmpty(this.LIZ.getMainBusinessData())) {
                c0u98.LIZIZ(this.LIZ.getMainBusinessData());
            }
            this.LJ = c0u98;
        }
    }

    @Override // X.C0RHJ
    public final void LIZ(List<String> list) {
        this.LIZLLL = list;
    }

    @Override // X.C0RHJ
    public final void LIZIZ(ShortVideoContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZJ(ExtraParams extraParams) {
        String str;
        if (extraParams.getInteractionIcon() != null) {
            String interactionIcon = extraParams.getInteractionIcon();
            Intrinsics.checkNotNullExpressionValue(interactionIcon, "getInteractionIcon(...)");
            if (StringsKt__StringsJVMKt.startsWith$default(interactionIcon, "http", false, 2, null)) {
                return;
            }
        }
        List<String> list = this.LIZLLL;
        if (list != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(extraParams.getInteractionIcon());
            extraParams.setInteractionIcon(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0U8R(CreationData creationData, InfiniWindowsPreviewApi editPreviewApi, Function0<? extends Effect> getCurrentEffect) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(editPreviewApi, "editPreviewApi");
        Intrinsics.checkNotNullParameter(getCurrentEffect, "getCurrentEffect");
        this.LIZ = creationData;
        this.LIZIZ = editPreviewApi;
        this.LIZJ = getCurrentEffect;
    }
}
