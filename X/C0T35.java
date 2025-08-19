package X;

import Y.AObjectS288S0000000_17;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.text.font.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.aweme.experiment.MemoryLowerFontOpt;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.sticker.mob.PublishTextCoverMobHelper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.List;

/* renamed from: X.0T35, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T35 {
    public static C0T35 LIZIZ;
    public C0GU1 LIZ;

    public static C0T35 LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C0T35.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C0T35();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZJ(Context context) {
        LIZLLL(context);
    }

    public static C1371380lgL LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (C1371380lgL) C0T3F.LIZ.get(str);
    }

    public final void LIZLLL(Context context) {
        if (context == null) {
            return;
        }
        if (this.LIZ == null) {
            this.LIZ = AVServiceImpl.LIZ().effectService().createFontEffectPlatform(C2268221DjV.LIZIZ());
        }
        this.LIZ.LJIILL("textfont", false, new IFetchEffectChannelListener() { // from class: X.0T39
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prefetch fail err: ");
                sb.append(exceptionResult.getMsg());
                C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                List<Effect> allCategoryEffects = effectChannelResponse.getAllCategoryEffects();
                ThreadSafeLinkedHashMap threadSafeLinkedHashMap = C0T3F.LIZIZ;
                ThreadSafeLinkedHashMap threadSafeLinkedHashMap2 = C0T3F.LIZ;
                C1371370lgK.LIZIZ(allCategoryEffects, threadSafeLinkedHashMap, threadSafeLinkedHashMap2, new AObjectS288S0000000_17(0));
                boolean z = false;
                if (ABManager.getInstance().getBooleanValue(true, "force_pre_download_font", 31744, false) || !MemoryLowerFontOpt.LIZ()) {
                    z = true;
                }
                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TextFontStyleManager#prefetch : ");
                sb.append(z);
                sb.append(" MemoryLowerFontOpt.getDisableFontPreload(): ");
                C1G59.LJI(c418520GMl, StringBuilderCache.release(sb));
                if (z) {
                    C0T35 c0t35 = this.LIZ;
                    c0t35.getClass();
                    for (final String str : threadSafeLinkedHashMap2.keySet()) {
                        if (C0T3F.LIZIZ.get(str) == null) {
                            C530450KkS c530450KkS = C530450KkS.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("downloadTextFontIfNeedOrigin text font ");
                            sb2.append(str);
                            sb2.append(" is null");
                            C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb2));
                            c0t35.LIZ.LJIILL("textfont", true, new IFetchEffectChannelListener() { // from class: X.0T3A
                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                public final void onSuccess(EffectChannelResponse effectChannelResponse2) {
                                    C1371370lgK.LIZIZ(effectChannelResponse2.getAllCategoryEffects(), C0T3F.LIZIZ, C0T3F.LIZ, new AObjectS288S0000000_17(1));
                                    PublishTextCoverMobHelper.LIZJ(str, true, true);
                                }

                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                                public final void onFail(ExceptionResult exceptionResult) {
                                    C530450KkS c530450KkS2 = C530450KkS.LIZIZ;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("textFontDownload err: ");
                                    sb3.append(exceptionResult.getMsg());
                                    C1G59.LJI(c530450KkS2, StringBuilderCache.release(sb3));
                                    PublishTextCoverMobHelper.LIZJ(str, false, true);
                                }
                            });
                            return;
                        }
                    }
                }
            }
        });
    }
}
